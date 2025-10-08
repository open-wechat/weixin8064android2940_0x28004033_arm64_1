package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class m5 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176230e;

    public m5(gj4.j jVar, gj4.y2 y2Var) {
        this.f176229d = jVar;
        this.f176230e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        Map linkedHashMap;
        JsApiOpenBizPublishImage$IPCBizPublishImageRet jsApiOpenBizPublishImage$IPCBizPublishImageRet = (JsApiOpenBizPublishImage$IPCBizPublishImageRet) obj;
        try {
            JSONObject jSONObject = new JSONObject(jsApiOpenBizPublishImage$IPCBizPublishImageRet.f175827f.f64406d);
            linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj2 = jSONObject.get(next);
                kotlin.jvm.internal.o.d(next);
                kotlin.jvm.internal.o.d(obj2);
                linkedHashMap.put(next, obj2);
            }
        } catch (Exception unused) {
            linkedHashMap = ph5.q0.f327432d;
        }
        boolean z16 = jsApiOpenBizPublishImage$IPCBizPublishImageRet.f175825d;
        gj4.j jVar = this.f176229d;
        gj4.y2 y2Var = this.f176230e;
        if (z16) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", linkedHashMap);
            return;
        }
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail " + jsApiOpenBizPublishImage$IPCBizPublishImageRet.f175826e, linkedHashMap);
    }
}
