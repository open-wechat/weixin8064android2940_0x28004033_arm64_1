package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class sj implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fl f127771a;

    public sj(fl flVar) {
        this.f127771a = flVar;
    }

    @Override // tw4.n4
    public final void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        fl flVar = this.f127771a;
        if (com.tencent.mm.ui.ui.b(flVar.getActivity()) || com.tencent.mm.ui.oj.z(flVar.getActivity().getTaskId())) {
            g4Var.g(1, flVar.getString(R.string.k26), R.raw.icons_outlined_merge);
        } else {
            g4Var.g(1, flVar.getString(R.string.k2b), R.raw.icons_outlined_sperated);
        }
        g4Var.g(2, flVar.getString(R.string.k27), R.raw.finder_icon_outlined_mini_window_2);
    }
}
