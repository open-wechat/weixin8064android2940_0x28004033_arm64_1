package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.autogen.events.WCPayWalletBufferEvent;
import java.util.HashMap;

/* loaded from: classes.dex */
public class j4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WCPayWalletBufferEvent f175087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175088e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175089f;

    public j4(y0 y0Var, WCPayWalletBufferEvent wCPayWalletBufferEvent, gj4.y2 y2Var) {
        this.f175089f = y0Var;
        this.f175087d = wCPayWalletBufferEvent;
        this.f175088e = y2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        WCPayWalletBufferEvent wCPayWalletBufferEvent = this.f175087d;
        int i16 = wCPayWalletBufferEvent.f52293h.f212675a;
        gj4.y2 y2Var = this.f175088e;
        y0 y0Var = this.f175089f;
        if (i16 == 0) {
            HashMap map = new HashMap();
            map.put("buffer", wCPayWalletBufferEvent.f52293h.f212676b);
            y0Var.j5(y2Var, "handleWCPayWalletBuffer:ok", map);
        } else if (i16 == -2) {
            y0Var.j5(y2Var, "handleWCPayWalletBuffer:null", null);
        } else {
            y0Var.j5(y2Var, "handleWCPayWalletBuffer:fail", null);
        }
    }
}
