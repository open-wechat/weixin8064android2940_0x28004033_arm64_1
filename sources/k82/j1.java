package k82;

import android.widget.PopupWindow;

/* loaded from: classes3.dex */
public final class j1 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f287184d;

    public j1(l1 l1Var) {
        this.f287184d = l1Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f287184d.f287197c.invoke();
    }
}
