package e32;

import android.widget.PopupWindow;

/* loaded from: classes2.dex */
public final class p implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PopupWindow.OnDismissListener f218237d;

    public p(PopupWindow.OnDismissListener onDismissListener) {
        this.f218237d = onDismissListener;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        this.f218237d.onDismiss();
    }
}
