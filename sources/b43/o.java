package b43;

import android.graphics.Bitmap;
import com.tencent.mm.appbrand.commonjni.BitmapUtilsJni;
import com.tencent.mm.appbrand.commonjni.CheckBitmapIsBlankResultDetails;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f11890a = new o();

    public final boolean a(Bitmap bitmap) throws IOException {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        CheckBitmapIsBlankResultDetails checkBitmapIsBlankResultDetails = new CheckBitmapIsBlankResultDetails();
        int iNativeCheckBitmapIsBlank = BitmapUtilsJni.nativeCheckBitmapIsBlank(bitmap, 0.95f, checkBitmapIsBlankResultDetails);
        if (iNativeCheckBitmapIsBlank != 1) {
            if (iNativeCheckBitmapIsBlank == 2) {
                return false;
            }
            throw new IOException("BitmapUtilsJni check failed:" + iNativeCheckBitmapIsBlank);
        }
        int i16 = (checkBitmapIsBlankResultDetails.majorColor >> 24) & 255;
        m2.j("MicroMsg.MBBitmapUtil", "hy: pure color, alpha is " + i16, null);
        return i16 == 0;
    }
}
