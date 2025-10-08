package c81;

import android.view.ContextMenu;
import android.view.View;

/* loaded from: classes6.dex */
public class c implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ e f20668d;

    public c(e eVar) {
        this.f20668d = eVar;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        m mVar = this.f20668d.f20681d;
        mVar.c(contextMenu, mVar.f20730m);
    }
}
