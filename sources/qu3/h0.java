package qu3;

import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.w6;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import wq4.q84;

/* loaded from: classes4.dex */
public final class h0 {

    /* renamed from: a */
    public static final h0 f340312a = new h0();

    /* renamed from: b */
    public static final Map f340313b = new LinkedHashMap();

    /* renamed from: c */
    public static final Map f340314c = new LinkedHashMap();

    /* renamed from: d */
    public static final Set f340315d = new LinkedHashSet();

    /* renamed from: e */
    public static final Set f340316e = new LinkedHashSet();

    public static final i2 b(String cacheName) {
        i2 i2Var;
        SnsMethodCalculate.markStartTimeMs("getThumbDownloadChannelById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
        kotlin.jvm.internal.o.g(cacheName, "cacheName");
        Map map = f340313b;
        synchronized (map) {
            try {
                if (!map.containsKey(cacheName) || ((LinkedHashMap) map).get(cacheName) == null) {
                    map.put(cacheName, h3.a(null));
                    Object obj = ((LinkedHashMap) map).get(cacheName);
                    kotlin.jvm.internal.o.d(obj);
                    i2Var = (i2) obj;
                } else {
                    Object obj2 = ((LinkedHashMap) map).get(cacheName);
                    kotlin.jvm.internal.o.d(obj2);
                    i2Var = (i2) obj2;
                }
            } finally {
                SnsMethodCalculate.markEndTimeMs("getThumbDownloadChannelById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
            }
        }
        return i2Var;
    }

    public static final i2 c(String mediaId) {
        i2 i2Var;
        SnsMethodCalculate.markStartTimeMs("getVideoDownloadChannelById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        Map map = f340314c;
        synchronized (map) {
            try {
                if (!map.containsKey(mediaId) || ((LinkedHashMap) map).get(mediaId) == null) {
                    map.put(mediaId, h3.a(null));
                    Object obj = ((LinkedHashMap) map).get(mediaId);
                    kotlin.jvm.internal.o.d(obj);
                    i2Var = (i2) obj;
                } else {
                    Object obj2 = ((LinkedHashMap) map).get(mediaId);
                    kotlin.jvm.internal.o.d(obj2);
                    i2Var = (i2) obj2;
                }
            } finally {
                SnsMethodCalculate.markEndTimeMs("getVideoDownloadChannelById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
            }
        }
        return i2Var;
    }

    public static final void d(String str) {
        SnsMethodCalculate.markStartTimeMs("removeThumbDownloadChannelById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("removeThumbDownloadChannelById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
            return;
        }
        Map map = f340313b;
        synchronized (map) {
            try {
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("removeThumbDownloadChannelById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("removeThumbDownloadChannelById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
    }

    public static final void e(String str, z zVar) {
        SnsMethodCalculate.markStartTimeMs("setThumbDownloadValue", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("setThumbDownloadValue", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
            return;
        }
        if (zVar == null) {
            SnsMethodCalculate.markEndTimeMs("setThumbDownloadValue", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
            return;
        }
        Set set = f340315d;
        synchronized (set) {
            try {
                if (set.contains(str)) {
                    ((g3) b(str)).i(zVar);
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("setThumbDownloadValue", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("setThumbDownloadValue", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
    }

    public final kotlinx.coroutines.flow.j a(SnsInfo snsInfo, com.tencent.mm.plugin.sns.model.i1 i1Var, q84 q84Var, w6 w6Var) {
        SnsMethodCalculate.markStartTimeMs("getSightDownloadFlow", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
        if (i1Var == null) {
            kotlinx.coroutines.flow.p pVar = new kotlinx.coroutines.flow.p(new a0[0]);
            SnsMethodCalculate.markEndTimeMs("getSightDownloadFlow", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
            return pVar;
        }
        if (q84Var == null) {
            kotlinx.coroutines.flow.p pVar2 = new kotlinx.coroutines.flow.p(new a0[0]);
            SnsMethodCalculate.markEndTimeMs("getSightDownloadFlow", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
            return pVar2;
        }
        q84Var.N = true;
        nr3.e0.b(snsInfo, q84Var);
        Set set = f340316e;
        synchronized (set) {
            try {
                String str = q84Var.f408099d;
                if (str == null) {
                    str = "";
                }
                set.add(str);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("getSightDownloadFlow", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
                throw th6;
            }
        }
        String strD = f6.d(l4.ga(), q84Var.f408099d);
        kotlin.jvm.internal.o.f(strD, "getMediaFilePath(...)");
        String strT = pw3.x0.T(q84Var);
        kotlin.jvm.internal.o.f(strT, "getSnsSightName(...)");
        String strConcat = com.tencent.mm.vfs.w6.k(strD.concat(strT)) ? strD.concat(strT) : null;
        if (!(strConcat == null || wk5.n0.K(strConcat))) {
            String Id = q84Var.f408099d;
            kotlin.jvm.internal.o.f(Id, "Id");
            kotlinx.coroutines.flow.q qVar = new kotlinx.coroutines.flow.q(new a0(Id, strConcat, y.f340401f));
            SnsMethodCalculate.markEndTimeMs("getSightDownloadFlow", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
            return qVar;
        }
        String Id2 = q84Var.f408099d;
        kotlin.jvm.internal.o.f(Id2, "Id");
        ((g3) c(Id2)).i(null);
        m2.j("AdMediaDownloadHelper", "down load sight is " + q84Var.f408099d + " url: " + q84Var.f408102g, null);
        l4.sd().postDelayed(new b0(q84Var, w6Var), 0L);
        String Id3 = q84Var.f408099d;
        kotlin.jvm.internal.o.f(Id3, "Id");
        kotlinx.coroutines.flow.h0 h0Var = new kotlinx.coroutines.flow.h0(new kotlinx.coroutines.flow.q(new a0(Id3, null, y.f340399d)), new e0(q84Var, null));
        SnsMethodCalculate.markEndTimeMs("getSightDownloadFlow", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
        return h0Var;
    }

    public final void f(SnsInfo snsInfo, q84 q84Var, w6 w6Var) {
        SnsMethodCalculate.markStartTimeMs("triggerDownloadMediaSight", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("triggerDownloadMediaSight", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
            return;
        }
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("triggerDownloadMediaSight", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
            return;
        }
        boolean z16 = true;
        q84Var.N = true;
        Set set = f340316e;
        synchronized (set) {
            try {
                String str = q84Var.f408099d;
                if (str == null) {
                    str = "";
                }
                set.add(str);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("triggerDownloadMediaSight", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
                throw th6;
            }
        }
        nr3.e0.b(snsInfo, q84Var);
        String strD = f6.d(l4.ga(), q84Var.f408099d);
        kotlin.jvm.internal.o.f(strD, "getMediaFilePath(...)");
        String strT = pw3.x0.T(q84Var);
        kotlin.jvm.internal.o.f(strT, "getSnsSightName(...)");
        String strConcat = com.tencent.mm.vfs.w6.k(strD.concat(strT)) ? strD.concat(strT) : null;
        if (strConcat != null && !wk5.n0.K(strConcat)) {
            z16 = false;
        }
        if (z16) {
            l4.sd().postDelayed(new g0(q84Var, w6Var), 0L);
        }
        SnsMethodCalculate.markEndTimeMs("triggerDownloadMediaSight", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
    }
}
