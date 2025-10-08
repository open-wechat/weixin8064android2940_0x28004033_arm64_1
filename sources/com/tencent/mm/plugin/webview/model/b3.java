package com.tencent.mm.plugin.webview.model;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class b3 {

    /* renamed from: a, reason: collision with root package name */
    public a3 f172754a;

    /* renamed from: b, reason: collision with root package name */
    public int f172755b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f172756c;

    public static final void a(b3 b3Var) {
        h2 h2Var;
        WeakReference weakReference = b3Var.f172756c;
        if (weakReference != null && ((h2) weakReference.get()) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[goBackWebview]", null);
            WeakReference weakReference2 = b3Var.f172756c;
            if (weakReference2 != null && (h2Var = (h2) weakReference2.get()) != null) {
                ((com.tencent.mm.plugin.webview.core.n2) h2Var).d();
            }
        }
        b3Var.c();
    }

    public static final void b(b3 b3Var, String str) {
        h2 h2Var;
        WeakReference weakReference = b3Var.f172756c;
        if (weakReference != null && ((h2) weakReference.get()) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[goRedirectWebview] redirectUrl = " + str, null);
            WeakReference weakReference2 = b3Var.f172756c;
            if (weakReference2 != null && (h2Var = (h2) weakReference2.get()) != null) {
                ((com.tencent.mm.plugin.webview.core.n2) h2Var).b(str, 9);
            }
        }
        b3Var.c();
    }

    public final void c() {
        u2 u2Var;
        wd1.c0 c0Var;
        wd1.c0 c0Var2;
        a3 a3Var = this.f172754a;
        if (a3Var != null && (c0Var2 = a3Var.f172734g) != null) {
            c0Var2.f();
            a3Var.f172734g = null;
            a3Var.f172733f = null;
        }
        a3 a3Var2 = this.f172754a;
        if (a3Var2 != null && (u2Var = a3Var2.f172733f) != null) {
            u2Var.f173065b.c(u2Var.f173066c);
            a3 a3Var3 = u2Var.f173067d;
            if (a3Var3 != null && (c0Var = a3Var3.f172734g) != null) {
                c0Var.f();
                a3Var3.f172734g = null;
                a3Var3.f172733f = null;
            }
            u2Var.f173067d = null;
        }
        this.f172754a = null;
        this.f172756c = null;
    }
}
