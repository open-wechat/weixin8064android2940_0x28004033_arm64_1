package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.ui.tools.widget.r6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.as3;
import wq4.bs3;

/* loaded from: classes8.dex */
public class o implements r6 {

    /* renamed from: a */
    public final /* synthetic */ p f172379a;

    public o(p pVar) {
        this.f172379a = pVar;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.r6
    public void a(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "stev onRevMsg resultCode %d", Integer.valueOf(i16));
        p pVar = this.f172379a;
        if (i16 != 1 && i16 != 2) {
            pVar.f172393g.f172406a.c("auth_cancel", null);
            return;
        }
        q qVar = pVar.f172393g;
        s sVar = qVar.f172408c;
        String str = qVar.f172407b;
        zc.b bVar = qVar.f172406a;
        sVar.getClass();
        ArrayList arrayList = (ArrayList) bundle.getSerializable("key_scope");
        LinkedList linkedList = new LinkedList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            linkedList.add((String) it.next());
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        as3 as3Var = new as3();
        lVar.f66574a = as3Var;
        lVar.f66575b = new bs3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/js-authorize-confirm";
        lVar.f66577d = a71.a.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        as3Var.f395078d = str;
        as3Var.f395079e = linkedList;
        as3Var.f395081g = 0;
        as3Var.f395080f = i16;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new r(sVar, bVar, i16));
        if (i16 == 2) {
            pVar.f172393g.f172406a.c("auth_deny", null);
        }
    }
}
