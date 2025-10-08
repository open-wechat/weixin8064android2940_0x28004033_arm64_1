package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public final class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f177662d;

    public k1(String str) {
        this.f177662d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co.a.makeText(a3.f181960a, this.f177662d, 0).show();
    }
}
