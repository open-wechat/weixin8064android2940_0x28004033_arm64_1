package cz4;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class l1 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f207180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f207181e;

    public l1(p1 p1Var, View view) {
        this.f207180d = p1Var;
        this.f207181e = view;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        p1 p1Var = this.f207180d;
        p1Var.getClass();
        View view2 = this.f207181e;
        contextMenu.add(0, 0, 0, view2.getContext().getString(R.string.i29));
        contextMenu.add(0, p1Var.f207059e, 0, view2.getContext().getString(R.string.b1o));
        contextMenu.add(0, p1Var.f207060f, 0, view2.getContext().getString(R.string.fgq));
        contextMenu.add(0, p1Var.f207061g, 0, view2.getContext().getString(R.string.b3p));
    }
}
