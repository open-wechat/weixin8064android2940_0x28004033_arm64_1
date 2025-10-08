package com.tencent.mm.plugin.appbrand.jsapi.bizvideochannel;

import android.content.Context;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.webview.ui.tools.widget.m1;
import com.tencent.mm.plugin.webview.ui.tools.widget.n1;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import yb0.q2;

/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f75527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f75528e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f75529f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f75530g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f75531h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f75532i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f75533m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f75534n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f75535o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f75536p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f75537q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f75538r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f75539s;

    public c(l lVar, String str, String str2, double d16, String str3, boolean z16, boolean z17, int i16, boolean z18, int i17, boolean z19, boolean z26, String str4) {
        this.f75527d = lVar;
        this.f75528e = str;
        this.f75529f = str2;
        this.f75530g = d16;
        this.f75531h = str3;
        this.f75532i = z16;
        this.f75533m = z17;
        this.f75534n = i16;
        this.f75535o = z18;
        this.f75536p = i17;
        this.f75537q = z19;
        this.f75538r = z26;
        this.f75539s = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context f139119d;
        l lVar = this.f75527d;
        if (lVar == null || (f139119d = lVar.getF139119d()) == null) {
            return;
        }
        String str = this.f75531h;
        boolean z16 = this.f75532i;
        boolean z17 = this.f75533m;
        int i16 = this.f75534n;
        boolean z18 = this.f75535o;
        int i17 = this.f75536p;
        boolean z19 = this.f75537q;
        boolean z26 = this.f75538r;
        String str2 = this.f75539s;
        boolean zEquals = this.f75528e.equals("portrait");
        m2.j("MicroMsg.JsApiOpenWebViewUseFastLoad", "createHalfScreenWebView", null);
        m mVarC = n0.c(q2.class);
        o.f(mVarC, "getService(...)");
        String str3 = this.f75529f;
        o.d(str3);
        ((m1) q2.Sc((q2) mVarC, f139119d, str3, null, new n1((float) this.f75530g, 0.0f, str, z16, z17, i16, false, z18, i17, false, false, 0, false, z19, z26, str2, zEquals, 0, false, 0, false, 1973826, null), 4, null)).show();
    }
}
