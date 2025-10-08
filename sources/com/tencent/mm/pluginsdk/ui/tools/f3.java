package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.plugin.ball.ui.FloatBallProxyUI;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class f3 extends com.tencent.mm.plugin.ball.service.d {

    /* renamed from: r, reason: collision with root package name */
    public static final f3 f181166r = new f3();

    /* renamed from: n, reason: collision with root package name */
    public String f181167n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f181168o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f181169p = "";

    /* renamed from: q, reason: collision with root package name */
    public int f181170q = 0;

    @Override // com.tencent.mm.plugin.ball.service.d
    public void H1(boolean z16, int i16) throws Resources.NotFoundException {
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilesFloatBall.FilesFloatBallHelper", "onMenuFloatBallSelected, exit float ball", null);
            a0();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilesFloatBall.FilesFloatBallHelper", "onMenuFloatBallSelected, enter float ball", null);
        c2(false);
        if (!q1()) {
            FloatBallProxyUI.L6(com.tencent.mm.sdk.platformtools.a3.f181960a, 1, this.f87720d, r1(), this.f87725i);
            return;
        }
        c1();
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            xVar.V();
        }
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Intent intent = new Intent("com.tencent.QQBrowser.action.sdk.document.receiver");
        intent.setPackage("com.tencent.mtt");
        intent.putExtra("key_reader_sdk_window_close", true);
        try {
            context.sendBroadcast(intent);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FilesFloatBall.FilesFloatBallHelper", "closeQb() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void O1() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilesFloatBall.FilesFloatBallHelper", "onReceivedBallInfoRemovedEvent, filePath:%s", this.f181167n);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Intent intent = new Intent("com.tencent.QQBrowser.action.sdk.document.receiver");
        intent.setPackage("com.tencent.mtt");
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(gl.d4.COL_ID, 1);
            jSONObject.put("isShow", true);
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(gl.d4.COL_ID, 2);
            jSONObject2.put("isShow", false);
            jSONArray.put(jSONObject2);
            intent.putExtra("menuItems", jSONArray.toString());
            context.sendBroadcast(intent);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FilesFloatBall.FilesFloatBallHelper", "updateQbFloatBallMenu() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void P1() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilesFloatBall.FilesFloatBallHelper", "onReceivedFinishWhenSwitchBallEvent, filePath:%s", this.f181167n);
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean t1() {
        return true;
    }
}
