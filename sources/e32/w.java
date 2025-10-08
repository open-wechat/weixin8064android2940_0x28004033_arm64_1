package e32;

import android.widget.PopupWindow;

/* loaded from: classes2.dex */
public final class w implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PopupWindow.OnDismissListener f218285d;

    public w(PopupWindow.OnDismissListener onDismissListener) {
        this.f218285d = onDismissListener;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        if (!x.f218291c) {
            this.f218285d.onDismiss();
        }
        x.f218290b = null;
    }
}
