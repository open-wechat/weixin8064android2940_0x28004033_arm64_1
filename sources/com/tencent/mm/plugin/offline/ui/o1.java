package com.tencent.mm.plugin.offline.ui;

import com.tencent.mm.autogen.events.JsApiOfflineUserBindQueryResultCallBackEvent;
import com.tencent.mm.plugin.appbrand.jsapi.m8;
import com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI;
import dl.vh;

/* loaded from: classes10.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsApiOfflineUserBindQueryResultCallBackEvent f143888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI.AnonymousClass2 f143889e;

    public o1(WalletOfflineCoinPurseUI.AnonymousClass2 anonymousClass2, JsApiOfflineUserBindQueryResultCallBackEvent jsApiOfflineUserBindQueryResultCallBackEvent) {
        this.f143889e = anonymousClass2;
        this.f143888d = jsApiOfflineUserBindQueryResultCallBackEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        vh vhVar = this.f143888d.f51792g;
        WalletOfflineCoinPurseUI.this.doSceneForceProgress(new jf4.d(vhVar.f214359a, vhVar.f214363e, vhVar.f214362d, vhVar.f214364f, vhVar.f214366h, vhVar.f214365g, 23, vhVar.f214360b, vhVar.f214361c, m8.NAME, 1137));
    }
}
