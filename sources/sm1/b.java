package sm1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public final class b implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f357323a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f357324b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f357325c;

    public b(Bitmap bitmap, String str, Context context, ImageView imageView) {
        this.f357323a = bitmap;
        this.f357324b = context;
        this.f357325c = imageView;
    }

    public void a(int i16) {
        Bitmap bitmap = this.f357323a;
        x8.e0(xj0.a.a(bitmap));
        Context context = this.f357324b;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
        ColorDrawable colorDrawable = new ColorDrawable(is4.a.d(context, R.color.UN_BW_0_Alpha_0_1));
        int i17 = i16 & 16777215;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{(-16777216) | i17, i17 | 436207616});
        gradientDrawable.setGradientType(0);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, gradientDrawable, colorDrawable});
        ImageView imageView = this.f357325c;
        if (imageView != null) {
            imageView.setImageDrawable(layerDrawable);
        }
    }
}
