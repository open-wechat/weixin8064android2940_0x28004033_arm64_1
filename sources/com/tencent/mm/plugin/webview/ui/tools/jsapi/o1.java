package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.autogen.events.GameCommOperationEvent;
import dl.ke;
import dl.le;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f175190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175192f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f175193g;

    public o1(y0 y0Var, int i16, String str, gj4.y2 y2Var) {
        this.f175193g = y0Var;
        this.f175190d = i16;
        this.f175191e = str;
        this.f175192f = y2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameCommOperationEvent gameCommOperationEvent = new GameCommOperationEvent();
        int i16 = this.f175190d;
        ke keVar = gameCommOperationEvent.f51703g;
        keVar.f213413a = i16;
        keVar.f213414b = this.f175191e;
        y0 y0Var = this.f175193g;
        keVar.f213415c = y0Var.f175432d;
        gameCommOperationEvent.e();
        le leVar = gameCommOperationEvent.f51704h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "gameCommInfo:%s", leVar.f213503a);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(leVar.f213503a);
        gj4.y2 y2Var = this.f175192f;
        if (zK0) {
            y0Var.j5(y2Var, "getGameCommInfo:fail", null);
            return;
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(leVar.f213503a);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            y0Var.j5(y2Var, "getGameCommInfo:ok", map);
        } catch (JSONException unused) {
            y0Var.j5(y2Var, "getGameCommInfo:fail", null);
        }
    }
}
