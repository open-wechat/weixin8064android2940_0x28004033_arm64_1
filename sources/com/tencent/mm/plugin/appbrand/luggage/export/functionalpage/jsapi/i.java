package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.WxaExposedParams;
import com.tencent.mm.plugin.appbrand.l9;
import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.WechatNativeExtraDataInvokeFunctionalPage;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nc;
import oh5.f0;

/* loaded from: classes8.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j f80713d;

    /* renamed from: e */
    public final /* synthetic */ WechatNativeExtraDataInvokeFunctionalPage f80714e;

    /* renamed from: f */
    public final /* synthetic */ WxaExposedParams f80715f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage, WxaExposedParams wxaExposedParams) {
        super(1);
        this.f80713d = jVar;
        this.f80714e = wechatNativeExtraDataInvokeFunctionalPage;
        this.f80715f = wxaExposedParams;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMActivity it = (MMActivity) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.mmSetOnActivityResultCallback(new h(this.f80713d, this.f80714e, it));
        Intent intent = new Intent();
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, it.getString(R.string.ph));
        intent.putExtra("rawUrl", l9.a(this.f80715f));
        intent.putExtra("forceHideShare", true);
        oq4.l.o(it, "webview", ".ui.tools.WebViewUI", intent, je.a.a(it), true);
        it.overridePendingTransition(nc.f196245a, nc.f196246b);
        return f0.f319900a;
    }
}
