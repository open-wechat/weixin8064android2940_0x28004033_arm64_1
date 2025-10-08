package j52;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;

/* loaded from: classes.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f276948d;

    public d0(v1 v1Var) {
        this.f276948d = v1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v1 v1Var = this.f276948d;
        TextView textView = (TextView) ((oh5.n) v1Var.f277253h).getValue();
        kotlin.jvm.internal.o.f(textView, "access$getGiftTotalPrice(...)");
        int i16 = ah0.v.s(textView)[1];
        MaxHeightWxRecyclerView maxHeightWxRecyclerViewG3 = v1Var.G3();
        kotlin.jvm.internal.o.f(maxHeightWxRecyclerViewG3, "access$getGiftRv(...)");
        v1Var.G3().setMaxHeight((i16 - is4.a.h(v1Var.getContext(), R.dimen.f36511cs)) - ah0.v.s(maxHeightWxRecyclerViewG3)[1]);
        v1Var.G3().invalidate();
        ma5.g gVarJ = new rb2.r(v1.R, v1.Q, v1.T, np2.c.e(v1Var.getContext()), 0, v1.P, v1.S, 1).j();
        gVarJ.K(new g1(v1Var));
        if (v1Var.getActivity() == null || !(v1Var.getActivity() instanceof MMActivity)) {
            return;
        }
        AppCompatActivity activity = v1Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) activity);
    }
}
