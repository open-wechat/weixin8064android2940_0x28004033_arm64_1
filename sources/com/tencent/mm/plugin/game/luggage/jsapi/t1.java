package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class t1 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "notifyAccountState";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (q5Var == null || context == null) {
            return;
        }
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_params", null);
            return;
        }
        int iOptInt = jSONObjectE.optInt("state", -1);
        if (!(1 <= iOptInt && iOptInt < 4)) {
            q5Var.a("state is invalid", null);
            return;
        }
        ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("GameAccountManager", "gamelog.account, manage ,jsapi handleAccountStateChanged state = " + iOptInt, null);
        if (iOptInt == 1) {
            ut2.c.a();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.GAME_ACCOUNT_APPLY_DEL_TIME_LONG_SYNC, Long.valueOf(System.currentTimeMillis() / 1000));
            ut2.c.f375634a = 1;
        } else if (iOptInt == 2) {
            com.tencent.mm.plugin.game.model.o1 o1VarGa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga();
            o1VarGa.getClass();
            o1VarGa.execSQL("GameRawMessage", "update GameRawMessage set isHidden = 0 where isHidden = 2 and showType = 1");
            ut2.c.f375634a = 0;
        } else if (iOptInt != 3) {
            com.tencent.mm.sdk.platformtools.m2.e("GameAccountManager", "gamelog.account, manage , notify AccountStateChanged state = " + iOptInt, null);
        } else {
            ut2.c.b();
            ut2.c.f375634a = 0;
        }
        q5Var.a(null, null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
