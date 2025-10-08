package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class w4 extends q5 {

    /* renamed from: a */
    public final /* synthetic */ String f172467a;

    /* renamed from: b */
    public final /* synthetic */ y4 f172468b;

    public w4(y4 y4Var, String str) {
        this.f172468b = y4Var;
        this.f172467a = str;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void a(String str, JSONObject jSONObject) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!x8.K0(str) || jSONObject == null) {
            this.f172468b.f172494c.f172507e.a(str, null);
            return;
        }
        this.f172468b.f172494c.f172509g.f172329f = jSONObject.optString("imgPath");
        if (x8.K0(this.f172468b.f172494c.f172509g.f172329f)) {
            this.f172468b.f172494c.f172507e.a("imgPath is null", null);
            return;
        }
        Bitmap bitmapE0 = com.tencent.mm.sdk.platformtools.x.e0(this.f172468b.f172494c.f172509g.f172329f, 140, 140, is4.a.g(com.tencent.mm.sdk.platformtools.a3.f181960a));
        ((rd5.t0) rd5.t0.f344539d).B(new v4(this, bitmapE0));
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void b(String str, JSONObject jSONObject) {
    }
}
