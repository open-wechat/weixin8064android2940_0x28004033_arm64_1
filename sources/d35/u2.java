package d35;

import android.view.ViewGroup;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f207980d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(w2 w2Var) {
        super(1);
        this.f207980d = w2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        w2 w2Var = this.f207980d;
        WxRecyclerView wxRecyclerViewK = w2Var.J3().k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA != null) {
            mvvmListA.x(new n2(state));
        }
        if (((x25.r0) state.a(x25.r0.class)) != null) {
            WxRecyclerView wxRecyclerViewK2 = w2Var.J3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK2, "getSelectContactRv(...)");
            MvvmList mvvmListA2 = pb3.u0.a(wxRecyclerViewK2);
            if (mvvmListA2 != null) {
                mvvmListA2.x(new o2(state));
            }
        }
        if (((x25.v0) state.a(x25.v0.class)) != null) {
            WxRecyclerView wxRecyclerViewK3 = w2Var.J3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK3, "getSelectContactRv(...)");
            MvvmList mvvmListA3 = pb3.u0.a(wxRecyclerViewK3);
            if (mvvmListA3 != null) {
                mvvmListA3.x(new p2(state));
            }
        }
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.y0)) {
            x25.y0 y0Var = (x25.y0) dVar;
            ViewGroup.LayoutParams layoutParams = w2Var.J3().k().getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = y0Var.f419663b;
            }
            w2Var.J3().k().setLayoutParams(layoutParams);
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.i0)) {
            WxRecyclerView wxRecyclerViewK4 = w2Var.J3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK4, "getSelectContactRv(...)");
            MvvmList mvvmListA4 = pb3.u0.a(wxRecyclerViewK4);
            if (mvvmListA4 != null) {
                mvvmListA4.x(new q2(state));
            }
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof x25.k0)) {
            WxRecyclerView wxRecyclerViewK5 = w2Var.J3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK5, "getSelectContactRv(...)");
            MvvmList mvvmListA5 = pb3.u0.a(wxRecyclerViewK5);
            if (mvvmListA5 != null) {
                mvvmListA5.x(new r2(state));
            }
        }
        ft4.d dVar4 = state.f233567d;
        if (dVar4 != null && (dVar4 instanceof x25.h0)) {
            WxRecyclerView wxRecyclerViewK6 = w2Var.J3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK6, "getSelectContactRv(...)");
            MvvmList mvvmListA6 = pb3.u0.a(wxRecyclerViewK6);
            if (mvvmListA6 != null) {
                mvvmListA6.x(new s2(state));
            }
        }
        ft4.d dVar5 = state.f233567d;
        if (dVar5 != null && (dVar5 instanceof x25.p)) {
            WxRecyclerView wxRecyclerViewK7 = w2Var.J3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK7, "getSelectContactRv(...)");
            MvvmList mvvmListA7 = pb3.u0.a(wxRecyclerViewK7);
            if (mvvmListA7 != null) {
                mvvmListA7.x(new t2(state));
            }
        }
        return oh5.f0.f319900a;
    }
}
