package p93;

import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.widget.ImageView;
import oh5.f0;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f325870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f325871e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Bitmap bitmap, ImageView imageView) {
        super(0);
        this.f325870d = bitmap;
        this.f325871e = imageView;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f325870d;
        float width = bitmap.getWidth() / bitmap.getHeight();
        ImageView imageView = this.f325871e;
        boolean z16 = width > ((float) imageView.getWidth()) / ((float) imageView.getHeight());
        imageView.setScaleType(z16 ? ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP);
        imageView.setBackground(z16 ? new ColorDrawable(-16777216) : null);
        return f0.f319900a;
    }
}
