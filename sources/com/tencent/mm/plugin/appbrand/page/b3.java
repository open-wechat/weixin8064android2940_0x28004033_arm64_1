package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.graphics.Color;
import android.view.MenuItem;
import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public abstract class b3 implements com.tencent.mm.plugin.appbrand.jsapi.v, com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d */
    public final com.tencent.mm.ui.widget.dialog.i1 f81374d;

    /* renamed from: e */
    public final String f81375e;

    /* renamed from: f */
    public final p5 f81376f;

    /* renamed from: h */
    public final List f81378h;

    /* renamed from: n */
    public a3 f81381n;

    /* renamed from: g */
    public View f81377g = null;

    /* renamed from: i */
    public final Set f81379i = new HashSet();

    /* renamed from: m */
    public final Set f81380m = new HashSet();

    public b3(p5 p5Var, List list, boolean z16) {
        this.f81375e = p5Var.getAppId();
        this.f81376f = p5Var;
        this.f81378h = list;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(p5Var.getF139119d(), false, !z16 ? 1 : 0);
        this.f81374d = i1Var;
        nb1.g gVarK0 = p5Var.getRuntime().k0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageActionSheet", "AppBrandPageActionSheet: width [%d]", Integer.valueOf(gVarK0.getVDisplayMetrics().widthPixels));
        if (gVarK0.shouldInLargeScreenCompatMode()) {
            i1Var.T1 = (int) (gVarK0.getVDisplayMetrics().widthPixels * gVarK0.getScale());
        }
        e(i1Var);
    }

    public static void a(b3 b3Var, tw4.g4 g4Var, boolean z16) {
        for (com.tencent.mm.plugin.appbrand.menu.t0 t0Var : b3Var.f81378h) {
            if (t0Var != null && t0Var.f81030b == z16) {
                Context f139119d = b3Var.f81376f.getF139119d();
                p5 p5Var = b3Var.f81376f;
                String str = b3Var.f81375e;
                ba1.a aVar = t0Var.f81033e;
                if (!aVar.b(f139119d, p5Var, g4Var, str, t0Var)) {
                    aVar.a(f139119d, p5Var, g4Var, str);
                }
            }
        }
    }

    public static void b(b3 b3Var, MenuItem menuItem) {
        com.tencent.mm.plugin.appbrand.menu.t0 menuInfo;
        boolean z16;
        b3Var.getClass();
        int itemId = menuItem.getItemId();
        Iterator it = b3Var.f81378h.iterator();
        while (true) {
            if (!it.hasNext()) {
                menuInfo = null;
                break;
            } else {
                menuInfo = (com.tencent.mm.plugin.appbrand.menu.t0) it.next();
                if (menuInfo.f81029a == itemId) {
                    break;
                }
            }
        }
        p5 p5Var = b3Var.f81376f;
        Context f139119d = p5Var.getF139119d();
        if (menuInfo == null) {
            z16 = false;
        } else {
            menuInfo.f81033e.c(f139119d, p5Var, b3Var.f81375e, menuInfo);
            z16 = true;
        }
        if (z16) {
            a3 a3Var = b3Var.f81381n;
            if (a3Var != null) {
                kotlin.jvm.internal.o.g(menuInfo, "menuInfo");
                ke keVar = ((ie) a3Var).f81667a;
                com.tencent.mm.sdk.platformtools.m2.j(keVar.f81720a, "beforeMenuClick#reportOnActionSheetHideIfNeed", null);
                keVar.a(3 == menuInfo.f81029a);
            }
            b3Var.f81374d.t();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public void c() {
        d();
    }

    public final boolean d() {
        p5 p5Var = this.f81376f;
        try {
            this.f81374d.t();
            p5Var.r(this);
            p5Var.n(this);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPageActionSheet", "hide exception = %s", e16);
            return false;
        }
    }

    public void e(com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        p5 p5Var = this.f81376f;
        View viewQ1 = p5Var.q1();
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = this.f81374d;
        if (viewQ1 != null) {
            i1Var2.r(viewQ1, true);
            this.f81377g = viewQ1;
        }
        p5Var.getClass();
        i1Var2.f198461i = new w2(this);
        i1Var2.f198469q = new x2(this);
        i1Var2.f198463m = new y2(this);
        i1Var2.f198475t = new z2(this);
        if (rd1.j0.BLACK == p5Var.S) {
            i1Var2.l(Color.parseColor("#000000"));
        }
    }

    public void f(com.tencent.mm.ui.widget.dialog.i1 i1Var) {
    }

    public final boolean g() {
        p5 p5Var = this.f81376f;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f81374d;
        try {
            i1Var.K1 = p5Var.y() || p5Var.k1();
            i1Var.O1 = p5Var.y() || p5Var.k1();
            f(i1Var);
            i1Var.u();
            p5Var.x(this);
            p5Var.f(this);
            i1Var.d().getDecorView().addOnAttachStateChangeListener(new v2(this));
            i1Var.d().setFlags(131072, 131072);
            i1Var.d().setSoftInputMode(48);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandPageActionSheet", e16, "showActionSheet", new Object[0]);
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        d();
    }
}
