package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public final class m4 implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ie.h f75175d;

    public m4(ie.h hVar) {
        this.f75175d = hVar;
    }

    @Override // wt0.u
    public void b() {
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return "JsApiOperateWXData";
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        ie.h hVar = this.f75175d;
        if (hVar != null) {
            hVar.a(bitmap);
        }
    }
}
