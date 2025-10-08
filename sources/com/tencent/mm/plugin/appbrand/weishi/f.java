package com.tencent.mm.plugin.appbrand.weishi;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.menu.t0;
import com.tencent.mm.plugin.appbrand.menu.y0;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.report.s0;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.t4;

/* loaded from: classes6.dex */
public class f implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f85709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f85710e;

    public f(i iVar, h7 h7Var) {
        this.f85710e = iVar;
        this.f85709d = h7Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            h7 h7Var = this.f85709d;
            t0 t0VarU0 = h7Var.U0(3);
            Context f139119d = h7Var.getF139119d();
            s0.e(h7Var.getAppId(), h7Var.e1(), 39, "", x8.i1(), 1, 0);
            c.a(h7Var.T1());
            y0.b(f139119d, h7Var, t0VarU0, null);
            i.C(this.f85710e);
        }
    }
}
