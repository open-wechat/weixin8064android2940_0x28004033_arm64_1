package ho3;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes3.dex */
public final class e implements j {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f263781a = oh5.h.a(d.f263780d);

    @Override // ho3.j
    public int a(Object obj, int i16, int i17) {
        c request = (c) obj;
        o.g(request, "request");
        if ((i16 * i17) / ((Number) ((n) this.f263781a).getValue()).intValue() > 1.0f) {
            return (int) Math.ceil((float) Math.sqrt(r2));
        }
        return 1;
    }

    @Override // ho3.j
    public Bitmap b(Object obj, Bitmap bitmap) {
        c request = (c) obj;
        o.g(request, "request");
        if (bitmap == null || bitmap.isRecycled() || !request.f263779c) {
            return bitmap;
        }
        int iA = com.tencent.mm.sdk.platformtools.l.a(request.f263782a);
        if (iA != 90 && iA != 270) {
            return bitmap;
        }
        m2.j("MicroMsg.ScanCodeImageCompressStrategy", "onTransform needRotate: %d", Integer.valueOf(iA));
        return x.s0(bitmap, iA);
    }

    @Override // ho3.j
    public boolean c(int i16, int i17) {
        if (i16 >= 4 && i17 >= 4) {
            return true;
        }
        m2.s("MicroMsg.ScanCodeImageCompressStrategy", "isSizeValid invalid width: " + i16 + ", height: " + i17, null);
        return false;
    }

    @Override // ho3.j
    public String name() {
        return "MicroMsg.ScanCodeImageCompressStrategy";
    }
}
