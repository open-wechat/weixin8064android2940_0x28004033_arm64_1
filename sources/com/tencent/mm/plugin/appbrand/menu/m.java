package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.n1;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import tw4.g4;
import wq4.oa0;

/* loaded from: classes6.dex */
public class m extends ba1.a {

    /* renamed from: b */
    public static final d f81021b = new d();

    public m() {
        super(40);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        g4Var.l(this.f13712a, context.getString(R.string.mjs), R.raw.app_brand_mennu_develoer_service, false);
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        oa0 oa0Var;
        h7 h7Var = (h7) p5Var;
        d(h7Var, "-1", 1);
        String appId = h7Var.getAppId();
        HashMap map = n1.f81799g;
        synchronized (map) {
            if (map.containsKey(appId)) {
                oa0Var = (oa0) map.get(appId);
            } else {
                n1.a(appId);
                oa0Var = null;
            }
        }
        if (oa0Var == null || !oa0Var.f406391d) {
            return;
        }
        m2.j("MicroMsg.MenuDelegate_DeveloperService", "has entrance", null);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        i1Var.f198461i = new j(this, oa0Var, context);
        i1Var.f198469q = new k(this, oa0Var, context, h7Var, str, i1Var);
        i1Var.A = new l(this, h7Var);
        i1Var.q(context.getString(R.string.mjs), 17, 0);
        i1Var.u();
    }

    public final void d(h7 h7Var, String str, int i16) {
        com.tencent.mm.plugin.appbrand.report.s0.e(h7Var.getAppId(), h7Var.e1(), 58, str, x8.i1(), i16, 0);
    }
}
