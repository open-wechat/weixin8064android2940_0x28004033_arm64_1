package com.tencent.mm.plugin.webview.ui.tools;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ui;

/* loaded from: classes6.dex */
public class db implements tw4.n4 {

    /* renamed from: a */
    public final /* synthetic */ fb f174042a;

    public db(fb fbVar) {
        this.f174042a = fbVar;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        fb fbVar = this.f174042a;
        if (ui.b(fbVar.f174127d) || oj.z(fbVar.f174127d.getTaskId())) {
            g4Var.g(1, fbVar.f174127d.getString(R.string.k26), R.raw.icons_outlined_merge);
        } else {
            g4Var.g(1, fbVar.f174127d.getString(R.string.k2b), R.raw.icons_outlined_sperated);
        }
    }
}
