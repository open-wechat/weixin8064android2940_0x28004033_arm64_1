package d35;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f207930d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(o0 o0Var) {
        super(1);
        this.f207930d = o0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            o0 o0Var = this.f207930d;
            AppCompatActivity activity = o0Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) activity;
            mMActivity.setActionbarColor(o0Var.getResources().getColor(R.color.f35332c));
            mMActivity.setNavigationbarColor(o0Var.getResources().getColor(R.color.f35332c));
            int iE = lk.e(o0Var.getActivity(), R.dimen.f36518cz);
            if (eo.h.c(23)) {
                mMActivity.getController().Q0(gk.c(o0Var.getActivity(), R.raw.icons_outlined_arrow_down, o0Var.getResources().getColor(R.color.FG_0), o0Var.getResources().getColor(R.color.BW_0_Alpha_0_0_3), iE, iE * 0.5f));
            }
        }
        return oh5.f0.f319900a;
    }
}
