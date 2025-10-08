package s74;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f353622d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f353623e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(Bitmap bitmap, ImageView imageView) {
        super(0);
        this.f353622d = bitmap;
        this.f353623e = imageView;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView;
        Bitmap bitmap = this.f353622d;
        if (bitmap != null && !bitmap.isRecycled() && (imageView = this.f353623e) != null) {
            imageView.setImageBitmap(bitmap);
        }
        return oh5.f0.f319900a;
    }
}
