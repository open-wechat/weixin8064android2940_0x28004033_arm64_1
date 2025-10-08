package com.tencent.mm.app;

import android.content.Intent;

/* loaded from: classes11.dex */
public class p extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f50986d;

    public p(t tVar, Intent intent) {
        this.f50986d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(this.f50986d, x.f51231s);
    }
}
