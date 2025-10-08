package com.tencent.mm.feature.finder.live;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class m3 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f62964a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f62965b;

    public m3(ImageView imageView, di5.l lVar) {
        this.f62964a = imageView;
        this.f62965b = lVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        oh5.f0 f0Var;
        Bitmap bitmap = (Bitmap) obj;
        di5.l lVar = this.f62965b;
        ImageView imageView = this.f62964a;
        if (bitmap != null) {
            ah0.v.V(new k3(imageView, bitmap, lVar));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ah0.v.V(new l3(lVar, imageView));
        }
    }
}
