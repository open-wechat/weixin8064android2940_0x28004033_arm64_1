package com.tencent.mm.plugin.wallet_index.ui;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WecoinIapUI f171184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f171185e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(WecoinIapUI wecoinIapUI, WeakReference weakReference) {
        super(1);
        this.f171184d = wecoinIapUI;
        this.f171185e = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.a aVar = (ge4.a) obj;
        kotlin.jvm.internal.o.g(aVar, "<name for destructuring parameter 0>");
        ge4.j jVar = aVar.f237818a;
        int iOrdinal = jVar.ordinal();
        if (iOrdinal == 0) {
            m2.e("MicroMsg.WecoinIapUI", "[WeCoin] consumeWeCoin failed, onError, type:" + jVar, null);
        } else if (iOrdinal == 1) {
            m2.e("MicroMsg.WecoinIapUI", "[WeCoin] consumeWeCoin failed, insufficient, type:" + jVar, null);
        } else if (iOrdinal == 2) {
            m2.e("MicroMsg.WecoinIapUI", "[WeCoin] consumeWeCoin failed, intercept, type:" + jVar, null);
        }
        int i16 = this.f171184d.f171092m;
        WecoinIapUI wecoinIapUI = (WecoinIapUI) this.f171185e.get();
        if (wecoinIapUI != null) {
            Intent intent = new Intent();
            intent.putExtra("key_err_code", jVar.ordinal());
            intent.putExtra("key_err_msg", jVar.name());
            wecoinIapUI.setResult(-1, intent);
            wecoinIapUI.finish();
        }
        return oh5.f0.f319900a;
    }
}
