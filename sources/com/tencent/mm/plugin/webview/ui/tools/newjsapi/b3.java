package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b3 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175887d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175888e;

    public b3(gj4.j jVar, gj4.y2 y2Var) {
        this.f175887d = jVar;
        this.f175888e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCString iPCString = (IPCString) obj;
        gj4.j jVar = this.f175887d;
        gj4.y2 y2Var = this.f175888e;
        try {
            int iOptInt = new JSONObject(iPCString.f64406d).optInt("retCode", -123);
            HashMap map = new HashMap();
            map.put("state", Integer.valueOf(iOptInt));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleLiveCustomBusiness", "IPCInvokeCallback :" + iPCString.f64406d, null);
            if (iOptInt == 0) {
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
            } else {
                gj4.g gVar = jVar.f247399d;
                String str = y2Var.f247558c;
                String str2 = y2Var.f247564i + ":fail open fail";
                map.put("err_msg", "liveCustomBusiness doCallback error");
                gVar.c(str, str2, map);
            }
        } catch (Exception unused) {
            gj4.g gVar2 = jVar.f247399d;
            String str3 = y2Var.f247558c;
            String str4 = y2Var.f247564i + ":fail open fail";
            HashMap map2 = new HashMap();
            map2.put("state", -1);
            map2.put("err_msg", "liveCustomBusiness something crash...");
            gVar2.c(str3, str4, map2);
        }
    }
}
