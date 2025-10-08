package d35;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a0 f208008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a0 a0Var) {
        super(1);
        this.f208008d = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SwipeBackLayout swipeBackLayout;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        if (((x25.e) state.a(x25.e.class)) != null) {
            state.f419605g |= 64;
        }
        if (((x25.b) state.a(x25.b.class)) != null) {
            state.f419605g &= -65;
            state.f419610o.clear();
            AppCompatActivity activity = this.f208008d.getActivity();
            VASActivity vASActivity = activity instanceof VASActivity ? (VASActivity) activity : null;
            if (vASActivity != null && (swipeBackLayout = vASActivity.getSwipeBackLayout()) != null) {
                swipeBackLayout.setEnableGesture(true);
            }
        }
        return oh5.f0.f319900a;
    }
}
