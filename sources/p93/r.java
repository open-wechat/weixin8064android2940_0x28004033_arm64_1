package p93;

import android.graphics.Bitmap;
import android.widget.ImageView;
import oh5.f0;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f325872d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f325873e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ImageView imageView, Bitmap bitmap) {
        super(0);
        this.f325872d = imageView;
        this.f325873e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f325873e;
        float width = bitmap.getWidth() / bitmap.getHeight();
        ImageView imageView = this.f325872d;
        imageView.setScaleType(width > ((float) imageView.getWidth()) / ((float) imageView.getHeight()) ? ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP);
        return f0.f319900a;
    }
}
