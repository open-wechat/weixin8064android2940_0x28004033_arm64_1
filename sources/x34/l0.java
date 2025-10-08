package x34;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public static final l0 f419878a = new l0();

    public final boolean a(Bitmap bmp, String src, String destPath) throws IOException {
        kotlin.jvm.internal.o.g(bmp, "bmp");
        kotlin.jvm.internal.o.g(src, "src");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        String strConcat = destPath.concat("_temp");
        boolean z16 = false;
        boolean zZ0 = com.tencent.mm.sdk.platformtools.x.z0(bmp, 100, Bitmap.CompressFormat.JPEG, strConcat, false);
        if (!zZ0) {
            return zZ0;
        }
        try {
            boolean z17 = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).ya(strConcat, destPath, 0) == 0;
            m2.j("MicroMsg.TaskBarLogic", "nativePic2Wxam ret:%b", Boolean.valueOf(z17));
            z16 = z17;
        } catch (OutOfMemoryError unused) {
            m2.s("MicroMsg.TaskBarLogic", "convertBmp2Wxam bmp OutOfMemoryError!", null);
        }
        w6.h(strConcat);
        return z16;
    }

    public final String b(String path, wu0.g imageLoaderOptions) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(imageLoaderOptions, "imageLoaderOptions");
        if (imageLoaderOptions.f417327v) {
            path = path + "round" + imageLoaderOptions.f417328w;
        }
        String str = imageLoaderOptions.f417325t;
        if (!x8.K0(str)) {
            path = path + str;
        }
        return path + "size" + imageLoaderOptions.f417314i + imageLoaderOptions.f417315j;
    }

    public final String c(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        StringBuilder sb6 = new StringBuilder();
        String str = m0.f419879a;
        sb6.append(m0.f419880b);
        sb6.append(id6);
        return sb6.toString();
    }
}
