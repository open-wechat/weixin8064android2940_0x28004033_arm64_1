package com.tencent.mm.plugin.card.ui;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class t1 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardGiftVideoUI f89784d;

    public t1(CardGiftVideoUI cardGiftVideoUI) {
        this.f89784d = cardGiftVideoUI;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 0, 0, this.f89784d.getString(R.string.atx));
    }
}
