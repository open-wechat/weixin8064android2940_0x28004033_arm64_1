package k21;

import android.content.Context;
import android.graphics.Bitmap;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class a0 implements wt0.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f285752d;

    public a0(Context context) {
        this.f285752d = context;
    }

    @Override // wt0.r
    public Bitmap c(Bitmap bitmap) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        Bitmap bitmapP0 = com.tencent.mm.sdk.platformtools.x.p0(bitmap, false, is4.a.b(this.f285752d, 3) * 1.0f, false, null);
        kotlin.jvm.internal.o.f(bitmapP0, "getRoundedCornerBitmap(...)");
        return bitmapP0;
    }

    @Override // wt0.i0
    public String key() {
        return "appbrand_custom_game_loading_age";
    }
}
