package com.tencent.mm.plugin.webview.model;

/* loaded from: classes.dex */
public class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f172747d;

    /* renamed from: e */
    public final /* synthetic */ String f172748e;

    public b0(c0 c0Var, String str, String str2) {
        this.f172747d = str;
        this.f172748e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        j0.a(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f172747d, this.f172748e, null);
    }
}
