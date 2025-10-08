package com.tencent.mm.plugin.appbrand.ui.recents;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class i implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f84861d;

    public i(l lVar) {
        this.f84861d = lVar;
    }

    @Override // wt0.u
    public void b() {
        this.f84861d.a();
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return "LoadShowcaseImageTask";
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        l lVar = this.f84861d;
        lVar.f84884e = bitmap;
        lVar.a();
    }
}
