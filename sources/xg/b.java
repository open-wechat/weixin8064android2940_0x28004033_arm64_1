package xg;

import dh.h2;
import dh.i2;
import java.util.concurrent.atomic.AtomicBoolean;
import yg.a2;
import yg.d2;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public int f423237a;

    /* renamed from: b, reason: collision with root package name */
    public int f423238b;

    /* renamed from: c, reason: collision with root package name */
    public int f423239c;

    /* renamed from: d, reason: collision with root package name */
    public int f423240d;

    /* renamed from: e, reason: collision with root package name */
    public int f423241e;

    /* renamed from: f, reason: collision with root package name */
    public int f423242f;

    /* renamed from: g, reason: collision with root package name */
    public int f423243g;

    /* renamed from: h, reason: collision with root package name */
    public int f423244h;

    /* renamed from: j, reason: collision with root package name */
    public int f423246j;

    /* renamed from: l, reason: collision with root package name */
    public int f423248l;

    /* renamed from: n, reason: collision with root package name */
    public long f423250n;

    /* renamed from: o, reason: collision with root package name */
    public AtomicBoolean f423251o;

    /* renamed from: i, reason: collision with root package name */
    public String f423245i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f423247k = "";

    /* renamed from: m, reason: collision with root package name */
    public boolean f423249m = false;

    public static b a() {
        wg.u uVar;
        if (!pg.d.c() || (uVar = (wg.u) pg.d.d().a(wg.u.class)) == null) {
            return b(1L);
        }
        a aVar = new a(uVar.f391888h);
        aVar.f423249m = true;
        return aVar;
    }

    public static b b(long j16) {
        if (j16 <= 0) {
            j16 = 0;
        }
        b bVar = new b();
        bVar.f423250n = j16;
        yg.w wVar = (yg.w) wg.a.a(yg.w.class);
        if (wVar != null) {
            yg.v vVarK = wVar.k(j16);
            if (vVarK.f436355c) {
                bVar.f423237a = ((Long) vVarK.f436509e.f436542a).intValue();
                bVar.f423238b = ((Long) vVarK.f436510f.f436542a).intValue();
                bVar.f423239c = ((Long) vVarK.f436511g.f436542a).intValue();
                bVar.f423240d = ((Long) vVarK.f436512h.f436542a).intValue();
                i2 i2VarL = wVar.l(j16);
                h2 h2VarB = i2VarL.b();
                if (h2VarB != null) {
                    bVar.f423245i = h2VarB.f211369a;
                    bVar.f423246j = h2VarB.f211370b;
                    h2 h2VarC = i2VarL.c();
                    if (h2VarC != null) {
                        bVar.f423247k = h2VarC.f211369a;
                        bVar.f423248l = h2VarC.f211370b;
                    }
                    d2 d2Var = (d2) wg.a.a(d2.class);
                    if (d2Var != null) {
                        a2 a2VarM = d2Var.m(j16);
                        if (a2VarM.f436355c) {
                            bVar.f423241e = ((Long) a2VarM.f436290e.f436542a).intValue();
                            bVar.f423242f = ((Long) a2VarM.f436291f.f436542a).intValue();
                            bVar.f423243g = ((Long) a2VarM.f436292g.f436542a).intValue();
                            bVar.f423244h = ((Long) a2VarM.f436293h.f436542a).intValue();
                            bVar.f423249m = true;
                        }
                    }
                }
            }
        }
        return bVar;
    }

    public int c() {
        AtomicBoolean atomicBoolean = this.f423251o;
        if ((atomicBoolean != null && atomicBoolean.get()) || this.f423237a >= 50) {
            return 1;
        }
        if (this.f423239c >= 50) {
            return 3;
        }
        return this.f423240d >= 50 ? 4 : 2;
    }

    public int d() {
        if (this.f423241e >= 50) {
            return 1;
        }
        if (this.f423243g >= 50) {
            return 3;
        }
        return this.f423244h >= 50 ? 4 : 2;
    }

    public long e() {
        return Math.max(1L, this.f423250n / 60000);
    }

    public boolean f() {
        return c() == 3;
    }

    public boolean g() {
        return d() == 1;
    }

    public boolean h() {
        AtomicBoolean atomicBoolean = this.f423251o;
        return atomicBoolean != null ? atomicBoolean.get() : c() == 1;
    }

    public String toString() {
        return "AppStats{appFgRatio=" + this.f423237a + ", appBgRatio=" + this.f423238b + ", appFgSrvRatio=" + this.f423239c + ", appFloatRatio=" + this.f423240d + ", devChargingRatio=" + this.f423241e + ", devUnChargingRatio=" + this.f423242f + ", devSceneOffRatio=" + this.f423243g + ", devLowEnergyRatio=" + this.f423244h + ", sceneTop1='" + this.f423245i + "', sceneTop1Ratio=" + this.f423246j + ", sceneTop2='" + this.f423247k + "', sceneTop2Ratio=" + this.f423248l + ", isValid=" + this.f423249m + ", duringMillis=" + this.f423250n + ", foregroundOverride=" + this.f423251o + '}';
    }
}
