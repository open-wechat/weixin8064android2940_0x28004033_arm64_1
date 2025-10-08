package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class x4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176510d;

    public x4(gj4.y2 y2Var) {
        this.f176510d = y2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLog", "jslog : %s", this.f176510d.f247333a.get("msg"));
    }
}
