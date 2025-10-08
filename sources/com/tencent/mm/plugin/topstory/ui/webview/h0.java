package com.tencent.mm.plugin.topstory.ui.webview;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f165221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f165222e;

    public h0(l lVar, JSONObject jSONObject) {
        this.f165222e = lVar;
        this.f165221d = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a(this.f165222e, "notifyNumReddotChange", this.f165221d.toString());
    }
}
