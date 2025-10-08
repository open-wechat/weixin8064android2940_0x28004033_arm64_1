package vk2;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class e1 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383747d;

    public e1(l1 l1Var) {
        this.f383747d = l1Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        l1 l1Var = this.f383747d;
        contextMenu.add(0, 100, 0, l1Var.f383824h.getResources().getString(R.string.ees));
        contextMenu.add(0, 101, 1, l1Var.f383824h.getResources().getString(R.string.edq));
    }
}
