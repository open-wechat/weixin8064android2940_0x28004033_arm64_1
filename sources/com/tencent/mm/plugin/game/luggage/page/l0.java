package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.plugin.webview.luggage.y1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f131504d;

    public l0(x0 x0Var) {
        this.f131504d = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        x0 x0Var = this.f131504d;
        y1 y1Var = x0Var.f172155t;
        if (y1Var != null) {
            String str = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__gameTopBarHeight__= %d; })()", Integer.valueOf(zc1.z.e(y1Var.getTopBarHeight())));
            m2.j("MicroMsg.GameWebPage", "gameTopHeight:%s", str);
            x0Var.o(str, null);
        }
        String strO = x0Var.O();
        boolean z17 = true;
        if (x8.K0(strO)) {
            z16 = false;
        } else {
            try {
                new JSONObject(strO);
                z16 = true;
            } catch (JSONException unused) {
            }
        }
        if (z16) {
            String str2 = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__gamePreInjectData__= %s; })()", strO);
            m2.j("MicroMsg.GameWebPage", "preInjectData, size:%d", Integer.valueOf(strO.getBytes().length));
            x0Var.o(str2, null);
        }
        String string = x0Var.f443453n.getString("game_liteapp_pass_data");
        if (x8.K0(string)) {
            z17 = false;
        } else {
            try {
                new JSONObject(string);
            } catch (JSONException unused2) {
            }
        }
        if (z17) {
            String str3 = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__passbyData__= %s; })()", string);
            m2.j("MicroMsg.GameWebPage", "liteAppPassByData, size:%d", Integer.valueOf(string.getBytes().length));
            x0Var.o(str3, null);
        }
    }
}
