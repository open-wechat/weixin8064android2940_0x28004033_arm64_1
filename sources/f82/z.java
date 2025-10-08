package f82;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class z implements d15.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f227320a;

    public z(Bitmap bitmap) {
        this.f227320a = bitmap;
    }

    @Override // d15.i
    public View b(Context context, FrameLayout parent, d15.v performer) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(performer, "performer");
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Bitmap bitmap = this.f227320a;
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
        }
        return imageView;
    }
}
