package gr3;

import bv3.b0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import hr3.e;
import hr3.f;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final a f255494b = new a();

    /* renamed from: a, reason: collision with root package name */
    public final f f255495a = new f();

    public void a(String str, String[] strArr) {
        e eVarA;
        SnsMethodCalculate.markStartTimeMs("publish", "com.tencent.mm.plugin.sns.ad.h5.H5PrefetchManager");
        try {
            f fVar = this.f255495a;
            fVar.getClass();
            SnsMethodCalculate.markStartTimeMs("publish", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
            SnsMethodCalculate.markStartTimeMs("offerTask", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
            if (str == null || b0.d(strArr)) {
                SnsMethodCalculate.markEndTimeMs("offerTask", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
                eVarA = null;
            } else {
                eVarA = fVar.a(new e(str, strArr));
                SnsMethodCalculate.markEndTimeMs("offerTask", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
            }
            fVar.b(eVarA);
            SnsMethodCalculate.markEndTimeMs("publish", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("publish", "com.tencent.mm.plugin.sns.ad.h5.H5PrefetchManager");
    }
}
