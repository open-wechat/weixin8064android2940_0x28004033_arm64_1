package fl3;

import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import nt0.kc;

/* loaded from: classes4.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e3 f231347d = new e3();

    public e3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        androidx.lifecycle.c1 c1VarA;
        o oVar = new o();
        oVar.I0("test_" + kc.c());
        oVar.J0("\u8fd9\u662f\u4e00\u6761\u6d4b\u8bd5\u6d88\u606f");
        oVar.P0(kc.c());
        hi5.d dVar = hi5.e.f262034d;
        oVar.K0(dVar.c());
        oVar.O0((short) 1);
        oVar.L0(dVar.f());
        oVar.G0(dVar.j());
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(d.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(d.class);
        }
        MvvmStorage.I3(((d) c1VarA).C3(k.class), oVar, false, false, false, 14, null);
        return oh5.f0.f319900a;
    }
}
