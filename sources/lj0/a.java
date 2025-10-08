package lj0;

import android.graphics.Bitmap;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import fj0.h;
import ij0.i;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.o;
import mj0.n;
import rj0.g;
import tj0.f;

/* loaded from: classes10.dex */
public class a extends c {
    @Override // jj0.i
    public g a(n targetView, h reaper, f input) throws IOException {
        Bitmap bitmapS0;
        int i16;
        o.g(targetView, "targetView");
        o.g(reaper, "reaper");
        o.g(input, "input");
        InputStream inputStreamB = input.b();
        ah0.c cVar = new ah0.c("InputStreamBitmapProducer");
        if (inputStreamB != null) {
            i iVar = reaper.f229626b;
            int i17 = iVar.f270489e;
            bitmapS0 = (i17 <= 0 || (i16 = iVar.f270490f) <= 0) ? x.c0(inputStreamB) : x.L(inputStreamB, 0.0f, i16, i17, false);
        } else {
            bitmapS0 = null;
        }
        if (inputStreamB != null) {
            inputStreamB.reset();
            int orientationInDegree = Exif.fromStream(inputStreamB).getOrientationInDegree();
            m2.j("MicroMsg.Loader.InputStreamBitmapProducer", "read exif rotate degree %d", Integer.valueOf(orientationInDegree));
            bitmapS0 = x.s0(bitmapS0, orientationInDegree * 1.0f);
        }
        cVar.a();
        m2.j("MicroMsg.Loader.InputStreamBitmapProducer", "InputStreamBitmapProducer decode bitmap done " + bitmapS0 + " from input " + input, null);
        return new g(bitmapS0);
    }
}
