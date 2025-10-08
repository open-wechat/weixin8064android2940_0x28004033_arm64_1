package f52;

import android.widget.PopupWindow;

/* loaded from: classes2.dex */
public final class b implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f225981d;

    public b(d dVar) {
        this.f225981d = dVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f225981d.f225986e = null;
    }
}
