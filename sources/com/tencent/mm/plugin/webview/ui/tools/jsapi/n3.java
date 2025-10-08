package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes.dex */
public class n3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o3 f175174d;

    public n3(o3 o3Var) {
        this.f175174d = o3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        o3 o3Var = this.f175174d;
        String strA = com.tencent.mm.plugin.webview.model.j5.a(o3Var.f175197f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "after parse to json data : %s", strA);
        ProgressDialog progressDialog = o3Var.f175199h.f175435g;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "after parse to json data : %s", strA);
        HashMap map = new HashMap();
        map.put("type", 1);
        map.put("localIds", strA);
        map.put("appId", o3Var.f175198g.getStringExtra("key_game_video_appid"));
        map.put("appName", o3Var.f175198g.getStringExtra("key_game_video_appname"));
        y0 y0Var = o3Var.f175199h;
        y0Var.j5(y0Var.f175433e, "chooseHaowanMedia:ok", map);
    }
}
