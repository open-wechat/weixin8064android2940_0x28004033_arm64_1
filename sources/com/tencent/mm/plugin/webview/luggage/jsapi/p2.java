package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class p2 implements pp2.m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q5 f172400a;

    public p2(q5 q5Var) {
        this.f172400a = q5Var;
    }

    @Override // pp2.m4
    public void a(Object obj) throws JSONException {
        Integer num = (Integer) obj;
        JSONObject jSONObject = new JSONObject();
        if (num != null && num.intValue() == 1) {
            jSONObject.put(StateEvent.Name.MESSAGE, "\u521b\u5efa\u6210\u529f");
            jSONObject.put("code", 100);
            jSONObject.put("err_msg", "openFinderCreateAcctView:ok");
        } else if (num != null && num.intValue() == 2) {
            jSONObject.put(StateEvent.Name.MESSAGE, "\u7528\u6237\u53d6\u6d88");
            jSONObject.put("code", 200);
            jSONObject.put("err_msg", "openFinderCreateAcctView:cancel");
        } else if (num != null && num.intValue() == 3) {
            jSONObject.put(StateEvent.Name.MESSAGE, "\u53c2\u6570\u4e3a\u7a7a");
            jSONObject.put("code", 300);
            jSONObject.put("err_msg", "openFinderCreateAcctView:fail");
        } else if (num != null && num.intValue() == 4) {
            jSONObject.put(StateEvent.Name.MESSAGE, "\u8d26\u53f7\u5df2\u5b58\u5728");
            jSONObject.put("code", 301);
            jSONObject.put("err_msg", "openFinderCreateAcctView:fail");
        }
        q5 q5Var = this.f172400a;
        if (q5Var != null) {
            q5Var.a(null, jSONObject);
        }
    }
}
