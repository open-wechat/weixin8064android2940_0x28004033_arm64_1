package j43;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class x implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f276789d;

    public x(k0 k0Var, j0 j0Var) {
        this.f276789d = j0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f276789d.f276696c.setBackgroundColor(0);
    }
}
