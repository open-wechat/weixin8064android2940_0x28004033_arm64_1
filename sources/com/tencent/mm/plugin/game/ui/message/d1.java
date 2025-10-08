package com.tencent.mm.plugin.game.ui.message;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class d1 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f133096d;

    public d1(j1 j1Var, h1 h1Var) {
        this.f133096d = h1Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        h1 h1Var = this.f133096d;
        if (!x8.K0(h1Var.f133114a.D2.f132125s)) {
            if (aw2.f.n(h1Var.f133114a.D2.f132125s)) {
                contextMenu.add(0, 13, 0, R.string.fom);
            } else {
                contextMenu.add(0, 12, 0, R.string.foo);
            }
        }
        contextMenu.add(0, 11, 0, R.string.fln);
    }
}
