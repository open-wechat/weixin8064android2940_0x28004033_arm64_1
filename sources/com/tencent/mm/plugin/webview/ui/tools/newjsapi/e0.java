package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175945e;

    public e0(gj4.j jVar, gj4.y2 y2Var) {
        this.f175944d = jVar;
        this.f175945e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        String str = (String) obj;
        gj4.y2 y2Var = this.f175945e;
        gj4.j jVar = this.f175944d;
        if (str == null) {
            jVar.f247399d.b(y2Var, "invokeAsync error");
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("err_msg");
        if (strOptString == null) {
            strOptString = "";
        }
        String strOptString2 = jSONObject.optString("type");
        String str2 = strOptString2 != null ? strOptString2 : "";
        Object objOpt = jSONObject.opt("result");
        if (objOpt == null) {
            objOpt = new JSONObject();
        }
        HashMap map = new HashMap();
        map.put("err_msg", strOptString);
        map.put("type", str2);
        map.put("result", objOpt);
        jVar.f247399d.c(y2Var.f247558c, strOptString, map);
    }
}
