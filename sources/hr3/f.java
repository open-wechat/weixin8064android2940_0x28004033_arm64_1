package hr3;

import android.text.TextUtils;
import bv3.b0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;

/* loaded from: classes4.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final Map f264556a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f264557b = new ConcurrentHashMap();

    public e a(e eVar) {
        SnsMethodCalculate.markStartTimeMs("offerTask", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
        if (eVar != null) {
            String str = eVar.f264551a;
            if (!TextUtils.isEmpty(str)) {
                SnsMethodCalculate.markStartTimeMs("shouldPrefetch", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                boolean zIsEmpty = TextUtils.isEmpty(str);
                Map map = this.f264556a;
                boolean z16 = false;
                if (zIsEmpty) {
                    m2.j("SnsAd.H5Prefetch", "the task info is empty!", null);
                    SnsMethodCalculate.markEndTimeMs("shouldPrefetch", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                } else if (((ConcurrentHashMap) map).containsKey(str)) {
                    m2.j("SnsAd.H5Prefetch", "the task key is in pending task, the task key is : " + str, null);
                    SnsMethodCalculate.markEndTimeMs("shouldPrefetch", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    d dVar = (d) ((ConcurrentHashMap) this.f264557b).get(str);
                    if (dVar == null || jCurrentTimeMillis >= dVar.f264550b + 600000) {
                        int i16 = eVar.f264552b;
                        if (i16 == 0) {
                            SnsMethodCalculate.markStartTimeMs("shouldPrefetchOuterInfo", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                            SnsInfo snsInfo = eVar.f264554d;
                            if (snsInfo == null || !snsInfo.isAd()) {
                                m2.j("SnsAd.H5Prefetch", "the sns info is not ad!", null);
                                SnsMethodCalculate.markEndTimeMs("shouldPrefetchOuterInfo", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                            } else {
                                SnsMethodCalculate.markEndTimeMs("shouldPrefetchOuterInfo", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                                z16 = true;
                            }
                            SnsMethodCalculate.markEndTimeMs("shouldPrefetch", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                        } else if (i16 == 1) {
                            SnsMethodCalculate.markStartTimeMs("shouldPrefetchNativeLanding", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                            if (b0.d(eVar.f264553c)) {
                                m2.j("SnsAd.H5Prefetch", "the urls is empty!", null);
                                SnsMethodCalculate.markEndTimeMs("shouldPrefetchNativeLanding", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                            } else {
                                SnsMethodCalculate.markEndTimeMs("shouldPrefetchNativeLanding", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                                z16 = true;
                            }
                            SnsMethodCalculate.markEndTimeMs("shouldPrefetch", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                        } else {
                            SnsMethodCalculate.markEndTimeMs("shouldPrefetch", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                        }
                    } else {
                        m2.j("SnsAd.H5Prefetch", "the task key has been prefetch, the task key is : " + str, null);
                        SnsMethodCalculate.markEndTimeMs("shouldPrefetch", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                    }
                }
                if (!z16) {
                    SnsMethodCalculate.markEndTimeMs("offerTask", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                    return null;
                }
                m2.j("SnsAd.H5Prefetch", "the task info is to prefetch, the task key  is : " + str, null);
                ((ConcurrentHashMap) map).put(str, eVar);
                SnsMethodCalculate.markEndTimeMs("offerTask", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                return eVar;
            }
        }
        SnsMethodCalculate.markEndTimeMs("offerTask", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
        return null;
    }

    public final void b(e eVar) {
        SnsMethodCalculate.markStartTimeMs("publishTask", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
        if (eVar != null && !TextUtils.isEmpty(eVar.f264551a) && t0.f344539d != null) {
            ((t0) t0.f344539d).g(new c(this, eVar.f264551a));
        }
        SnsMethodCalculate.markEndTimeMs("publishTask", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
    }
}
