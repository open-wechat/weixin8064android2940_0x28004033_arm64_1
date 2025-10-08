package com.tencent.mm.plugin.mall.ui;

import android.view.View;

/* loaded from: classes9.dex */
public class e2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallIndexUIv2 f139592d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(MallIndexUIv2 mallIndexUIv2) {
        super(false);
        this.f139592d = mallIndexUIv2;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "click settings btn", null);
        oq4.l.h(this.f139592d.getContext(), "mall", ".ui.MallFunctionSettingsUI");
    }
}
