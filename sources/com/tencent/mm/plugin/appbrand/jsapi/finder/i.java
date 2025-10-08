package com.tencent.mm.plugin.appbrand.jsapi.finder;

import dz0.w6;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask f76423d;

    public i(JsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask jsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask) {
        this.f76423d = jsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        List listO0 = ((w6) ((f5) bv4.n0.c(f5.class))).jd().O0();
        JSONArray jSONArray = new JSONArray();
        Iterator it = ((ArrayList) listO0).iterator();
        while (it.hasNext()) {
            d4 d4Var = (d4) it.next();
            try {
                JSONObject jSONObjectB = ah0.b0.b(d4Var.field_finderObject);
                jSONObjectB.put("status", d4Var.field_localFlag);
                jSONObjectB.put("feedLocalId", String.valueOf(d4Var.systemRowid));
                jSONArray.put(jSONObjectB);
            } catch (Exception unused) {
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errMsg", "");
            jSONObject.put("errCode", 0);
            jSONObject.put("data", jSONArray);
        } catch (Exception unused2) {
        }
        String string = jSONObject.toString();
        JsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask jsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask = this.f76423d;
        jsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask.f76367h = string;
        jsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask.c();
    }
}
