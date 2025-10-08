package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchFromNotifyReferrer;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;

/* loaded from: classes8.dex */
public final class x0 extends q0 implements z6 {
    public volatile com.tencent.luggage.sdk.launching.p A;

    /* renamed from: p */
    public final boolean f80429p;

    /* renamed from: q */
    public p8 f80430q;

    /* renamed from: r */
    public final LaunchParcel f80431r;

    /* renamed from: s */
    public final b1 f80432s;

    /* renamed from: t */
    public String f80433t;

    /* renamed from: u */
    public final String f80434u;

    /* renamed from: v */
    public final String f80435v;

    /* renamed from: w */
    public final int f80436w;

    /* renamed from: x */
    public final AppBrandLaunchFromNotifyReferrer f80437x;

    /* renamed from: y */
    public final HalfScreenConfig f80438y;

    /* renamed from: z */
    public final boolean f80439z;

    public x0(LaunchParcel launchParcel, String str, boolean z16, a1 a1Var, b1 b1Var) {
        super(launchParcel, a1Var);
        this.f80430q = null;
        this.f80432s = null;
        this.A = com.tencent.luggage.sdk.launching.p.LEGACY;
        this.f80431r = launchParcel;
        this.f80433t = str;
        this.f80434u = launchParcel.D;
        this.f80435v = launchParcel.E;
        this.f80436w = launchParcel.F;
        this.f80432s = b1Var;
        this.f80437x = launchParcel.G;
        this.f80429p = z16;
        this.f80438y = launchParcel.H;
        this.f80439z = launchParcel.f80031r1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPreLaunchProcessWC", "<init> username[%s] appId[%s] instanceId[%s] forceUseBackupWxaAttrs[%b]", launchParcel.f80015d, launchParcel.f80016e, str, Boolean.valueOf(z16));
    }

    /* JADX WARN: Removed duplicated region for block: B:325:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair a() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 719
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.x0.a():android.util.Pair");
    }

    public final void b(int i16) {
        try {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(369, i16);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPreLaunchProcessWC", "reportFallbackIDKey key(%d) get exception %s", Integer.valueOf(i16), th6);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.z6
    public boolean d() {
        return !this.f80431r.P.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:458:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x0859  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x0901  */
    /* JADX WARN: Removed duplicated region for block: B:672:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:693:0x0997  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x09d9  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x0a39  */
    /* JADX WARN: Removed duplicated region for block: B:743:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2622
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.x0.run():void");
    }
}
