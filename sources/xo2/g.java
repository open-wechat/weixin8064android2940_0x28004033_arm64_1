package xo2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;
import d05.u;
import pp2.f5;
import rg0.j1;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f425724a = new g();

    public final int a() {
        return ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("FinderAntiAddictDarkEndTime", 6);
    }

    public final int b() {
        if (d()) {
            return 0;
        }
        return ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("FinderAntiAddictDarkStartTime", 22);
    }

    public final int c() {
        if (d()) {
            return 10;
        }
        FinderTeenModeLimitVM finderTeenModeLimitVM = (FinderTeenModeLimitVM) u.f207372a.e(f5.class).a(FinderTeenModeLimitVM.class);
        if ((finderTeenModeLimitVM != null ? finderTeenModeLimitVM.C3() : 10) < 16) {
            a20 a20Var = a20.f118939a;
            return ((Number) ((o32.g) ((oh5.n) a20.Z4).getValue()).p()).intValue();
        }
        a20 a20Var2 = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f118945a5).getValue()).p()).intValue();
    }

    public final boolean d() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119065i6).getValue()).p()).intValue() == 1;
    }
}
