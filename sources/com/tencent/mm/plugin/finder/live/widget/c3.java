package com.tencent.mm.plugin.finder.live.widget;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class c3 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f111393a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f111394b;

    public c3(ImageView imageView, String str) {
        this.f111393a = imageView;
        this.f111394b = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new b3((Bitmap) obj, this.f111393a, this.f111394b));
    }
}
