package com.tencent.mm.plugin.mv.ui.uic;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes9.dex */
public final class a6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f142212d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f142213e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e8 f142214f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(Bitmap bitmap, ImageView imageView, e8 e8Var) {
        super(0);
        this.f142212d = bitmap;
        this.f142213e = imageView;
        this.f142214f = e8Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f142213e.setImageBitmap(com.tencent.mm.sdk.platformtools.x.R(this.f142212d, 0.5f, 15, false, -1L));
        e8 e8Var = this.f142214f;
        if (e8Var != null) {
            Bitmap bitmap = this.f142212d;
            kotlin.jvm.internal.o.f(bitmap, "$bitmap");
            e8Var.a(bitmap);
        }
        return oh5.f0.f319900a;
    }
}
