package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import android.view.View;

/* loaded from: classes10.dex */
public class y1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d43.d f139739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MallIndexUIv2 f139740e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(MallIndexUIv2 mallIndexUIv2, d43.d dVar) {
        super(false);
        this.f139740e = mallIndexUIv2;
        this.f139739d = dVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        new Intent();
        com.tencent.mm.wallet_core.ui.r1.b0(this.f139740e, this.f139739d.f208106a);
    }
}
