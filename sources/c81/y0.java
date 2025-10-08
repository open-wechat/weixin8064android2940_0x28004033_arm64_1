package c81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class y0 extends com.tencent.mm.plugin.appbrand.jsapi.webview.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f20817a;

    public y0(r1 r1Var) {
        this.f20817a = r1Var;
    }

    @Override // com.tencent.xweb.VideoJsCallback
    public boolean onSetRequestedOrientation(int i16) {
        r1 r1Var = this.f20817a;
        nb1.k kVarQ0 = r1Var.f20760e.Q0();
        if (kVarQ0 == null) {
            m2.s("MicroMsg.AppBrand.HTMLWebViewWithBWC", "onSetRequestedOrientation hash[%d] NULL fullscreenImpl", Integer.valueOf(r1Var.hashCode()));
            return false;
        }
        kVarQ0.h(nb1.h.a(i16));
        return true;
    }
}
