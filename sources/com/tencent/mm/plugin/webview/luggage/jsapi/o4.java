package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class o4 implements d30.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f172386a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f172387b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q5 f172388c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j4 f172389d;

    public o4(j4 j4Var, CountDownLatch countDownLatch, JSONObject jSONObject, q5 q5Var) {
        this.f172389d = j4Var;
        this.f172386a = countDownLatch;
        this.f172387b = jSONObject;
        this.f172388c = q5Var;
    }

    @Override // d30.y
    public void a(Bitmap bitmap, byte[] bArr) throws JSONException {
        JSONObject jSONObject = this.f172387b;
        q5 q5Var = this.f172388c;
        if (bitmap == null || bitmap.isRecycled()) {
            q5Var.a("download fail", null);
            return;
        }
        this.f172386a.countDown();
        try {
            jSONObject.put("imgPath", this.f172389d.m("", bitmap));
            q5Var.a(null, jSONObject);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiShareCustomContent", e16, "", new Object[0]);
            q5Var.a("JSONException", null);
        }
    }
}
