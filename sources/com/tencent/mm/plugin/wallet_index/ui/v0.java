package com.tencent.mm.plugin.wallet_index.ui;

import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.c1;
import java.lang.ref.WeakReference;
import rg0.j1;

/* loaded from: classes10.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WecoinIapUI f171180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f171181e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(WecoinIapUI wecoinIapUI, WeakReference weakReference) {
        super(1);
        this.f171180d = wecoinIapUI;
        this.f171181e = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.b bVar = (ge4.b) obj;
        kotlin.jvm.internal.o.g(bVar, "<name for destructuring parameter 0>");
        s1 s1Var = j1.n().f345592b;
        WecoinIapUI wecoinIapUI = this.f171180d;
        s0 s0Var = wecoinIapUI.f171087e;
        kotlin.jvm.internal.o.e(s0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.wallet_index.ui.WecoinIapData");
        s1Var.g(new c1(s0Var.f171168i, s0Var.f171160a, s0Var.f171161b, s0Var.f171163d, 1, null));
        wecoinIapUI.f171091i = wecoinIapUI.f171090h;
        WecoinIapUI wecoinIapUI2 = (WecoinIapUI) this.f171181e.get();
        if (wecoinIapUI2 != null) {
            wecoinIapUI2.M6();
        }
        m2.j("MicroMsg.WecoinIapUI", "[WeCoin] consumeWeCoin onSuccess, data:%s", Long.valueOf(bVar.f237819a));
        return oh5.f0.f319900a;
    }
}
