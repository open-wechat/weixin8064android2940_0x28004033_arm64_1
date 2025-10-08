package com.tencent.mm.plugin.mall.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class z1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d43.d f139744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MallIndexUIv2 f139745e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(MallIndexUIv2 mallIndexUIv2, d43.d dVar) {
        super(false);
        this.f139745e = mallIndexUIv2;
        this.f139744d = dVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f139745e.getContext(), this.f139744d.f208106a, true);
    }
}
