package c72;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public final class a2 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ b2 f19992d;

    /* renamed from: e */
    public final /* synthetic */ us4.n f19993e;

    public a2(b2 b2Var, us4.n nVar) {
        this.f19992d = b2Var;
        this.f19993e = nVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        b2 b2Var = this.f19992d;
        View view = b2Var.f20007i;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        View view2 = b2Var.f20007i;
        if (view2 != null) {
            view2.post(new z1(this.f19993e));
        }
    }
}
