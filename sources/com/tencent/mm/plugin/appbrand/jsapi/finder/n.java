package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import wq4.o61;

/* loaded from: classes6.dex */
public class n implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ JsApiGetFinderAccount$GetFinderAccountTask f76427a;

    public n(JsApiGetFinderAccount$GetFinderAccountTask jsApiGetFinderAccount$GetFinderAccountTask) {
        this.f76427a = jsApiGetFinderAccount$GetFinderAccountTask;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        m2.j("MicroMsg.Finder.JsApiGetFinderAccount", "[JsApiGetFinderAccount] errType=%s errCode=%s errMsg=%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        JSONObject jSONObject = new JSONObject();
        JsApiGetFinderAccount$GetFinderAccountTask jsApiGetFinderAccount$GetFinderAccountTask = this.f76427a;
        if (i16 == 0 && i17 == 0) {
            try {
                o61 o61Var = (o61) fVar.f66523d;
                if (o61Var.getList(1).isEmpty()) {
                    jsApiGetFinderAccount$GetFinderAccountTask.f76371h = a.a("not contact", -1, jSONObject);
                } else {
                    jSONObject = ah0.b0.b((FinderContact) o61Var.getList(1).get(0));
                    jsApiGetFinderAccount$GetFinderAccountTask.f76371h = a.a("", 0, jSONObject);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.Finder.JsApiGetFinderAccount", e16, "GetFinderAccountTask runInMainProcess", new Object[0]);
                jsApiGetFinderAccount$GetFinderAccountTask.f76371h = a.a(e16.getMessage(), -1, jSONObject);
            }
        } else if (i16 == 4) {
            jsApiGetFinderAccount$GetFinderAccountTask.f76371h = a.a(str, i17, jSONObject);
        } else {
            jsApiGetFinderAccount$GetFinderAccountTask.f76371h = a.a(str, -1, jSONObject);
        }
        jsApiGetFinderAccount$GetFinderAccountTask.c();
        return null;
    }
}
