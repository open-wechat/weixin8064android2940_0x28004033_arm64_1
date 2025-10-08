package com.tencent.mm.plugin.appbrand.jsapi.pay;

import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public class u implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ WalletJsapiData f77803d;

    /* renamed from: e */
    public final /* synthetic */ v9 f77804e;

    public u(v vVar, WalletJsapiData walletJsapiData, v9 v9Var) {
        this.f77803d = walletJsapiData;
        this.f77804e = v9Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((nb0.q) ((ob0.o) bv4.n0.c(ob0.o.class))).getClass();
        mq4.z.c((MMActivity) obj, this.f77803d, 1, this.f77804e);
        return oh5.f0.f319900a;
    }
}
