package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class t2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f172428d;

    /* renamed from: e */
    public final /* synthetic */ zc.b f172429e;

    public t2(u2 u2Var, String str, zc.b bVar) {
        this.f172428d = str;
        this.f172429e = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bundle bundle = new Bundle();
        String str = this.f172428d;
        bundle.putString("rawUrl", str);
        zc.b bVar = this.f172429e;
        bundle.putBoolean("from_find_more_friend", ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443453n.getBoolean("from_find_more_friend", false));
        ((zc.u) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443408f).f443449a.g(str, bundle);
    }
}
