package ld2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import wq4.ug1;

/* loaded from: classes.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f297736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f297737e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ug1 f297738f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(Bitmap bitmap, ImageView imageView, ug1 ug1Var) {
        super(0);
        this.f297736d = bitmap;
        this.f297737e = imageView;
        this.f297738f = ug1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f297736d;
        if (bitmap != null) {
            ImageView imageView = this.f297737e;
            imageView.setBackgroundDrawable(new BitmapDrawable(imageView.getContext().getResources(), bitmap));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("SquareConvertUtil", "bindHighTagView background resource is null, url = " + this.f297738f + ".background_icon_url", null);
        }
        return oh5.f0.f319900a;
    }
}
