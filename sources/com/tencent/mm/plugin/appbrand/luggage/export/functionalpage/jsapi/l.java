package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.WechatNativeExtraDataInvokeFunctionalPage;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nc;
import oh5.f0;

/* loaded from: classes8.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m f80719d;

    /* renamed from: e */
    public final /* synthetic */ WechatNativeExtraDataInvokeFunctionalPage f80720e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage, String str) {
        super(1);
        this.f80719d = mVar;
        this.f80720e = wechatNativeExtraDataInvokeFunctionalPage;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMActivity it = (MMActivity) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.mmSetOnActivityResultCallback(new k(this.f80719d, this.f80720e, it));
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://jiazhang.qq.com/wap/family/dist/main/index.html?_wv=1&source=h5_wx_sdk#/Index");
        intent.putExtra("forceHideShare", true);
        oq4.l.o(it, "webview", ".ui.tools.WebViewUI", intent, je.a.a(it), true);
        it.overridePendingTransition(nc.f196245a, nc.f196246b);
        return f0.f319900a;
    }
}
