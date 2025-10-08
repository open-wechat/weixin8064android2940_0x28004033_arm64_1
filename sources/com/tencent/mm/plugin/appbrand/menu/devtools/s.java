package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.page.h7;
import tw4.t4;

/* loaded from: classes6.dex */
public final class s implements t4 {

    /* renamed from: d */
    public final /* synthetic */ v f80963d;

    /* renamed from: e */
    public final /* synthetic */ Context f80964e;

    /* renamed from: f */
    public final /* synthetic */ h7 f80965f;

    /* renamed from: g */
    public final /* synthetic */ String f80966g;

    public s(v vVar, Context context, h7 h7Var, String str) {
        this.f80963d = vVar;
        this.f80964e = context;
        this.f80965f = h7Var;
        this.f80966g = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        v.d(this.f80963d, this.f80964e, this.f80965f, itemId != 0 ? itemId != 1 ? itemId != 2 ? 0 : 3 : 2 : 1, this.f80966g);
    }
}
