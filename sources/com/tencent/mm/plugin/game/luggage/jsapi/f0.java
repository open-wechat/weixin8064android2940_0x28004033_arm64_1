package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class f0 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "getGameChatRedInfo";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int iSa = ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).sa();
        lf0.g gVar = new lf0.g();
        try {
            gVar.o("conversationTotalUnreadCount", iSa);
        } catch (lf0.f unused) {
        }
        if (iSa <= 0) {
            q5Var.a(null, gVar);
            return;
        }
        iw2.i iVarO0 = ((cw2.m0) bv4.n0.c(cw2.m0.class)).ya().O0();
        if (iVarO0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(iVarO0.field_talker);
            ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).fa(arrayList, new e0(this, iVarO0, q5Var, gVar));
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
