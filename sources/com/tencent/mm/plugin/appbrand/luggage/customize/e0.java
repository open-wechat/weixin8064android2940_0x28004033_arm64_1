package com.tencent.mm.plugin.appbrand.luggage.customize;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class e0 implements wt0.u {

    /* renamed from: d */
    public final /* synthetic */ l21.b f80620d;

    public e0(g0 g0Var, l21.b bVar) {
        this.f80620d = bVar;
    }

    @Override // wt0.u
    public void b() {
        l21.b bVar = this.f80620d;
        if (bVar == null) {
            return;
        }
        bVar.a(null);
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return "WxaIcon" + hashCode();
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        l21.b bVar = this.f80620d;
        if (bVar == null) {
            return;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            bVar.a(null);
        } else {
            bVar.a(bitmap);
        }
    }
}
