package com.tencent.tavkit.component.effectchain;

import android.text.TextUtils;
import com.tencent.tavkit.ciimage.CIImage;
import com.tencent.tavkit.composition.video.RenderInfo;
import com.tencent.tavkit.composition.video.TAVVideoEffect;
import com.tencent.tavkit.report.FilterChainReportSession;
import com.tencent.tavkit.report.IReportable;
import com.tencent.tavkit.report.MemoryReportHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes13.dex */
public class VideoEffectProxy implements TAVVideoEffect {
    private CopyOnWriteArrayList<TAVVideoEffect> effects = new CopyOnWriteArrayList<>();
    private final List<FilterProxy> filterProxies = new ArrayList();
    private boolean autoCheckEffectRemove = true;

    public static class FilterProxy implements TAVVideoEffect.Filter, IReportable {
        private final HashMap<String, TAVVideoEffect.Filter> filterMap;
        private boolean onEffectRemove;
        private final FilterChainReportSession reportSession;

        private FilterProxy() {
            this.filterMap = new HashMap<>();
            this.reportSession = new FilterChainReportSession();
        }

        private void checkRuntimeRelease(List<TAVVideoEffect> list) {
            this.onEffectRemove = false;
            ArrayList arrayList = new ArrayList();
            for (TAVVideoEffect tAVVideoEffect : list) {
                if (!TextUtils.isEmpty(tAVVideoEffect.effectId())) {
                    arrayList.add(tAVVideoEffect.effectId());
                }
            }
            Iterator it = new HashSet(this.filterMap.keySet()).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!arrayList.contains(str)) {
                    this.filterMap.get(str).release();
                    this.filterMap.remove(str);
                }
            }
        }

        private TAVVideoEffect.Filter getCacheFilter(TAVVideoEffect tAVVideoEffect) {
            if (tAVVideoEffect == null || TextUtils.isEmpty(tAVVideoEffect.effectId())) {
                return null;
            }
            String strEffectId = tAVVideoEffect.effectId();
            if (this.filterMap.containsKey(strEffectId)) {
                return this.filterMap.get(strEffectId);
            }
            TAVVideoEffect.Filter filterCreateFilter = tAVVideoEffect.createFilter();
            this.filterMap.put(strEffectId, filterCreateFilter);
            return filterCreateFilter;
        }

        @Override // com.tencent.tavkit.composition.video.TAVVideoEffect.Filter
        public CIImage apply(TAVVideoEffect tAVVideoEffect, CIImage cIImage, RenderInfo renderInfo) {
            if (!(tAVVideoEffect instanceof VideoEffectProxy)) {
                return cIImage;
            }
            VideoEffectProxy videoEffectProxy = (VideoEffectProxy) tAVVideoEffect;
            List<TAVVideoEffect> effects = videoEffectProxy.getEffects();
            if (videoEffectProxy.isAutoCheckEffectRemove() || this.onEffectRemove) {
                checkRuntimeRelease(effects);
            }
            for (TAVVideoEffect tAVVideoEffect2 : effects) {
                TAVVideoEffect.Filter cacheFilter = getCacheFilter(tAVVideoEffect2);
                if (cacheFilter != null) {
                    long jNanoTime = System.nanoTime();
                    String reportKey = cacheFilter instanceof IReportable ? ((IReportable) cacheFilter).getReportKey() : null;
                    cIImage = cacheFilter.apply(tAVVideoEffect2, cIImage, renderInfo);
                    if (!TextUtils.isEmpty(reportKey)) {
                        this.reportSession.tick(reportKey, System.nanoTime() - jNanoTime);
                    }
                }
            }
            return cIImage;
        }

        @Override // com.tencent.tavkit.report.IReportable
        public String getReportKey() {
            return MemoryReportHelper.appendReportKey(this.filterMap.values());
        }

        public void notifyOnEffectRemove() {
            this.onEffectRemove = true;
        }

        @Override // com.tencent.tavkit.composition.video.TAVVideoEffect.Filter
        public synchronized void release() {
            Iterator<TAVVideoEffect.Filter> it = this.filterMap.values().iterator();
            while (it.hasNext()) {
                it.next().release();
            }
            this.filterMap.clear();
            this.reportSession.commit();
        }
    }

    @Override // com.tencent.tavkit.composition.video.TAVVideoEffect
    public TAVVideoEffect.Filter createFilter() {
        FilterProxy filterProxy = new FilterProxy();
        this.filterProxies.add(filterProxy);
        return filterProxy;
    }

    @Override // com.tencent.tavkit.composition.video.TAVVideoEffect
    public String effectId() {
        return "VideoEffectProxy" + Integer.toHexString(hashCode());
    }

    public synchronized List<TAVVideoEffect> getEffects() {
        return this.effects;
    }

    public boolean isAutoCheckEffectRemove() {
        return this.autoCheckEffectRemove;
    }

    public void notifyOnEffectRemove() {
        Iterator<FilterProxy> it = this.filterProxies.iterator();
        while (it.hasNext()) {
            it.next().notifyOnEffectRemove();
        }
    }

    public void setAutoCheckEffectRemove(boolean z16) {
        this.autoCheckEffectRemove = z16;
    }

    public synchronized void setEffects(CopyOnWriteArrayList<TAVVideoEffect> copyOnWriteArrayList) {
        this.effects = copyOnWriteArrayList;
    }
}
