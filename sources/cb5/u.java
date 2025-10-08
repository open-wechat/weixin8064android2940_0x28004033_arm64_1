package cb5;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes14.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ View f21991d;

    /* renamed from: e */
    public final /* synthetic */ f0 f21992e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(View view, f0 f0Var) {
        super(1);
        this.f21991d = view;
        this.f21992e = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        MotionEvent e16 = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(e16, "e");
        View view = this.f21991d;
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        f0 f0Var = this.f21992e;
        float f16 = scaledTouchSlop;
        if (wa5.l.b(f0Var.f21909g) < f16 && wa5.l.c(f0Var.f21909g) < f16) {
            if (view.isLongClickable()) {
                view.performLongClick();
                z16 = true;
            } else {
                z16 = false;
            }
            f0Var.f21904b = z16;
        }
        return oh5.f0.f319900a;
    }
}
