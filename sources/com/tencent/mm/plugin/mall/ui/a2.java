package com.tencent.mm.plugin.mall.ui;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f139555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MallIndexUIv2 f139556e;

    public a2(MallIndexUIv2 mallIndexUIv2, LinearLayout linearLayout) {
        this.f139556e = mallIndexUIv2;
        this.f139555d = linearLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinearLayout linearLayout = this.f139555d;
        int width = linearLayout.getWidth();
        int height = linearLayout.getHeight();
        MallIndexUIv2 mallIndexUIv2 = this.f139556e;
        mallIndexUIv2.M = height;
        int iB = (width - (is4.a.b(mallIndexUIv2.getContext(), 8) * 3)) / 2;
        LinearLayout linearLayout2 = (LinearLayout) mallIndexUIv2.f139495s.findViewById(R.id.jkk);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout2.getLayoutParams();
        int width2 = linearLayout2.getWidth();
        int height2 = linearLayout2.getHeight();
        if (width2 > iB) {
            layoutParams.width = iB;
            width2 = iB;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "headContentLayoutWidth:%s,itemLayoutMaxWidth \uff1a%s,walletLayoutWidth:%s", Integer.valueOf(width), Integer.valueOf(iB), Integer.valueOf(width2));
        LinearLayout linearLayout3 = (LinearLayout) mallIndexUIv2.f139495s.findViewById(R.id.jkg);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) linearLayout3.getLayoutParams();
        layoutParams2.width = width2;
        layoutParams2.height = height2;
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(com.tencent.mm.storage.y2.WALLET_MALL_HEADER_ITEM_WIDTH_INT_SYNC, Integer.valueOf(width2));
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().g(true);
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(com.tencent.mm.storage.y2.WALLET_MALL_HEADER_ITEM_HEIGHT_INT_SYNC, Integer.valueOf(height2));
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().g(true);
        int i16 = (width - (width2 * 2)) / 3;
        com.tencent.mm.wallet_core.model.m1 m1VarAa = ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.WALLET_MALL_HEADER_INTERVAL_INT_SYNC;
        int iIntValue = ((Integer) m1VarAa.i(y2Var, 0)).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "caculate interval:%s lastInterval:%s", Integer.valueOf(i16), Integer.valueOf(iIntValue));
        if (iIntValue != i16) {
            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(y2Var, Integer.valueOf(i16));
            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().g(true);
            layoutParams2.leftMargin = i16;
            layoutParams.rightMargin = i16;
        }
        linearLayout3.setLayoutParams(layoutParams2);
        linearLayout2.setLayoutParams(layoutParams);
    }
}
