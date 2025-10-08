package com.tencent.mm.ui.contact;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class i5 implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ k5 f193878d;

    public i5(k5 k5Var) {
        this.f193878d = k5Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(this.f193878d.f194052d.getResources().getString(R.string.t0));
    }
}
