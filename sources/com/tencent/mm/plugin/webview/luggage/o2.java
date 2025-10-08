package com.tencent.mm.plugin.webview.luggage;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes6.dex */
public class o2 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f172555d;

    public o2(v2 v2Var) {
        this.f172555d = v2Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        v2 v2Var = this.f172555d;
        v2Var.a(menuItem);
        v2Var.f172607c.t();
    }
}
