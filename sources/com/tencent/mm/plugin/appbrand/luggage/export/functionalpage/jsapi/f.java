package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.WechatNativeExtraDataInvokeFunctionalPage;
import com.tencent.mm.plugin.appbrand.ui.AppBrandProfileUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nc;
import h21.f5;
import j11.w0;
import oh5.f0;

/* loaded from: classes8.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ String f80706d;

    /* renamed from: e */
    public final /* synthetic */ w0 f80707e;

    /* renamed from: f */
    public final /* synthetic */ g f80708f;

    /* renamed from: g */
    public final /* synthetic */ WechatNativeExtraDataInvokeFunctionalPage f80709g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, w0 w0Var, g gVar, WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage) {
        super(1);
        this.f80706d = str;
        this.f80707e = w0Var;
        this.f80708f = gVar;
        this.f80709g = wechatNativeExtraDataInvokeFunctionalPage;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMActivity it = (MMActivity) obj;
        kotlin.jvm.internal.o.g(it, "it");
        g gVar = this.f80708f;
        it.mmSetOnActivityResultCallback(new e(gVar, this.f80709g, it));
        String str = this.f80706d;
        String str2 = this.f80707e.f275975s.f72895e;
        f5 f5Var = new f5();
        f5Var.f258182d = str;
        AppBrandProfileUI.L6(it, str, 9, 1236, str2, false, f5Var.a(), null, null, je.a.a(gVar));
        it.overridePendingTransition(nc.f196245a, nc.f196246b);
        return f0.f319900a;
    }
}
