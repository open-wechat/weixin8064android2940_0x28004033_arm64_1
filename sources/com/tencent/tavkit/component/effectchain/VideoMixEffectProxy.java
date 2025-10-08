package com.tencent.tavkit.component.effectchain;

import android.text.TextUtils;
import com.tencent.tavkit.ciimage.CIImage;
import com.tencent.tavkit.composition.video.ImageCollection;
import com.tencent.tavkit.composition.video.RenderInfo;
import com.tencent.tavkit.composition.video.TAVVideoMixEffect;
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
public class VideoMixEffectProxy implements TAVVideoMixEffect {
    private CopyOnWriteArrayList<TAVVideoMixEffect> effects = new CopyOnWriteArrayList<>();
    private final List<FilterProxy> filterProxies = new ArrayList();
    private boolean autoCheckEffectRemove = true;

    public static class FilterProxy implements TAVVideoMixEffect.Filter, IReportable {
        private final HashMap<String, TAVVideoMixEffect.Filter> filterMap;
        private boolean onEffectRemove;
        private final FilterChainReportSession reportSession;

        private FilterProxy() {
            this.filterMap = new HashMap<>();
            this.reportSession = new FilterChainReportSession();
        }

        private void checkRuntimeRelease(List<TAVVideoMixEffect> list) {
            if (this.onEffectRemove) {
                this.onEffectRemove = false;
                ArrayList arrayList = new ArrayList();
                for (TAVVideoMixEffect tAVVideoMixEffect : list) {
                    if (!TextUtils.isEmpty(tAVVideoMixEffect.effectId())) {
                        arrayList.add(tAVVideoMixEffect.effectId());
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
        }

        private TAVVideoMixEffect.Filter getCacheFilter(TAVVideoMixEffect tAVVideoMixEffect) {
            if (tAVVideoMixEffect == null || TextUtils.isEmpty(tAVVideoMixEffect.effectId())) {
                return null;
            }
            String strEffectId = tAVVideoMixEffect.effectId();
            if (this.filterMap.containsKey(strEffectId)) {
                return this.filterMap.get(strEffectId);
            }
            TAVVideoMixEffect.Filter filterCreateFilter = tAVVideoMixEffect.createFilter();
            this.filterMap.put(strEffectId, filterCreateFilter);
            return filterCreateFilter;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void notifyOnEffectRemove() {
            this.onEffectRemove = true;
        }

        @Override // com.tencent.tavkit.composition.video.TAVVideoMixEffect.Filter
        public CIImage apply(TAVVideoMixEffect tAVVideoMixEffect, ImageCollection imageCollection, RenderInfo renderInfo) {
            if (!(tAVVideoMixEffect instanceof VideoMixEffectProxy)) {
                return null;
            }
            VideoMixEffectProxy videoMixEffectProxy = (VideoMixEffectProxy) tAVVideoMixEffect;
            List<TAVVideoMixEffect> effects = videoMixEffectProxy.getEffects();
            if (videoMixEffectProxy.isAutoCheckEffectRemove() || this.onEffectRemove) {
                checkRuntimeRelease(effects);
            }
            CIImage cIImage = null;
            for (TAVVideoMixEffect tAVVideoMixEffect2 : effects) {
                TAVVideoMixEffect.Filter cacheFilter = getCacheFilter(tAVVideoMixEffect2);
                if (cacheFilter != null) {
                    long jNanoTime = System.nanoTime();
                    String reportKey = cacheFilter instanceof IReportable ? ((IReportable) cacheFilter).getReportKey() : null;
                    CIImage cIImageApply = cacheFilter.apply(tAVVideoMixEffect2, imageCollection, renderInfo);
                    if (!TextUtils.isEmpty(reportKey)) {
                        this.reportSession.tick(reportKey, System.nanoTime() - jNanoTime);
                    }
                    cIImage = cIImageApply;
                }
            }
            return cIImage;
        }

        @Override // com.tencent.tavkit.report.IReportable
        public String getReportKey() {
            return MemoryReportHelper.appendReportKey(this.filterMap.values());
        }

        @Override // com.tencent.tavkit.composition.video.TAVVideoMixEffect.Filter
        public synchronized void release() {
            Iterator<TAVVideoMixEffect.Filter> it = this.filterMap.values().iterator();
            while (it.hasNext()) {
                it.next().release();
            }
            this.filterMap.clear();
            this.reportSession.commit();
        }
    }

    @Override // com.tencent.tavkit.composition.video.TAVVideoMixEffect
    public TAVVideoMixEffect.Filter createFilter() {
        FilterProxy filterProxy = new FilterProxy();
        this.filterProxies.add(filterProxy);
        return filterProxy;
    }

    @Override // com.tencent.tavkit.composition.video.TAVVideoMixEffect
    public String effectId() {
        return "VideoMixEffectProxy" + Integer.toHexString(hashCode());
    }

    public List<TAVVideoMixEffect> getEffects() {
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

    public void setEffects(CopyOnWriteArrayList<TAVVideoMixEffect> copyOnWriteArrayList) {
        this.effects = copyOnWriteArrayList;
    }
}
