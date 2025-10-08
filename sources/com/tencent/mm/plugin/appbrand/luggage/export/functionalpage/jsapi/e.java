package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.WechatNativeExtraDataInvokeFunctionalPage;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes8.dex */
public final class e implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f80703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WechatNativeExtraDataInvokeFunctionalPage f80704e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f80705f;

    public e(g gVar, WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage, MMActivity mMActivity) {
        this.f80703d = gVar;
        this.f80704e = wechatNativeExtraDataInvokeFunctionalPage;
        this.f80705f = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        b.a(this.f80703d, this.f80704e, this.f80705f, null, 4, null);
        this.f80705f.finish();
    }
}
