package bv0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.io.IOException;
import vu0.c;

/* loaded from: classes10.dex */
public abstract class a {
    public static Bitmap a(c cVar, String str, int i16, int i17) {
        try {
            return (i16 <= 0 || i17 <= 0) ? x.a0(0, str, null, null, true, 0.0f, 0, 0) : x.a0(0, str, null, null, true, 0.0f, i16, i17);
        } catch (IOException e16) {
            m2.e("MicroMsg.imageloader.ImageLoaderUtils", "get bitmap from assert failed. :%s", e16.toString());
            return null;
        }
    }
}
