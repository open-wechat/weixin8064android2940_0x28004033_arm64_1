package wp4;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.io.IOException;

/* loaded from: classes4.dex */
public abstract class g {
    public static void a(Bitmap bitmap, int i16, Bitmap.CompressFormat compressFormat, String str, boolean z16) {
        if (str == null || str.length() <= 0) {
            throw new IOException("saveBitmapToImage pathName null or nil");
        }
        try {
            try {
                x.k0(str, new f(bitmap, compressFormat, i16));
            } catch (Exception e16) {
                m2.n("MicroMsg.VideoUtil", e16, "", new Object[0]);
                if (!z16) {
                    return;
                } else {
                    m2.j("MicroMsg.VideoUtil", "recycle bitmap:%s", bitmap.toString());
                }
            }
            if (z16) {
                m2.j("MicroMsg.VideoUtil", "recycle bitmap:%s", bitmap.toString());
                bitmap.recycle();
            }
        } catch (Throwable th6) {
            if (z16) {
                m2.j("MicroMsg.VideoUtil", "recycle bitmap:%s", bitmap.toString());
                bitmap.recycle();
            }
            throw th6;
        }
    }
}
