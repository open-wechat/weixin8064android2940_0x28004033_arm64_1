package com.tencent.mm.plugin.address.ui;

import com.tencent.mm.plugin.address.model.RcptItem;

/* loaded from: classes.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletAddAddressUI f70274d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(WalletAddAddressUI walletAddAddressUI) {
        super(1);
        this.f70274d = walletAddAddressUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        RcptItem item = (RcptItem) obj;
        kotlin.jvm.internal.o.g(item, "item");
        String strE0 = ph5.n0.e0(new ph5.l1(vk5.d0.v(vk5.d0.n(vk5.v.e(item, w1.f70266d), x1.f70270d))), " ", null, null, 0, null, null, 62, null);
        WalletAddAddressUI walletAddAddressUI = this.f70274d;
        AddrItemView addrItemView = walletAddAddressUI.f70113z;
        if (addrItemView == null) {
            kotlin.jvm.internal.o.o("addrRegion");
            throw null;
        }
        addrItemView.setText(strE0);
        m1 m1Var = walletAddAddressUI.f70097g;
        if (m1Var != null) {
            kotlin.jvm.internal.o.d(m1Var);
            m1Var.dismiss();
            walletAddAddressUI.f70097g = null;
        }
        return oh5.f0.f319900a;
    }
}
