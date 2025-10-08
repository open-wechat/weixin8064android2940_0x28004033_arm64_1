package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f174902d;

    public c1(y0 y0Var) {
        this.f174902d = y0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            y0.o0(this.f174902d, new gj4.y2(), null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "openCunstomWebview, close window exception : %s", e16.getMessage());
        }
    }
}
