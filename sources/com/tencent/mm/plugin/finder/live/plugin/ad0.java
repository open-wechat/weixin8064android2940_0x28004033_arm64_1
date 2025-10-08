package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class ad0 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f105966a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f105967b;

    public ad0(String str, ImageView imageView) {
        this.f105966a = str;
        this.f105967b = imageView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (!kotlin.jvm.internal.o.b(((oe2.q3) aVar.f356742a).getUrl(), this.f105966a) || bitmap == null) {
            return;
        }
        ah0.v.V(new zc0(this.f105967b, bitmap));
    }
}
