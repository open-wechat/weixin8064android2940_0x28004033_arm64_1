package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class f2 implements com.tencent.mm.plugin.webview.ui.tools.widget.r6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g2 f174985a;

    public f2(g2 g2Var) {
        this.f174985a = g2Var;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.r6
    public void a(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "stev onRevMsg resultCode %d", Integer.valueOf(i16));
        g2 g2Var = this.f174985a;
        if (i16 != 1 && i16 != 2) {
            h2 h2Var = g2Var.f175015e;
            h2Var.f175045d.j5(h2Var.f175042a, "authorize:fail auth cancel", null);
            ((y1) g2Var.f175015e.f175043b).a();
            return;
        }
        h2 h2Var2 = g2Var.f175015e;
        y0 y0Var = h2Var2.f175045d;
        String str = h2Var2.f175044c;
        gj4.y2 y2Var = h2Var2.f175042a;
        b8 b8Var = h2Var2.f175043b;
        y0Var.getClass();
        ArrayList arrayList = (ArrayList) bundle.getSerializable("key_scope");
        LinkedList linkedList = new LinkedList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            linkedList.add((String) it.next());
        }
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        c40.e eVar = (c40.e) bv4.n0.c(c40.e.class);
        e2 e2Var = new e2(y0Var, y2Var, b8Var, i16);
        ((b40.e) eVar).getClass();
        s1VarD.g(new kf0.b(str, linkedList, 0, i16, -1, e2Var));
        if (i16 == 2) {
            h2 h2Var3 = g2Var.f175015e;
            h2Var3.f175045d.j5(h2Var3.f175042a, "authorize:fail auth deny", null);
            ((y1) g2Var.f175015e.f175043b).a();
        }
    }
}
