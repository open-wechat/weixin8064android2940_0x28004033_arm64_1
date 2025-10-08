package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.ui.tools.widget.r6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.es3;
import wq4.fs3;

/* loaded from: classes8.dex */
public class h2 implements r6 {

    /* renamed from: a */
    public final /* synthetic */ i2 f172294a;

    public h2(i2 i2Var) {
        this.f172294a = i2Var;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.r6
    public void a(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "onRevMsg resultCode %d", Integer.valueOf(i16));
        i2 i2Var = this.f172294a;
        if (i16 != 1 && i16 != 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "press back button!", null);
            i2Var.f172311h.f172322a.c("auth_cancel", null);
            return;
        }
        j2 j2Var = i2Var.f172311h;
        l2 l2Var = j2Var.f172324c;
        String str = j2Var.f172323b;
        String str2 = i2Var.f172307d;
        zc.b bVar = j2Var.f172322a;
        l2Var.getClass();
        ArrayList arrayList = (ArrayList) bundle.getSerializable("key_scope");
        LinkedList linkedList = new LinkedList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            linkedList.add((String) it.next());
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        es3 es3Var = new es3();
        lVar.f66574a = es3Var;
        lVar.f66575b = new fs3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/js-login-confirm";
        lVar.f66577d = 1117;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        es3Var.f398468d = str;
        es3Var.f398469e = linkedList;
        es3Var.f398470f = 0;
        es3Var.f398471g = str2;
        es3Var.f398473i = 0;
        es3Var.f398472h = i16;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new k2(l2Var, bVar, i16));
        if (i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLogin", "fail auth deny!", null);
            i2Var.f172311h.f172322a.c("auth_deny", null);
        }
    }
}
