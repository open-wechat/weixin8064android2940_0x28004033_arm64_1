package uu3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z3 {

    /* renamed from: e, reason: collision with root package name */
    public static final t3 f376104e = new t3(null);

    /* renamed from: f, reason: collision with root package name */
    public static volatile z3 f376105f;

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.u2 f376106a = new com.tencent.mm.sdk.platformtools.u2(5);

    /* renamed from: b, reason: collision with root package name */
    public kotlinx.coroutines.x0 f376107b;

    /* renamed from: c, reason: collision with root package name */
    public Activity f376108c;

    /* renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.q0 f376109d;

    public z3() {
        int i16 = kotlinx.coroutines.q0.J0;
        this.f376109d = new y3(kotlinx.coroutines.p0.f293213d);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(uu3.z3 r12, com.tencent.mm.plugin.sns.storage.SnsInfo r13) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.z3.a(uu3.z3, com.tencent.mm.plugin.sns.storage.SnsInfo):void");
    }

    public static final z3 c() {
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
        z3 z3VarA = f376104e.a();
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
        return z3VarA;
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("clearPreload", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.Preloader", "clearPreload", null);
        synchronized (this.f376106a) {
            try {
                kotlinx.coroutines.y0.c(d(), null);
                this.f376107b = null;
                this.f376106a.c(-1);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("clearPreload", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
                throw th6;
            }
        }
        this.f376108c = null;
        SnsMethodCalculate.markEndTimeMs("clearPreload", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
    }

    public final kotlinx.coroutines.x0 d() {
        kotlinx.coroutines.x0 x0Var;
        SnsMethodCalculate.markStartTimeMs("getPreloaderScope", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
        synchronized (this.f376106a) {
            try {
                if (this.f376107b == null) {
                    this.f376107b = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c);
                }
                x0Var = this.f376107b;
                kotlin.jvm.internal.o.d(x0Var);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("getPreloaderScope", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getPreloaderScope", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
        return x0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final uu3.q4 e(java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.z3.e(java.lang.String, java.lang.String):uu3.q4");
    }

    public final boolean f() {
        SnsMethodCalculate.markStartTimeMs("isFinishing", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
        Activity activity = this.f376108c;
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            SnsMethodCalculate.markEndTimeMs("isFinishing", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.e("DynamicView.Preloader", "isFinishing=true, act=" + this.f376108c, null);
        SnsMethodCalculate.markEndTimeMs("isFinishing", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
        return true;
    }
}
