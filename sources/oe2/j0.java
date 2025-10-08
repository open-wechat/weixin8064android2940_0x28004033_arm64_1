package oe2;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes10.dex */
public class j0 extends lj0.c {
    @Override // jj0.i
    public rj0.g a(mj0.n targetView, fj0.h reaper, tj0.f input) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        kotlin.jvm.internal.o.g(input, "input");
        ah0.c cVar = new ah0.c("FinderBitmapProducer");
        InputStream inputStreamB = input.b();
        Bitmap bitmapA = null;
        if (inputStreamB != null) {
            ij0.i iVar = reaper.f229626b;
            int i16 = iVar.f270489e;
            int i17 = iVar.f270490f;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Loader.InputStreamBitmapProducer", "asResource: maxW=" + i16 + ", maxH=" + i17 + ", length=" + inputStreamB.available(), null);
            ((x10.y) ((y10.q0) bv4.n0.c(y10.q0.class))).getClass();
            bitmapA = lt2.h.f300424e.a(inputStreamB, i16, i17, true, false, true);
        }
        cVar.a();
        return new rj0.g(bitmapA);
    }
}
