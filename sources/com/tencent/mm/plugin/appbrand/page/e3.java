package com.tencent.mm.plugin.appbrand.page;

import android.view.MenuItem;
import android.view.View;

/* loaded from: classes6.dex */
public class e3 implements tw4.r4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h7 f81503a;

    public e3(f3 f3Var, h7 h7Var) {
        this.f81503a = h7Var;
    }

    @Override // tw4.r4
    public void a(View view, int i16, MenuItem menuItem) {
        if (menuItem.getItemId() == 2) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(view, "split_view_sheet_icon");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(view, 40, 26430);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(view, "split_view_scene_info", this.f81503a.getAppId());
        }
    }
}
