package t72;

import android.widget.PopupWindow;
import c75.s0;
import com.tencent.mm.ui.widget.dialog.y0;
import yc2.q1;

/* loaded from: classes2.dex */
public final class d implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PopupWindow.OnDismissListener f362003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f362004e;

    public d(PopupWindow.OnDismissListener onDismissListener, s0 s0Var) {
        this.f362003d = onDismissListener;
        this.f362004e = s0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        this.f362003d.onDismiss();
        i.a(i.f362013a, this.f362004e, q1.Z2);
    }
}
