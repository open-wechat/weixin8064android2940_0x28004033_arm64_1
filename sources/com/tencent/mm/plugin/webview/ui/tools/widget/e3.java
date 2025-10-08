package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class e3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f177031d;

    /* renamed from: e */
    public final /* synthetic */ String f177032e;

    /* renamed from: f */
    public final /* synthetic */ Bundle f177033f;

    /* renamed from: g */
    public final /* synthetic */ boolean f177034g;

    /* renamed from: h */
    public final /* synthetic */ o3 f177035h;

    public e3(o3 o3Var, String str, String str2, Bundle bundle, boolean z16) {
        this.f177035h = o3Var;
        this.f177031d = str;
        this.f177032e = str2;
        this.f177033f = bundle;
        this.f177034g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f177035h.f177313f.f177374g.M(this.f177031d, this.f177032e, gj4.a.a(this.f177033f), this.f177034g);
    }
}
