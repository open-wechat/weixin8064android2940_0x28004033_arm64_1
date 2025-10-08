package com.tencent.mm.plugin.webview.ui.tools;

import android.view.Window;

/* loaded from: classes6.dex */
public final class kd implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ld f175560d;

    /* renamed from: e */
    public final /* synthetic */ Window f175561e;

    public kd(ld ldVar, Window window) {
        this.f175560d = ldVar;
        this.f175561e = window;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        ld ldVar = this.f175560d;
        synchronized (ldVar.f175610b) {
            byte[] bArr = ldVar.f175610b;
            kotlin.jvm.internal.o.g(bArr, "<this>");
            int i16 = 0;
            for (byte b16 : bArr) {
                i16 += b16;
            }
            z16 = i16 >= 1;
        }
        try {
            if (z16) {
                this.f175561e.addFlags(8192);
            } else {
                this.f175561e.clearFlags(8192);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewWindowSecureHandler", "resetSecureFlagToWindow hidden?:" + z16 + ", exception:" + th6, null);
        }
    }
}
