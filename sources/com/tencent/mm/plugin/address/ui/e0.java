package com.tencent.mm.plugin.address.ui;

import android.view.ContextMenu;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class e0 implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f70165d;

    public e0(h0 h0Var, TextView textView) {
        this.f70165d = textView;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(this.f70165d.getContext().getString(R.string.sr));
    }
}
