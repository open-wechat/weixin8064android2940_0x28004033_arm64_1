package t42;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class q5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f361184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f361185e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(ImageView imageView, Bitmap bitmap) {
        super(0);
        this.f361184d = imageView;
        this.f361185e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f361184d;
        float measuredHeight = imageView.getMeasuredHeight();
        Bitmap bitmap = this.f361185e;
        imageView.getLayoutParams().width = (int) ((measuredHeight / bitmap.getHeight()) * bitmap.getWidth());
        imageView.requestLayout();
        return oh5.f0.f319900a;
    }
}
