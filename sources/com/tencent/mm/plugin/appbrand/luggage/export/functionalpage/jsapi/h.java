package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.WechatNativeExtraDataInvokeFunctionalPage;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes8.dex */
public final class h implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f80710d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WechatNativeExtraDataInvokeFunctionalPage f80711e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f80712f;

    public h(j jVar, WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage, MMActivity mMActivity) {
        this.f80710d = jVar;
        this.f80711e = wechatNativeExtraDataInvokeFunctionalPage;
        this.f80712f = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        b.a(this.f80710d, this.f80711e, this.f80712f, null, 4, null);
        this.f80712f.finish();
    }
}
