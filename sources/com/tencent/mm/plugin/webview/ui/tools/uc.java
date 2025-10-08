package com.tencent.mm.plugin.webview.ui.tools;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public class uc implements Callable {

    /* renamed from: d */
    public final /* synthetic */ vc f176761d;

    public uc(vc vcVar) {
        this.f176761d = vcVar;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        vc vcVar = this.f176761d;
        vcVar.f176784d.f174072g.e(vi4.b0.f382820e);
        HashMap map = new HashMap();
        map.put("translate_to_language", com.tencent.mm.sdk.platformtools.k2.c(vcVar.f176784d.f174070e));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("translate_btn_in_webview", "view_clk", map, 30223);
        return null;
    }
}
