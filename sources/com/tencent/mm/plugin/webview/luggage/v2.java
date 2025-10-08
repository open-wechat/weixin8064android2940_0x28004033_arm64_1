package com.tencent.mm.plugin.webview.luggage;

import android.content.Context;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class v2 {

    /* renamed from: a */
    public final e0 f172605a;

    /* renamed from: b */
    public final com.tencent.mm.plugin.webview.luggage.menu.y f172606b;

    /* renamed from: c */
    public com.tencent.mm.ui.widget.dialog.i1 f172607c;

    public v2(e0 e0Var, int i16, com.tencent.mm.plugin.webview.luggage.menu.y yVar) {
        this.f172605a = e0Var;
        this.f172606b = yVar;
        boolean z16 = false;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(e0Var.f443406d, i16, false);
        this.f172607c = i1Var;
        i1Var.f198461i = new l2(this);
        i1Var.f198463m = new m2(this);
        i1Var.f198469q = new n2(this);
        i1Var.f198475t = new o2(this);
        i1Var.B = new q2(this);
        Iterator it = yVar.f172537a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.tencent.mm.plugin.webview.luggage.menu.z zVar = (com.tencent.mm.plugin.webview.luggage.menu.z) it.next();
            if (zVar.f172540b.equals("menuItem:share:appMessage") && !zVar.f172541c) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            nj4.u.a(e0Var.f443406d, this.f172607c, new s2(this));
        }
        this.f172607c.u();
    }

    public void a(MenuItem menuItem) {
        com.tencent.mm.plugin.webview.luggage.menu.z zVar;
        e0 e0Var = this.f172605a;
        Context context = e0Var.f443406d;
        com.tencent.mm.plugin.webview.luggage.menu.y yVar = this.f172606b;
        yVar.getClass();
        if (menuItem == null) {
            return;
        }
        int itemId = menuItem.getItemId();
        Iterator it = yVar.f172537a.iterator();
        while (true) {
            if (!it.hasNext()) {
                zVar = null;
                break;
            }
            zVar = (com.tencent.mm.plugin.webview.luggage.menu.z) it.next();
            if (zVar != null && zVar.f172539a == itemId) {
                break;
            }
        }
        com.tencent.mm.plugin.webview.luggage.menu.a aVar = (com.tencent.mm.plugin.webview.luggage.menu.a) ((HashMap) yVar.f172538b).get(Integer.valueOf(zVar.f172539a));
        if (aVar == null) {
            return;
        }
        aVar.b(context, e0Var, zVar);
    }
}
