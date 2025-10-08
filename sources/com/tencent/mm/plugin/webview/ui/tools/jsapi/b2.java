package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class b2 implements com.tencent.mm.plugin.webview.ui.tools.widget.r6 {

    /* renamed from: a */
    public final /* synthetic */ c2 f174878a;

    public b2(c2 c2Var) {
        this.f174878a = c2Var;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.r6
    public void a(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "onRevMsg resultCode %d", Integer.valueOf(i16));
        c2 c2Var = this.f174878a;
        if (i16 != 1 && i16 != 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "press back button!", null);
            d2 d2Var = c2Var.f174905f;
            d2Var.f174936d.j5(d2Var.f174933a, "login:fail auth cancel", null);
            ((y1) c2Var.f174905f.f174934b).a();
            return;
        }
        d2 d2Var2 = c2Var.f174905f;
        y0 y0Var = d2Var2.f174936d;
        String str = d2Var2.f174935c;
        String str2 = c2Var.f174904e;
        gj4.y2 y2Var = d2Var2.f174933a;
        b8 b8Var = d2Var2.f174934b;
        y0Var.getClass();
        ArrayList arrayList = (ArrayList) bundle.getSerializable("key_scope");
        LinkedList linkedList = new LinkedList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            linkedList.add((String) it.next());
        }
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        c40.e eVar = (c40.e) bv4.n0.c(c40.e.class);
        a2 a2Var = new a2(y0Var, y2Var, b8Var, i16);
        ((b40.e) eVar).getClass();
        s1VarD.g(new kf0.d(str, linkedList, 0, str2, 0, i16, -1, a2Var));
        if (i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "fail auth deny!", null);
            d2 d2Var3 = c2Var.f174905f;
            d2Var3.f174936d.j5(d2Var3.f174933a, "login:fail auth deny", null);
            ((y1) c2Var.f174905f.f174934b).a();
        }
    }
}
