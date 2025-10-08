package t72;

import android.widget.PopupWindow;

/* loaded from: classes2.dex */
public final class h implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PopupWindow.OnDismissListener f362012d;

    public h(PopupWindow.OnDismissListener onDismissListener) {
        this.f362012d = onDismissListener;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        if (!i.f362015c) {
            this.f362012d.onDismiss();
        }
        i.f362014b = null;
    }
}
