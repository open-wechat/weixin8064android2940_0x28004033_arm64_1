package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176419d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176420e;

    public u1(gj4.j jVar, gj4.y2 y2Var) {
        this.f176419d = jVar;
        this.f176420e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCString iPCString = (IPCString) obj;
        gj4.j jVar = this.f176419d;
        gj4.y2 y2Var = this.f176420e;
        try {
            JSONObject jSONObject = new JSONObject(iPCString.f64406d);
            int iOptInt = jSONObject.optInt("retCode");
            String strOptString = jSONObject.optString(gl.d4.COL_USERNAME);
            HashMap map = new HashMap();
            map.put("retCode", Integer.valueOf(iOptInt));
            map.put(gl.d4.COL_USERNAME, strOptString);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetNewLifeContact", "IPCInvokeCallback :" + iPCString.f64406d, null);
            if (iOptInt == 0) {
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
            } else {
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail open fail", null);
            }
        } catch (Exception unused) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail open fail", null);
        }
    }
}
