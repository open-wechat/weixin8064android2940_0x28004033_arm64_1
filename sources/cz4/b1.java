package cz4;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class b1 implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ f1 f207074d;

    /* renamed from: e */
    public final /* synthetic */ View f207075e;

    public b1(f1 f1Var, View view) {
        this.f207074d = f1Var;
        this.f207075e = view;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        f1 f1Var = this.f207074d;
        f1Var.getClass();
        View view2 = this.f207075e;
        contextMenu.add(0, 0, 0, view2.getContext().getString(R.string.i29));
        contextMenu.add(0, f1Var.f207059e, 0, view2.getContext().getString(R.string.b1o));
        contextMenu.add(0, f1Var.f207060f, 0, view2.getContext().getString(R.string.fgq));
        contextMenu.add(0, f1Var.f207061g, 0, view2.getContext().getString(R.string.b3p));
    }
}
