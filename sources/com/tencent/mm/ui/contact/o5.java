package com.tencent.mm.ui.contact;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class o5 implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ q5 f194117d;

    public o5(q5 q5Var) {
        this.f194117d = q5Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(this.f194117d.f194191d.getResources().getString(R.string.t0));
    }
}
