package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.autogen.events.ECardJsApiCheckEvent;

/* loaded from: classes.dex */
public class k4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ECardJsApiCheckEvent f175106d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175107e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175108f;

    public k4(y0 y0Var, ECardJsApiCheckEvent eCardJsApiCheckEvent, gj4.y2 y2Var) {
        this.f175108f = y0Var;
        this.f175106d = eCardJsApiCheckEvent;
        this.f175107e = y2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "run ecard jsapi check callback", null);
        int i16 = this.f175106d.f51444h.f213383a;
        gj4.y2 y2Var = this.f175107e;
        y0 y0Var = this.f175108f;
        if (i16 == 0) {
            y0Var.j5(y2Var, "openECard:ok", null);
        } else {
            y0Var.j5(y2Var, "openECard:fail", null);
        }
    }
}
