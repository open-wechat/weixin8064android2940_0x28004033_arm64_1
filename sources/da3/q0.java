package da3;

import android.os.Bundle;

/* loaded from: classes9.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final q0 f209499a = new q0();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f209500b = false;

    /* renamed from: c, reason: collision with root package name */
    public static String f209501c = "";

    /* renamed from: d, reason: collision with root package name */
    public static iv0.t f209502d = null;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f209503e = true;

    /* renamed from: f, reason: collision with root package name */
    public static String f209504f = "";

    /* renamed from: g, reason: collision with root package name */
    public static iv0.t f209505g;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f209506h;

    public static final void b(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicFloatBallManager", "removeMusicFloatBall needStopMusic: %s", Boolean.valueOf(z16));
        f209503e = z16;
        f209499a.a(z16);
    }

    public static final void d(iv0.r rVar) {
        Object[] objArr = new Object[3];
        objArr[0] = rVar != null ? Boolean.valueOf(rVar.T) : null;
        objArr[1] = Boolean.valueOf(f209500b);
        objArr[2] = rVar != null ? Boolean.valueOf(rVar.N) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicFloatBallManager", "resumeMusicFloatBallIfNeed isFromNewMusicPlayer: %s, isMusicMvMode: %s, showMusicFloatBall: %s", objArr);
        if (!(rVar != null && rVar.N)) {
            b(false);
            return;
        }
        if (rVar.T || f209500b) {
            rVar.T = true;
            b1 b1Var = b1.f209429a;
            b1.f209430b.s2(rVar);
        } else {
            j0 j0Var = i0.f209470a;
            if (j0Var != null) {
                j0Var.s2(rVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void e(iv0.r r8, iv0.t r9) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: da3.q0.e(iv0.r, iv0.t):void");
    }

    public static final void f(Bundle bundle) {
        if (bundle != null) {
            f209500b = true;
        }
        b1.f209429a.getClass();
        b1.f209430b.z2(bundle);
    }

    public final void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicFloatBallManager", "removeMusicBall reset: " + z16, null);
        i0.f209470a.a0();
        b1 b1Var = b1.f209429a;
        b1.f209430b.a0();
        if (z16) {
            c();
        }
    }

    public final void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicFloatBallManager", "resetMusicMvInfo", null);
        f209500b = false;
        f209502d = null;
        b1.f209429a.getClass();
        b1.f209430b.A2(null);
        b1.f209429a.getClass();
        b1.f209430b.z2(null);
    }
}
