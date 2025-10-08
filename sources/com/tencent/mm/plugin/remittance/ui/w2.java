package com.tencent.mm.plugin.remittance.ui;

import com.tencent.liteapp.storage.WxaLiteAppInfo;

/* loaded from: classes10.dex */
public final class w2 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a */
    public final /* synthetic */ f3 f148689a;

    public w2(f3 f3Var) {
        this.f148689a = f3Var;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "preloadLiteApp fail: " + appId + ", errCode: " + i16, null);
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "preloadLiteApp success: " + info + ", errCode: " + i16, null);
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        f3 f3Var = this.f148689a;
        ((com.tencent.mm.feature.lite.i) g0Var).ld(f3Var.f148394d, "wxalite5902f97ca32a59d74355fc2e32843e79@pay", "pages/home/home", "preloadLiteApp");
        f3Var.f148402o = true;
    }
}
