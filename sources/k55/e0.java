package k55;

import android.view.View;
import com.tencent.mm.ui.kk;

/* loaded from: classes12.dex */
public final class e0 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f286444d;

    public e0(k0 k0Var) {
        this.f286444d = k0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        StringBuilder sb6 = new StringBuilder("onViewDetachedFromWindow:");
        k0 k0Var = this.f286444d;
        sb6.append(k0Var.M);
        kk.a("SelectableEditTextHelper", sb6.toString(), new Object[0]);
        if (k0Var.M) {
            return;
        }
        k0Var.b();
    }
}
