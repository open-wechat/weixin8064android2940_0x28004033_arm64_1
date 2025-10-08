package com.tencent.mm.plugin.lite.ui;

import android.view.View;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class t1 implements i40.s {

    /* renamed from: a */
    public final /* synthetic */ v1 f135823a;

    public t1(v1 v1Var) {
        this.f135823a = v1Var;
    }

    @Override // i40.s
    public void a(View liteAppView) {
        kotlin.jvm.internal.o.g(liteAppView, "liteAppView");
        if (liteAppView instanceof WxaLiteAppView) {
            HashMap platformViewHashMap = com.tencent.mm.plugin.lite.w.f135849q;
            kotlin.jvm.internal.o.f(platformViewHashMap, "platformViewHashMap");
            WxaLiteAppView wxaLiteAppView = (WxaLiteAppView) liteAppView;
            Long lValueOf = Long.valueOf(wxaLiteAppView.getAppUuid());
            v1 v1Var = this.f135823a;
            platformViewHashMap.put(lValueOf, v1Var);
            com.tencent.mm.sdk.platformtools.m2.s(v1Var.f135830e, "startLiteAppView success,liteAppView uuid:" + wxaLiteAppView.getAppUuid(), null);
            v1Var.f135832g = true;
        }
    }

    @Override // i40.s
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e(this.f135823a.f135830e, "startLiteAppView fail!", null);
    }
}
