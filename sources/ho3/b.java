package ho3;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements j {
    @Override // ho3.j
    public int a(Object obj, int i16, int i17) {
        a request = (a) obj;
        o.g(request, "request");
        if ((i16 * i17) / request.f263778c > 1.0f) {
            return (int) Math.ceil((float) Math.sqrt(r3));
        }
        return 1;
    }

    @Override // ho3.j
    public Bitmap b(Object obj, Bitmap bitmap) {
        a request = (a) obj;
        o.g(request, "request");
        if (bitmap == null || bitmap.isRecycled()) {
            return bitmap;
        }
        int iA = com.tencent.mm.sdk.platformtools.l.a(request.f263782a);
        if (iA != 90 && iA != 270) {
            return bitmap;
        }
        m2.j("MicroMsg.AiImageCompressStrategy", "onTransform needRotate: %d", Integer.valueOf(iA));
        return x.s0(bitmap, iA);
    }

    @Override // ho3.j
    public boolean c(int i16, int i17) {
        return true;
    }

    @Override // ho3.j
    public String name() {
        return "MicroMsg.AiImageCompressStrategy";
    }
}
