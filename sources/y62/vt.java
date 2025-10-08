package y62;

import android.widget.PopupWindow;
import wq4.dp1;

/* loaded from: classes3.dex */
public final class vt implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wt f432020d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dp1 f432021e;

    public vt(wt wtVar, dp1 dp1Var) {
        this.f432020d = wtVar;
        this.f432021e = dp1Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f432020d.f432098m.remove(Integer.valueOf(this.f432021e.getInteger(1)));
    }
}
