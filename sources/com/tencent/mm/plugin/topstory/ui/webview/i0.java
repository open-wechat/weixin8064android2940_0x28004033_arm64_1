package com.tencent.mm.plugin.topstory.ui.webview;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f165226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f165227e;

    public i0(l lVar, JSONObject jSONObject) {
        this.f165227e = lVar;
        this.f165226d = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a(this.f165227e, "notifyReddot", this.f165226d.toString());
    }
}
