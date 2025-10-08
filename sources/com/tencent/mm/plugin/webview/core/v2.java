package com.tencent.mm.plugin.webview.core;

import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f171976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f171977e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f171978f;

    public v2(c3 c3Var, int i16, int i17) {
        this.f171976d = c3Var;
        this.f171977e = i16;
        this.f171978f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c3 c3Var = this.f171976d;
        ij4.b bVar = c3Var.f171902l;
        int iF = c3Var.f171880a.getSettings().f();
        bVar.f270539g = this.f171977e;
        bVar.f270540h = iF;
        gj4.m mVarG0 = c3Var.g0();
        boolean z16 = mVarG0.f247431i;
        int i16 = this.f171978f;
        if (z16) {
            HashMap map = new HashMap();
            map.put("fontSize", String.valueOf(i16));
            mVarG0.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + gj4.x2.c("menu:setfont", map, mVarG0.f247439q, mVarG0.f247440r) + ")", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onFontSizeChanged fail, not ready", null);
        }
        Iterator it = c3Var.Y.iterator();
        while (it.hasNext()) {
            ((d3) it.next()).g(i16);
        }
    }
}
