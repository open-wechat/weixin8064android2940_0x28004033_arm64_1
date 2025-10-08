package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes12.dex */
public class w0 implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ d2 f7174d;

    /* renamed from: e */
    public final /* synthetic */ x0 f7175e;

    public w0(x0 x0Var, d2 d2Var) {
        this.f7175e = x0Var;
        this.f7174d = d2Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        d2 d2Var = this.f7174d;
        Fragment fragment = d2Var.f6980c;
        d2Var.j();
        n3.f((ViewGroup) fragment.mView.getParent(), this.f7175e.f7187d).e();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
