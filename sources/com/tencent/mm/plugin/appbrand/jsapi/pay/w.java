package com.tencent.mm.plugin.appbrand.jsapi.pay;

import com.tencent.mm.autogen.events.WCPayWalletBufferEvent;
import java.util.HashMap;

/* loaded from: classes.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WCPayWalletBufferEvent f77814d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77815e;

    /* renamed from: f */
    public final /* synthetic */ int f77816f;

    /* renamed from: g */
    public final /* synthetic */ x f77817g;

    public w(x xVar, WCPayWalletBufferEvent wCPayWalletBufferEvent, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f77817g = xVar;
        this.f77814d = wCPayWalletBufferEvent;
        this.f77815e = lVar;
        this.f77816f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        WCPayWalletBufferEvent wCPayWalletBufferEvent = this.f77814d;
        int i16 = wCPayWalletBufferEvent.f52293h.f212675a;
        x xVar = this.f77817g;
        int i17 = this.f77816f;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77815e;
        if (i16 == 0) {
            new HashMap().put("buffer", wCPayWalletBufferEvent.f52293h.f212676b);
            lVar.a(i17, xVar.o("ok"));
        } else if (i16 == -2) {
            lVar.a(i17, xVar.o("null"));
        } else {
            lVar.a(i17, xVar.o("fail"));
        }
    }
}
