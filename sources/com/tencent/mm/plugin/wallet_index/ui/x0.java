package com.tencent.mm.plugin.wallet_index.ui;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f171188d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(WeakReference weakReference) {
        super(0);
        this.f171188d = weakReference;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.WecoinIapUI", "[WeCoin] consumeWeCoin user cancel", null);
        WecoinIapUI wecoinIapUI = (WecoinIapUI) this.f171188d.get();
        if (wecoinIapUI != null) {
            eg4.f fVarA = eg4.f.a(1);
            int i16 = WecoinIapUI.f171086q;
            wecoinIapUI.L6(fVarA, -1);
        }
        return oh5.f0.f319900a;
    }
}
