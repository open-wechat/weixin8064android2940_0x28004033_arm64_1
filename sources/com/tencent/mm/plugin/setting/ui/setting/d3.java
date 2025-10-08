package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes3.dex */
public class d3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PreviewLastHdHeadImg f151476d;

    public d3(PreviewLastHdHeadImg previewLastHdHeadImg) {
        this.f151476d = previewLastHdHeadImg;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f151476d, 1, false);
        i1Var.f198461i = new b3(this);
        i1Var.f198469q = new c3(this);
        i1Var.u();
        return true;
    }
}
