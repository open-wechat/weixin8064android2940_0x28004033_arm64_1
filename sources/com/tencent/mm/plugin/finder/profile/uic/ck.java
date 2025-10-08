package com.tencent.mm.plugin.finder.profile.uic;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class ck implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f116670a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f116671b;

    public ck(String str, ImageView imageView) {
        this.f116670a = str;
        this.f116671b = imageView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ah0.v.V(new bk(this.f116671b));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileUiStyleUIC", "[handleProfileCover] [" + bitmap.getWidth() + ':' + bitmap.getHeight() + "] allocationByteCount=" + com.tencent.mm.sdk.platformtools.x8.e0(bitmap.getAllocationByteCount()) + " coverUrl=" + this.f116670a, null);
        }
    }
}
