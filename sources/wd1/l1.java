package wd1;

import android.graphics.Bitmap;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public final class l1 implements wt0.r {

    /* renamed from: d */
    public final /* synthetic */ m1 f390684d;

    public l1(m1 m1Var) {
        this.f390684d = m1Var;
    }

    @Override // wt0.r
    public Bitmap c(Bitmap bitmap) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        Bitmap bitmapP0 = com.tencent.mm.sdk.platformtools.x.p0(bitmap, false, is4.a.b(this.f390684d.f390724d.getContext(), 4) * 1.0f, false, null);
        kotlin.jvm.internal.o.f(bitmapP0, "getRoundedCornerBitmap(...)");
        return bitmapP0;
    }

    @Override // wt0.i0
    public String key() {
        return "appbrand_user_avatar";
    }
}
