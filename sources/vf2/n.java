package vf2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.viewmodel.component.ez;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import wq4.i52;
import wq4.kr2;
import wq4.nk2;

/* loaded from: classes2.dex */
public final class n extends ez {

    /* renamed from: g, reason: collision with root package name */
    public kr2 f381354g;

    /* renamed from: h, reason: collision with root package name */
    public ra f381355h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ez
    public String B3() {
        return !g12.g.f235098a.b() ? "NearbyEntrance" : "FinderLiveEntrance";
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ez
    public boolean C3() {
        if (g12.g.f235098a.b()) {
            boolean zH = ((w6) bv4.n0.c(w6.class)).ke().H();
            m2.j("Finder.RedDotUIJumpUIC", "[isIgnore] isEnableShowFinderLiveEntranceRedDot=" + zH, null);
            if (!zH) {
                return true;
            }
        } else {
            boolean zA = ((w6) bv4.n0.c(w6.class)).ke().A();
            m2.j("Finder.RedDotUIJumpUIC", "[isIgnore] isEnableShowNearByEntranceRedDot=" + zA, null);
            if (!zA) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ez
    public void D3() {
        nk2 nk2Var = this.f126271d;
        int integer = nk2Var != null ? nk2Var.getInteger(12) : 0;
        if (integer == 0) {
            ((k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
            integer = n0.f381356a.c(94);
            m2.j("Finder.RedDotUIJumpUIC", "prepareLiveSquare use last cache targetTabId=" + integer, null);
        }
        int iGa = ((v00.s) ((bc.n) bv4.n0.c(bc.n.class))).ga(94, 0);
        ((k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
        int i16 = 1005000 + integer + iGa;
        if (C3()) {
            return;
        }
        to2.g0 g0VarA3 = this.f126273f.A3(i16);
        g0VarA3.a(to2.i0.f366252e);
        g0VarA3.f366225h = 0L;
        ((k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
        i52 i52Var = new i52();
        i52Var.set(0, Integer.valueOf(integer));
        oh2.e eVarC = mh2.d.f304978a.c(i52Var);
        if (eVarC != null) {
            eVarC.i();
        }
    }

    public final void E3() {
        if (g12.g.f235098a.b()) {
            this.f381354g = ((w6) bv4.n0.c(w6.class)).ke().G0("FinderLiveEntrance");
            this.f381355h = ((w6) bv4.n0.c(w6.class)).ke().I0("FinderLiveEntrance");
        } else {
            this.f381354g = ((w6) bv4.n0.c(w6.class)).ke().G0("NearbyEntrance");
            this.f381355h = ((w6) bv4.n0.c(w6.class)).ke().I0("NearbyEntrance");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
