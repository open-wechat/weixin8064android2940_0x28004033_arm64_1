package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.HashMap;

/* loaded from: classes.dex */
public class e4 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174968d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f174969e;

    public e4(y0 y0Var, gj4.y2 y2Var) {
        this.f174969e = y0Var;
        this.f174968d = y2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.b bVar = (ge4.b) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[WeCoin] consumeWeCoin onSuccess, data:%s", Long.valueOf(bVar.f237819a));
        HashMap map = new HashMap();
        map.put("balance", Long.valueOf(bVar.f237819a));
        StringBuilder sb6 = new StringBuilder();
        gj4.y2 y2Var = this.f174968d;
        sb6.append(y2Var.f247564i);
        sb6.append(":ok");
        this.f174969e.j5(y2Var, sb6.toString(), map);
        return null;
    }
}
