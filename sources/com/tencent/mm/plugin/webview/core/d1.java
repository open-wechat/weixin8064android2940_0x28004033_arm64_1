package com.tencent.mm.plugin.webview.core;

import android.net.Uri;
import java.io.UnsupportedEncodingException;

/* loaded from: classes6.dex */
public final class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.xweb.x0 f171780d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f171781e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.xweb.y0 f171782f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f171783g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f171784h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f171785i;

    public d1(com.tencent.xweb.x0 x0Var, g1 g1Var, com.tencent.xweb.y0 y0Var, String str, int i16, int i17) {
        this.f171780d = x0Var;
        this.f171781e = g1Var;
        this.f171782f = y0Var;
        this.f171783g = str;
        this.f171784h = i16;
        this.f171785i = i17;
    }

    @Override // java.lang.Runnable
    public final void run() throws UnsupportedEncodingException {
        String path;
        com.tencent.xweb.x0 x0Var = this.f171780d;
        if (!x0Var.isForMainFrame()) {
            Uri url = x0Var.getUrl();
            boolean z16 = false;
            if (url != null && (path = url.getPath()) != null && wk5.i0.l(path, ".ico", false)) {
                z16 = true;
            }
            if (z16) {
                return;
            }
        }
        String host = x0Var.getUrl().getHost();
        if (host == null) {
            host = "";
        }
        String str = host;
        Uri url2 = x0Var.getUrl();
        String string = url2 != null ? url2.toString() : null;
        g1 g1Var = this.f171781e;
        String strA = g1.a(g1Var, string);
        com.tencent.xweb.y0 y0Var = this.f171782f;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22086, 2, Integer.valueOf(y0Var != null ? y0Var.f204625c : -1), str, strA, g1.a(g1Var, y0Var != null ? y0Var.f204626d : null), Integer.valueOf(x0Var.isForMainFrame() ? 1 : 0), this.f171783g, Integer.valueOf(this.f171784h), Integer.valueOf(this.f171785i));
    }
}
