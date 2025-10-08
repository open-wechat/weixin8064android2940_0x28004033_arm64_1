package sz2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.xa;

/* loaded from: classes.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h1 f360008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(h1 h1Var) {
        super(1);
        this.f360008d = h1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        ft4.e eVar;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        h1 h1Var = this.f360008d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            AppCompatActivity activity = h1Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) activity;
            mMActivity.setActionbarColor(h1Var.getResources().getColor(R.color.c));
            mMActivity.setNavigationbarColor(h1Var.getResources().getColor(R.color.c));
            int iE = lk.e(h1Var.getActivity(), R.dimen.cz);
            int iE2 = lk.e(h1Var.getActivity(), R.dimen.cs);
            int iE3 = lk.e(h1Var.getActivity(), R.dimen.c8);
            if (eo.h.c(23)) {
                mMActivity.getController().Q0(gk.d(h1Var.getActivity(), R.raw.icons_outlined_arrow_down, h1Var.getResources().getColor(R.color.FG_0), iE2, iE3, h1Var.getResources().getColor(R.color.BW_0_Alpha_0_0_3), iE, 0.5f * iE));
            }
            if (state.e()) {
                mMActivity.addTextOptionMenu(1, (String) ((oh5.n) h1Var.f359876h).getValue(), new x0(h1Var), null, xa.a(((Number) ((oh5.n) h1Var.f359875g).getValue()).intValue()));
                h1Var.K3(state);
            }
        }
        if (state.e()) {
            ft4.d dVar2 = state.f233567d;
            if (dVar2 != null && (dVar2 instanceof x25.r0) && (eVar = ((x25.r0) dVar2).f233568a) != null && (eVar instanceof x25.u0)) {
                if (((x25.u0) eVar).f419649b == x25.s0.f419636d) {
                    h1Var.K3(state);
                }
            }
            ft4.d dVar3 = state.f233567d;
            if (dVar3 != null && (dVar3 instanceof x25.v0)) {
                h1Var.K3(state);
            }
            ft4.d dVar4 = state.f233567d;
            if (dVar4 != null && (dVar4 instanceof x25.i0)) {
                h1Var.K3(state);
            }
            ft4.d dVar5 = state.f233567d;
            if (dVar5 != null && (dVar5 instanceof x25.h0)) {
                h1Var.K3(state);
            }
            ft4.d dVar6 = state.f233567d;
            if (dVar6 != null && (dVar6 instanceof x25.p)) {
                h1Var.K3(state);
            }
        }
        return oh5.f0.f319900a;
    }
}
