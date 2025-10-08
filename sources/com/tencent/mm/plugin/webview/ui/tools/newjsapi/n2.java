package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176252e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(gj4.j jVar, gj4.y2 y2Var) {
        super(0);
        this.f176251d = jVar;
        this.f176252e = y2Var;
    }

    @Override // di5.a
    public Object invoke() {
        gj4.j jVar = this.f176251d;
        MMWebView mMWebView = jVar.f247400e;
        kotlin.jvm.internal.o.d(mMWebView);
        float mMDensity = mMWebView.getMMDensity();
        gj4.g gVar = jVar.f247399d;
        gj4.y2 y2Var = this.f176252e;
        if (mMDensity <= 0.0f) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleDeviceInfo", "getStatusBarAndActionBarHeight fail, density=" + mMDensity, null);
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail invalid density", null);
        } else {
            HashMap map = new HashMap();
            map.put("statusBarHeight", Integer.valueOf(fi5.d.b(nk.h(jVar.f247396a) / mMDensity)));
            map.put("actionBarHeight", Integer.valueOf(fi5.d.b(nk.a(jVar.f247396a) / mMDensity)));
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        }
        return oh5.f0.f319900a;
    }
}
