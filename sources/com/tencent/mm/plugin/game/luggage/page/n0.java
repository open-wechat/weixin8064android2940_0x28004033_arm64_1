package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class n0 implements w0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f131507a;

    public n0(x0 x0Var) {
        this.f131507a = x0Var;
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.w0
    public void a() throws JSONException {
        String str = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__report_session_id__=\"%s\"; })()", com.tencent.mm.plugin.game.commlib.util.i.b().getString("session_id"));
        m2.j("MicroMsg.GameWebPage", "getSessionId, jsStr_6:%s", str);
        x0 x0Var = this.f131507a;
        x0Var.o(str, null);
        String str2 = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__gameNavigationBarHeight__= %d; })()", Integer.valueOf(nk.c(x0Var.f443406d)));
        m2.j("MicroMsg.GameWebPage", "gameNavigationBarHeight, jsStr_6:%s", str2);
        x0Var.o(str2, null);
        String strQ = x0Var.Q();
        if (x8.K0(strQ)) {
            return;
        }
        String str3 = String.format("javascript:(function(){ window.__wxWebEnv= { getEnv: function(){ return %s; } }; })()", JSONObject.quote(strQ));
        m2.j("MicroMsg.GameWebPage", "_wxWebEnv, :%s", JSONObject.quote(strQ));
        x0Var.o(str3, null);
    }
}
