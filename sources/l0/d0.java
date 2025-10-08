package l0;

import android.widget.PopupWindow;

/* loaded from: classes12.dex */
public class d0 implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ e0 f294865d;

    public d0(e0 e0Var) {
        this.f294865d = e0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f294865d.c();
    }
}
