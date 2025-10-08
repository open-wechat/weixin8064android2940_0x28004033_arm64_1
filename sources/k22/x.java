package k22;

import android.view.ContextMenu;
import android.view.View;
import c75.s0;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class x implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f285841d;

    public x(s0 s0Var) {
        this.f285841d = s0Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        s0 s0Var = this.f285841d;
        contextMenu.add(0, 0, 0, s0Var.f20431e.getString(R.string.f6g));
        contextMenu.add(1, 0, 0, s0Var.f20431e.getString(R.string.dbg));
    }
}
