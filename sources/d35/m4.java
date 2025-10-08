package d35;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.xa;

/* loaded from: classes.dex */
public final class m4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o4 f207929d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(o4 o4Var) {
        super(1);
        this.f207929d = o4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.e eVar;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        o4 o4Var = this.f207929d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            AppCompatActivity activity = o4Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) activity;
            mMActivity.hideActionbarLine();
            if (state.e()) {
                mMActivity.addTextOptionMenu(1, o4Var.getString(R.string.v5), new l4(o4Var), null, xa.GREEN);
                o4Var.I3(state);
                mMActivity.getMMTitleView().setMaxWidth(((Number) ((oh5.n) o4Var.f207939d).getValue()).intValue());
            }
        }
        if (state.e()) {
            ft4.d dVar2 = state.f233567d;
            if (dVar2 != null && (dVar2 instanceof x25.r0) && (eVar = ((x25.r0) dVar2).f233568a) != null && (eVar instanceof x25.u0)) {
                if (((x25.u0) eVar).f419649b == x25.s0.f419636d) {
                    o4Var.I3(state);
                }
            }
            ft4.d dVar3 = state.f233567d;
            if (dVar3 != null && (dVar3 instanceof x25.v0)) {
                o4Var.I3(state);
            }
            ft4.d dVar4 = state.f233567d;
            if (dVar4 != null && (dVar4 instanceof x25.i0)) {
                o4Var.I3(state);
            }
            ft4.d dVar5 = state.f233567d;
            if (dVar5 != null && (dVar5 instanceof x25.k0)) {
                o4Var.I3(state);
            }
            ft4.d dVar6 = state.f233567d;
            if (dVar6 != null && (dVar6 instanceof x25.h0)) {
                o4Var.I3(state);
            }
            ft4.d dVar7 = state.f233567d;
            if (dVar7 != null && (dVar7 instanceof x25.p)) {
                o4Var.I3(state);
            }
        }
        return oh5.f0.f319900a;
    }
}
