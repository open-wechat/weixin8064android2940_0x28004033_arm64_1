package com.tencent.mm.plugin.game.luggage.jsapi;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f131283d;

    /* renamed from: e */
    public final /* synthetic */ l f131284e;

    public k(l lVar, String str) {
        this.f131284e = lVar;
        this.f131283d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        l lVar = this.f131284e;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = lVar.f131292f.f131301f.f131308e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 1);
            jSONObject.put("localIds", this.f131283d);
            jSONObject.put("appId", lVar.f131291e.getStringExtra("key_game_video_appid"));
            jSONObject.put("appName", lVar.f131291e.getStringExtra("key_game_video_appname"));
        } catch (JSONException unused) {
        }
        lVar.f131292f.f131299d.a(null, jSONObject);
    }
}
