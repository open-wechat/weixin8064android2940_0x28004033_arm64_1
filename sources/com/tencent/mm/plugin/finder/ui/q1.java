package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.storage.id0;

/* loaded from: classes9.dex */
public final class q1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f121989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderBlockListSearchUI f121990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.c2 f121991f;

    public q1(int i16, FinderBlockListSearchUI finderBlockListSearchUI, androidx.recyclerview.widget.c2 c2Var) {
        this.f121989d = i16;
        this.f121990e = finderBlockListSearchUI;
        this.f121991f = c2Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        id0 id0Var;
        int i17 = this.f121989d;
        if (i17 >= 0) {
            FinderBlockListSearchUI finderBlockListSearchUI = this.f121990e;
            if (i17 >= finderBlockListSearchUI.f120830s.size() || (id0Var = finderBlockListSearchUI.f120832u) == null) {
                return;
            }
            id0Var.d(((sf2.i0) finderBlockListSearchUI.f120830s.get(i17)).f355403d, new p1(finderBlockListSearchUI, i17, this.f121991f));
        }
    }
}
