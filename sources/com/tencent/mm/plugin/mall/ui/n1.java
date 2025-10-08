package com.tencent.mm.plugin.mall.ui;

import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public abstract class n1 {
    public static int a(MallFunction mallFunction) {
        if (mallFunction == null) {
            return 3;
        }
        sf4.f.b().f(mallFunction.f169789d);
        sf4.g.b().d(mallFunction.f169789d);
        if (mallFunction.f169797o != null) {
            sf4.f.b().d(mallFunction);
        }
        if ("wxpay://bizmall/mobile_recharge".equals(mallFunction.f169794i)) {
            return 0;
        }
        if ("wxpay://bizmall/weixin_hongbao".equals(mallFunction.f169794i)) {
            return 4;
        }
        if ("wxpay://bizmall/weixin_scan_qrcode".equals(mallFunction.f169794i)) {
            return 8;
        }
        if ("wxpay://bizmall/weixin_transfer".equals(mallFunction.f169794i)) {
            return 5;
        }
        if ("wxpay://bizmall/weixin_offline_pay".equals(mallFunction.f169794i)) {
            return 6;
        }
        if ("wxpay://bizmall/old_mobile_recharge".equals(mallFunction.f169794i)) {
            return 7;
        }
        if (!x8.K0(mallFunction.f169795m)) {
            return 1;
        }
        if ("wxpay://bizmall/f2f_hongbao".equals(mallFunction.f169794i)) {
            return 9;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MallIndexUIHelper", "doSelectFunction no jump", null);
        return 2;
    }
}
