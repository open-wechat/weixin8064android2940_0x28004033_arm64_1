package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.wxmm.v2helper;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class l7 {
    public static final void a(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaUtils", "clearExif path:%s", path);
            x8.c(path);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaUtils", "clearExif error:%s", e16.getMessage());
        } catch (IllegalArgumentException e17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaUtils", "clearExif error:%s", e17.getMessage());
        }
    }

    public static final String b(String originalPath) {
        kotlin.jvm.internal.o.g(originalPath, "originalPath");
        String strL = vj0.b.L();
        String strI = com.tencent.mm.vfs.w6.i(strL + "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG, true);
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(strL);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        return (!x8.K0(strI) && com.tencent.mm.vfs.w6.d(originalPath, strI, false) > 0) ? strI : originalPath;
    }

    public static final String c(String srcPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        return d(srcPath, -1, -1, 70);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String d(java.lang.String r17, int r18, int r19, int r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.media.l7.d(java.lang.String, int, int, int):java.lang.String");
    }

    public static final String e(String srcPath, boolean z16) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        int orientationInDegree = Exif.fromFile(srcPath).getOrientationInDegree();
        if (orientationInDegree == 0) {
            return srcPath;
        }
        int i16 = orientationInDegree % v2helper.VOIP_ENC_HEIGHT_LV1;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            Bitmap bitmapD = com.tencent.mm.graphics.e.d(srcPath, options);
            if (bitmapD == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaUtils", "rotate image, get null bmp", null);
                return srcPath;
            }
            Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapD, i16);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(vj0.b.L());
            sb6.append("microMsg.tmp.");
            sb6.append(System.currentTimeMillis());
            sb6.append(qd.a.d(options) ? ResourcesUtils.JPG : ".png");
            String string = sb6.toString();
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmapS0, z16 ? 97 : 80, qd.a.d(options) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, string, true);
                if (qd.a.d(options)) {
                    u31.d.b(srcPath, string);
                }
                return string;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaUtils", "rotate image, exception occurred when saving | %s", e16);
                com.tencent.mm.vfs.w6.h(string);
                return srcPath;
            }
        } catch (NullPointerException | OutOfMemoryError unused) {
            return srcPath;
        }
    }

    public static final boolean f(List imageFiles) {
        kotlin.jvm.internal.o.g(imageFiles, "imageFiles");
        if (x8.L0(imageFiles)) {
            return false;
        }
        Iterator it = imageFiles.iterator();
        while (it.hasNext()) {
            if (Exif.fromFile((String) it.next()).getOrientationInDegree() != 0) {
                return true;
            }
        }
        return false;
    }
}
