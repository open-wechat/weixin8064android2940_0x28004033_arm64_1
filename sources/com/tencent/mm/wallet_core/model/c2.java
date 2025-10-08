package com.tencent.mm.wallet_core.model;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public abstract class c2 {
    public static String a() {
        if (nt0.w1.J()) {
            return a3.f181960a.getString(R.string.b_5);
        }
        String strDa = ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).da();
        if (x8.K0(strDa)) {
            return com.tencent.mm.wallet_core.ui.r1.R() ? a3.f181960a.getString(R.string.b_4) : a3.f181960a.getString(R.string.b_3);
        }
        m2.j("MicrMsg.WalletWordingManager", "get wechat user wallet entry : %s", strDa);
        return com.tencent.mm.wallet_core.ui.r1.R() ? a3.f181960a.getString(R.string.mew, strDa) : a3.f181960a.getString(R.string.mev, strDa);
    }

    public static String b() {
        return nt0.w1.J() ? "R" : nt0.w1.A() ? "HK$" : "\u00a5";
    }

    public static String c() {
        if (nt0.w1.J()) {
            return a3.f181960a.getString(R.string.b2o);
        }
        String strDa = ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).da();
        if (x8.K0(strDa)) {
            return a3.f181960a.getString(R.string.ky7);
        }
        m2.j("MicrMsg.WalletWordingManager", "get wechat user wallet entry : %s", strDa);
        return a3.f181960a.getString(R.string.n2y, strDa);
    }
}
