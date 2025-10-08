package cz4;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class w0 implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f207273d;

    /* renamed from: e */
    public final /* synthetic */ View f207274e;

    public w0(a1 a1Var, View view) {
        this.f207273d = a1Var;
        this.f207274e = view;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        a1 a1Var = this.f207273d;
        a1Var.getClass();
        View view2 = this.f207274e;
        contextMenu.add(0, 0, 0, view2.getContext().getString(R.string.i29));
        contextMenu.add(0, a1Var.f207059e, 0, view2.getContext().getString(R.string.b1o));
        contextMenu.add(0, a1Var.f207060f, 0, view2.getContext().getString(R.string.fgq));
        contextMenu.add(0, a1Var.f207061g, 0, view2.getContext().getString(R.string.b3p));
    }
}
