package com.tencent.mm.plugin.fav.ui.gallery;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import tw4.t4;

/* loaded from: classes13.dex */
public class c1 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ View f95339d;

    /* renamed from: e */
    public final /* synthetic */ d1 f95340e;

    public c1(d1 d1Var, View view) {
        this.f95340e = d1Var;
        this.f95339d = view;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Object tag;
        if (menuItem.getItemId() != 1 || (tag = this.f95339d.getTag(R.id.dug)) == null) {
            return;
        }
        ((Integer) tag).intValue();
        ((x) this.f95340e.f95344d.f95354n.f95368s).f95465a.i();
    }
}
