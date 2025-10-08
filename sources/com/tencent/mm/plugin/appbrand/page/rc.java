package com.tencent.mm.plugin.appbrand.page;

import android.content.res.Configuration;

/* loaded from: classes8.dex */
public final class rc implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ fb1.a f81973d;

    /* renamed from: e */
    public final /* synthetic */ tc f81974e;

    /* renamed from: f */
    public final /* synthetic */ Configuration f81975f;

    public rc(fb1.a aVar, tc tcVar, Configuration configuration) {
        this.f81973d = aVar;
        this.f81974e = tcVar;
        this.f81975f = configuration;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f81973d.e(this.f81974e.f82024a.Y.shouldInLargeScreenCompatMode(), this.f81975f.orientation);
    }
}
