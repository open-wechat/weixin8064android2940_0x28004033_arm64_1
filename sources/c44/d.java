package c44;

import android.widget.PopupWindow;
import com.tencent.mm.plugin.taskbar.ui.TaskBarView;

/* loaded from: classes9.dex */
public final class d implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f19540d;

    public d(h hVar) {
        this.f19540d = hVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ((TaskBarView) this.f19540d.getCallback()).f162643z2 = false;
    }
}
