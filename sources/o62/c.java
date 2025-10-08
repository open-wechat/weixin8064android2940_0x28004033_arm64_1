package o62;

import android.view.View;
import android.widget.PopupWindow;

/* loaded from: classes3.dex */
public final class c implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f316809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f316810e;

    public c(View view, d dVar) {
        this.f316809d = view;
        this.f316810e = dVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f316809d.setBackground(this.f316810e.f316818d);
    }
}
