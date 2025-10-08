package com.tencent.mm.plugin.card.ui.v3;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class e implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89928d;

    public e(CardHomePageV3UI cardHomePageV3UI) {
        this.f89928d = cardHomePageV3UI;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 1, 0, this.f89928d.getString(R.string.f46777at4));
    }
}
