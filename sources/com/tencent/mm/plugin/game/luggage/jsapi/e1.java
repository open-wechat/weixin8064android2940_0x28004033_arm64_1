package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.mm.plugin.wepkg.event.DownloadBigPkgCompleteNotify;

/* loaded from: classes6.dex */
public class e1 implements com.tencent.mm.plugin.wepkg.event.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f131210a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131211b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g1 f131212c;

    public e1(g1 g1Var, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131212c = g1Var;
        this.f131210a = str;
        this.f131211b = q5Var;
    }

    @Override // com.tencent.mm.plugin.wepkg.event.c
    public void a(Object obj) {
        if ((obj instanceof DownloadBigPkgCompleteNotify) && this.f131210a.equals(((DownloadBigPkgCompleteNotify) obj).f178109d)) {
            com.tencent.mm.plugin.wepkg.event.h.b(this.f131212c.f131234e);
            this.f131211b.a(null, this.f131212c.f(this.f131210a));
            ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.JsApiGetWepkgFileList");
        }
    }
}
