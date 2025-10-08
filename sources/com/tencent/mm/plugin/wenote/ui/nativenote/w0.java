package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ui;
import tw4.g4;
import tw4.n4;

/* loaded from: classes10.dex */
public class w0 implements n4 {

    /* renamed from: a */
    public final /* synthetic */ j1 f178090a;

    public w0(j1 j1Var) {
        this.f178090a = j1Var;
    }

    @Override // tw4.n4
    public void a(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        j1 j1Var = this.f178090a;
        if (ui.b(j1Var.f178018d) || oj.z(j1Var.f178018d.getTaskId())) {
            g4Var.g(1, j1Var.f178018d.getString(R.string.k26), R.raw.icons_outlined_merge);
        } else {
            g4Var.g(1, j1Var.f178018d.getString(R.string.k2b), R.raw.icons_outlined_sperated);
        }
    }
}
