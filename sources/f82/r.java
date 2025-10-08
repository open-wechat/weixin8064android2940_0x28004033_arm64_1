package f82;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class r implements d15.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f227301a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Rect f227302b;

    public r(View view, Rect rect) {
        this.f227301a = view;
        this.f227302b = rect;
    }

    @Override // d15.i
    public View b(Context context, FrameLayout parent, d15.v performer) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(performer, "performer");
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Bitmap bitmapB = d15.x.b(this.f227301a);
        imageView.setImageBitmap(bitmapB);
        performer.f("key_enter_bitmap", bitmapB);
        imageView.setOnClickListener(p.f227299d);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setAlpha(0.0f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView2.setImageBitmap(bitmapB);
        imageView2.setOnClickListener(q.f227300d);
        Rect rect = this.f227302b;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect.width(), rect.height());
        layoutParams.gravity = 17;
        frameLayout.addView(imageView2, layoutParams);
        parent.addView(frameLayout, new ViewGroup.LayoutParams(g82.a.f236749b, g82.a.f236750c));
        return imageView;
    }
}
