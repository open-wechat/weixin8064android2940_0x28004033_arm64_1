package jk2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f280580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Drawable f280581e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(ImageView imageView, Drawable drawable) {
        super(2);
        this.f280580d = imageView;
        this.f280581e = drawable;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj2;
        kotlin.jvm.internal.o.g((String) obj, "<anonymous parameter 0>");
        ImageView imageView = this.f280580d;
        if (bitmap != null) {
            imageView.setAlpha(0.8f);
            imageView.setImageDrawable(new BitmapDrawable(imageView.getResources(), bitmap));
        } else {
            imageView.setAlpha(1.0f);
            imageView.setImageDrawable(this.f280581e);
        }
        return oh5.f0.f319900a;
    }
}
