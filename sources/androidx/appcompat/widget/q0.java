package androidx.appcompat.widget;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* loaded from: classes12.dex */
public class q0 implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f5541d;

    /* renamed from: e */
    public final /* synthetic */ r0 f5542e;

    public q0(r0 r0Var, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.f5542e = r0Var;
        this.f5541d = onGlobalLayoutListener;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f5542e.L.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f5541d);
        }
    }
}
