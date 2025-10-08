package com.tencent.mm.plugin.appbrand.ad.ui;

import android.content.Context;
import android.graphics.Color;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.appbrand.menu.t0;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.Iterator;
import java.util.List;
import rd1.j0;
import tw4.g4;

/* loaded from: classes6.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final Context f70623a;

    /* renamed from: b, reason: collision with root package name */
    public final i1 f70624b;

    /* renamed from: c, reason: collision with root package name */
    public final p5 f70625c;

    /* renamed from: d, reason: collision with root package name */
    public final List f70626d;

    public e(Context context, p5 p5Var, List list) {
        this.f70623a = context;
        this.f70625c = p5Var;
        this.f70626d = list;
        i1 i1Var = new i1(context, false, 0);
        this.f70624b = i1Var;
        View viewR1 = p5Var.r1(context);
        if (viewR1 != null) {
            i1Var.r(viewR1, true);
        }
        i1Var.f198461i = new a(this);
        i1Var.f198469q = new b(this);
        i1Var.f198463m = new c(this);
        i1Var.f198475t = new d(this);
        if (j0.BLACK == p5Var.S) {
            i1Var.l(Color.parseColor("#000000"));
        }
    }

    public static void a(e eVar, g4 g4Var, boolean z16) {
        for (t0 t0Var : eVar.f70626d) {
            if (t0Var != null && t0Var.f81030b == z16) {
                p5 p5Var = eVar.f70625c;
                t0Var.f81033e.a(eVar.f70623a, p5Var, g4Var, p5Var.getAppId());
            }
        }
    }

    public static void b(e eVar, MenuItem menuItem) {
        t0 t0Var;
        boolean z16;
        eVar.getClass();
        int itemId = menuItem.getItemId();
        Iterator it = eVar.f70626d.iterator();
        while (true) {
            if (!it.hasNext()) {
                t0Var = null;
                break;
            } else {
                t0Var = (t0) it.next();
                if (t0Var.f81029a == itemId) {
                    break;
                }
            }
        }
        p5 p5Var = eVar.f70625c;
        String appId = p5Var.getAppId();
        if (t0Var == null) {
            z16 = false;
        } else {
            t0Var.f81033e.c(eVar.f70623a, p5Var, appId, t0Var);
            z16 = true;
        }
        if (z16) {
            eVar.f70624b.t();
        }
    }
}
