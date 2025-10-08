package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.WechatNativeExtraDataInvokeFunctionalPage;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes8.dex */
public final class k implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f80716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WechatNativeExtraDataInvokeFunctionalPage f80717e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f80718f;

    public k(m mVar, WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage, MMActivity mMActivity) {
        this.f80716d = mVar;
        this.f80717e = wechatNativeExtraDataInvokeFunctionalPage;
        this.f80718f = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        b.a(this.f80716d, this.f80717e, this.f80718f, null, 4, null);
        this.f80718f.finish();
    }
}
