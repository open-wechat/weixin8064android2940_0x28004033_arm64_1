package y62;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class l6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f431168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f431169e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(ImageView imageView, Bitmap bitmap) {
        super(0);
        this.f431168d = imageView;
        this.f431169e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f431168d;
        imageView.setColorFilter((ColorFilter) null);
        imageView.setImageDrawable(null);
        imageView.setImageBitmap(this.f431169e);
        return oh5.f0.f319900a;
    }
}
