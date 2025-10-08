package com.tencent.mm.plugin.voip.ui;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes3.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerVoipQoSUI f166926d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(RepairerVoipQoSUI repairerVoipQoSUI) {
        super(0);
        this.f166926d = repairerVoipQoSUI;
    }

    @Override // di5.a
    public Object invoke() {
        final RepairerVoipQoSUI repairerVoipQoSUI = this.f166926d;
        c75.s sVar = new c75.s() { // from class: com.tencent.mm.plugin.voip.ui.RepairerVoipQoSUI$paramsAdapter$2$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new y(new k0(repairerVoipQoSUI));
            }
        };
        int i16 = RepairerVoipQoSUI.n;
        return new WxRecyclerAdapter(sVar, repairerVoipQoSUI.L6(), false);
    }
}
