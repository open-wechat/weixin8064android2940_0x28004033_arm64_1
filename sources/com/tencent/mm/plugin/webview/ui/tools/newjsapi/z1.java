package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import wq4.oi3;

/* loaded from: classes.dex */
public final class z1 implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176540a;

    public z1(com.tencent.mm.ipcinvoker.r rVar) {
        this.f176540a = rVar;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetWCCoinBalance", "[WeCoin] getWeCoinBalance onFailed,errorType:" + i16 + ",errorCode:" + i17 + ",msg:" + str, null);
        com.tencent.mm.ipcinvoker.r rVar = this.f176540a;
        if (rVar != null) {
            rVar.a(null);
        }
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        oi3 data = (oi3) obj;
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetWCCoinBalance", "[WeCoin] getWeCoinBalance onSuccess,data:" + data.f406582d, null);
        Bundle bundle = new Bundle();
        bundle.putByteArray("responseKey", data.toByteArray());
        com.tencent.mm.ipcinvoker.r rVar = this.f176540a;
        if (rVar != null) {
            rVar.a(bundle);
        }
    }
}
