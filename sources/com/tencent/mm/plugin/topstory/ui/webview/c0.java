package com.tencent.mm.plugin.topstory.ui.webview;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f165204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f165205e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f165206f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f165207g;

    public c0(l lVar, boolean z16, boolean z17, String str) {
        this.f165207g = lVar;
        this.f165204d = z16;
        this.f165205e = z17;
        this.f165206f = str;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("granted", this.f165204d);
            jSONObject.put("retCode", 0);
            jSONObject.put("dialogShowed", this.f165205e);
        } catch (JSONException unused) {
        }
        b.a(this.f165207g, this.f165206f, jSONObject.toString());
    }
}
