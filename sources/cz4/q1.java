package cz4;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class q1 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f207218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f207219e;

    public q1(u1 u1Var, View view) {
        this.f207218d = u1Var;
        this.f207219e = view;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        u1 u1Var = this.f207218d;
        u1Var.getClass();
        View view2 = this.f207219e;
        contextMenu.add(0, 0, 0, view2.getContext().getString(R.string.i29));
        contextMenu.add(0, u1Var.f207059e, 0, view2.getContext().getString(R.string.b1o));
        contextMenu.add(0, u1Var.f207060f, 0, view2.getContext().getString(R.string.fgq));
        contextMenu.add(0, u1Var.f207061g, 0, view2.getContext().getString(R.string.b3p));
    }
}
