package com.tencent.mm.ui.chatting.presenter;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class f implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f189895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f189896e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f189897f;

    public f(i iVar, h hVar, g gVar) {
        this.f189897f = iVar;
        this.f189895d = hVar;
        this.f189896e = gVar;
    }

    @Override // wt0.u
    public void b() {
        vu0.a.b().h(this.f189896e.f189908n, this.f189895d.f189916i, this.f189897f.f189927p);
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return "SEARCH#" + zc1.l0.a(this);
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        h hVar = this.f189895d;
        if (bitmap == null || bitmap.isRecycled()) {
            vu0.a.b().h(this.f189896e.f189908n, hVar.f189916i, this.f189897f.f189927p);
        } else {
            hVar.f189916i.setImageBitmap(bitmap);
        }
    }
}
