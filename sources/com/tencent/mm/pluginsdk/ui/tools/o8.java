package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;

/* loaded from: classes6.dex */
public class o8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f181372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f181373e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f181374f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f181375g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f181376h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a9 f181377i;

    public o8(Context context, String str, String str2, String str3, boolean z16, a9 a9Var) {
        this.f181372d = context;
        this.f181373e = str;
        this.f181374f = str2;
        this.f181375g = str3;
        this.f181376h = z16;
        this.f181377i = a9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ga(yt4.h0.STORAGE, yt4.g0.L, new n8(this))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUtil", "business switch close ,return", null);
            return;
        }
        if (z8.f181549a == null) {
            z8.f181549a = new com.tencent.mm.sdk.platformtools.m6(1, "webview-save-image", 1);
        }
        z8.f181549a.a(new y8(this.f181372d, this.f181373e, this.f181374f, this.f181375g, this.f181376h, 0, null, this.f181377i));
    }
}
