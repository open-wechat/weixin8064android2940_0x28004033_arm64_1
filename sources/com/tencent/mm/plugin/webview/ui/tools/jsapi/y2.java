package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.HashMap;

/* loaded from: classes.dex */
public class y2 implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175473e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175474f;

    public y2(y0 y0Var, String str, gj4.y2 y2Var) {
        this.f175474f = y0Var;
        this.f175472d = str;
        this.f175473e = y2Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        Integer num = (Integer) obj3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doGetFinderLivePreviewUrl errCode:%s", num);
        HashMap map = new HashMap();
        try {
            map.put("ret", num);
            map.put("url", str);
            map.put("requestId", this.f175472d);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doGetFinderLivePreviewUrl" + e16.getMessage(), null);
        }
        this.f175474f.j5(this.f175473e, "onGetFinderLivePreviewUrl:ok", map);
        return null;
    }
}
