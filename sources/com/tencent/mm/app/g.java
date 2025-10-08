package com.tencent.mm.app;

import android.content.Intent;

/* loaded from: classes11.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f50778d;

    /* renamed from: e */
    public final /* synthetic */ x f50779e;

    public g(x xVar, String str) {
        this.f50779e = xVar;
        this.f50778d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        intent.setAction("com.tencent.mm.AppForegroundDelegate.ACTION_ACTIVE");
        intent.putExtra("com.tencent.mm.AppForegroundDelegate.ACTIVITY_NAME", this.f50778d);
        this.f50779e.f51247o.f51191b.onReceive(com.tencent.mm.sdk.platformtools.a3.f181960a, intent);
    }
}
