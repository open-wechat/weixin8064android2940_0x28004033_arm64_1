package r55;

import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class c implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ t f342617d;

    public c(t tVar) {
        this.f342617d = tVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        t tVar = this.f342617d;
        tVar.f342664f.setOnTouchListener(tVar.D);
    }
}
