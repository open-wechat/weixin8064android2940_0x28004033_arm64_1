package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class r8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f176668d;

    /* renamed from: e */
    public final /* synthetic */ String f176669e;

    /* renamed from: f */
    public final /* synthetic */ Bundle f176670f;

    /* renamed from: g */
    public final /* synthetic */ boolean f176671g;

    /* renamed from: h */
    public final /* synthetic */ n7 f176672h;

    public r8(n7 n7Var, String str, String str2, Bundle bundle, boolean z16) {
        this.f176672h = n7Var;
        this.f176668d = str;
        this.f176669e = str2;
        this.f176670f = bundle;
        this.f176671g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        n7 n7Var = this.f176672h;
        if (n7Var.f175795e.get() == null || ((WebViewUI) n7Var.f175795e.get()).isFinishing()) {
            return;
        }
        ((WebViewUI) n7Var.f175795e.get()).f173806x0.M(this.f176668d, this.f176669e, gj4.a.a(this.f176670f), this.f176671g);
    }
}
