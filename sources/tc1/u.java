package tc1;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class u implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f363565d;

    public u(k0 k0Var) {
        this.f363565d = k0Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        k0 k0Var = this.f363565d;
        if (contextMenu != null) {
            contextMenu.add(0, 0, 0, k0Var.f363519d.getString(R.string.a5g));
        } else {
            k0Var.getClass();
        }
    }
}
