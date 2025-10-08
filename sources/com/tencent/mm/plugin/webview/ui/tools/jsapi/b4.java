package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.HashMap;

/* loaded from: classes.dex */
public class b4 implements mq4.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174880a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f174881b;

    public b4(y0 y0Var, gj4.y2 y2Var) {
        this.f174881b = y0Var;
        this.f174880a = y2Var;
    }

    @Override // mq4.q
    public void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "secureTunnel callback fail", null);
        HashMap map = new HashMap();
        map.put("err_desc", str);
        this.f174881b.j5(this.f174880a, "secureTunnel:fail", map);
    }

    @Override // mq4.q
    public void onSuccess(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "secureTunnel callback success", null);
        HashMap map = new HashMap();
        map.put("respbuf", str);
        this.f174881b.j5(this.f174880a, "secureTunnel:ok", map);
    }
}
