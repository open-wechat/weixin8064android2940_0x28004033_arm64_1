package com.tencent.mm.plugin.webview.ui.tools;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class s9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f176697d;

    /* renamed from: e */
    public final /* synthetic */ String f176698e;

    /* renamed from: f */
    public final /* synthetic */ n7 f176699f;

    public s9(n7 n7Var, String str, String str2) {
        this.f176699f = n7Var;
        this.f176697d = str;
        this.f176698e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        n7 n7Var = this.f176699f;
        if (n7Var.f175795e.get() != null) {
            WeakReference weakReference = n7Var.f175795e;
            if (((WebViewUI) weakReference.get()).isFinishing()) {
                return;
            }
            String str = this.f176697d;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                return;
            }
            String str2 = this.f176698e;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                n7Var.j().putExtra("view_port_code", str2);
            }
            ((WebViewUI) weakReference.get()).b8(str, null, false);
        }
    }
}
