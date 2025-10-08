package com.tencent.mm.plugin.topstory.ui.webview;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f165274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f165275e;

    public x(l lVar, JSONObject jSONObject) {
        this.f165275e = lVar;
        this.f165274d = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f165275e.f165243f.evaluateJavascript(String.format("javascript:window.activity_state_change && activity_state_change(%s)", this.f165274d.toString()), null);
    }
}
