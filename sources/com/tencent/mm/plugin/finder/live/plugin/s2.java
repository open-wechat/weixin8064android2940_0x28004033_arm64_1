package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f108202d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f108203e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f108204f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f108205g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l3 f108206h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(Bitmap bitmap, ImageView imageView, int i16, String str, l3 l3Var) {
        super(0);
        this.f108202d = bitmap;
        this.f108203e = imageView;
        this.f108204f = i16;
        this.f108205g = str;
        this.f108206h = l3Var;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f108203e;
        Bitmap bitmap = this.f108202d;
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
        } else {
            int i16 = this.f108204f;
            if (i16 >= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", this.f108205g + " resource is null", null);
                imageView.setImageDrawable(this.f108206h.f3734d.getContext().getResources().getDrawable(i16));
            }
        }
        return oh5.f0.f319900a;
    }
}
