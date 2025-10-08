package com.tencent.mm.plugin.topstory.ui.webview;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JSONObject f165277d;

    /* renamed from: e */
    public final /* synthetic */ l f165278e;

    public z(l lVar, JSONObject jSONObject) {
        this.f165278e = lVar;
        this.f165277d = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a(this.f165278e, "onVideoPlayInfo", this.f165277d.toString());
    }
}
