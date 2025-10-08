package k55;

import android.view.View;
import com.tencent.mm.ui.kk;

/* loaded from: classes3.dex */
public final class c0 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f286421d;

    public c0(k0 k0Var) {
        this.f286421d = k0Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        k0 k0Var = this.f286421d;
        if (k0Var.f286490z) {
            kk.a("SelectableEditTextHelper", "onFocusChange:" + z16, new Object[0]);
            if (!z16) {
                k0Var.i(false);
            }
        }
        View.OnFocusChangeListener onFocusChangeListener = k0Var.f286481q;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z16);
        }
    }
}
