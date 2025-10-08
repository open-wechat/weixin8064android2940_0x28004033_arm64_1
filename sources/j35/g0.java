package j35;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.xa;
import x25.r0;
import x25.s0;
import x25.u0;
import x25.v0;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n0 f276544d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(n0 n0Var) {
        super(1);
        this.f276544d = n0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.e eVar;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        n0 n0Var = this.f276544d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            AppCompatActivity activity = n0Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) activity;
            if (state.e()) {
                mMActivity.addTextOptionMenu(1, (String) ((oh5.n) n0Var.f276562e).getValue(), new f0(n0Var), null, xa.a(((Number) ((oh5.n) n0Var.f276561d).getValue()).intValue()));
                n0Var.K3(state);
            }
        }
        if (state.e()) {
            ft4.d dVar2 = state.f233567d;
            if (dVar2 != null && (dVar2 instanceof r0) && (eVar = ((r0) dVar2).f233568a) != null && (eVar instanceof u0)) {
                if (((u0) eVar).f419649b == s0.f419636d) {
                    n0Var.K3(state);
                }
            }
            ft4.d dVar3 = state.f233567d;
            if (dVar3 != null && (dVar3 instanceof v0)) {
                n0Var.K3(state);
            }
            ft4.d dVar4 = state.f233567d;
            if (dVar4 != null && (dVar4 instanceof x25.i0)) {
                n0Var.K3(state);
            }
            ft4.d dVar5 = state.f233567d;
            if (dVar5 != null && (dVar5 instanceof x25.h0)) {
                n0Var.K3(state);
            }
            ft4.d dVar6 = state.f233567d;
            if (dVar6 != null && (dVar6 instanceof x25.p)) {
                n0Var.K3(state);
            }
        }
        return oh5.f0.f319900a;
    }
}
