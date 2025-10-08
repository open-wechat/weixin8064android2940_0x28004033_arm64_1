package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i7 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176115e;

    public i7(gj4.j jVar, gj4.y2 y2Var) {
        this.f176114d = jVar;
        this.f176115e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCString iPCString = (IPCString) obj;
        gj4.j jVar = this.f176114d;
        gj4.y2 y2Var = this.f176115e;
        try {
            JSONObject jSONObject = new JSONObject(iPCString.f64406d);
            int iOptInt = jSONObject.optInt("retCode");
            HashMap map = new HashMap();
            map.put("retCode", Integer.valueOf(iOptInt));
            String strOptString = jSONObject.optString("feed_read_info", "");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
                map.put("feed_read_info", strOptString);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderView", "IPCInvokeCallback :" + iPCString.f64406d, null);
            if (iOptInt == 0) {
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
                return;
            }
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail open fail", null);
        } catch (Exception unused) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail open fail", null);
        }
    }
}
