package com.tencent.mm.plugin.address.ui;

import android.widget.LinearLayout;

/* loaded from: classes.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletAddAddressUI f70281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(WalletAddAddressUI walletAddAddressUI) {
        super(1);
        this.f70281d = walletAddAddressUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        WalletAddAddressUI walletAddAddressUI = this.f70281d;
        if (zBooleanValue) {
            LinearLayout linearLayout = walletAddAddressUI.f70104q;
            if (linearLayout == null) {
                kotlin.jvm.internal.o.o("addrCaptureMapLL");
                throw null;
            }
            linearLayout.performClick();
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("map_select_street", "view_clk", walletAddAddressUI.f70100m, 33328);
        } else {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("map_select_street", "view_exp", walletAddAddressUI.f70100m, 33328);
        }
        return oh5.f0.f319900a;
    }
}
