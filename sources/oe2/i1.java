package oe2;

import android.graphics.Bitmap;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes10.dex */
public final class i1 extends j0 {
    @Override // oe2.j0, jj0.i
    public rj0.g a(mj0.n targetView, fj0.h reaper, tj0.f input) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        kotlin.jvm.internal.o.g(input, "input");
        rj0.g gVarA = super.a(targetView, reaper, input);
        Bitmap bitmap = (Bitmap) gVarA.f346459a;
        if (bitmap == null || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return gVarA;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlinx.coroutines.l.f(null, new h1(h0Var, bitmap, targetView, null), 1, null);
        return new rj0.g(h0Var.f292782d);
    }
}
