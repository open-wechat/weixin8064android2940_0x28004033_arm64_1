package p93;

import android.graphics.Bitmap;
import android.widget.ImageView;
import oh5.f0;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f325875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f325876e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Bitmap bitmap, ImageView imageView) {
        super(0);
        this.f325875d = bitmap;
        this.f325876e = imageView;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f325875d != null) {
            float width = r0.getWidth() / r0.getHeight();
            ImageView imageView = this.f325876e;
            imageView.setScaleType(width > ((float) imageView.getWidth()) / ((float) imageView.getHeight()) ? ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP);
        }
        return f0.f319900a;
    }
}
