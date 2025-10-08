package com.tencent.mm.plugin.appbrand.jsapi;

import android.graphics.Bitmap;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;

/* loaded from: classes4.dex */
public abstract class gf {
    public static final String a(String videoPath, String str) {
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        if (!(str == null || str.length() == 0)) {
            return str;
        }
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(videoPath.concat(ResourcesUtils.JPG));
        try {
            ((e50.i) ((f50.l) bv4.n0.c(f50.l.class))).getClass();
            Bitmap bitmapP = s63.d.p(videoPath);
            if (bitmapP != null) {
                com.tencent.mm.sdk.platformtools.x.z0(bitmapP, 100, Bitmap.CompressFormat.PNG, r6Var.o(), true);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.SendVideoCommons", "createThumbFile, fail since " + e16, null);
            r6Var = null;
        }
        if (r6Var != null) {
            return r6Var.o();
        }
        return null;
    }

    public static final int b(String videoPath) {
        int iW1;
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        try {
            fo.d dVar = new fo.d();
            dVar.setDataSource(videoPath);
            long jU = com.tencent.mm.sdk.platformtools.x8.U(dVar.extractMetadata(9), 0L);
            dVar.release();
            iW1 = com.tencent.mm.sdk.platformtools.x8.W1(jU);
        } catch (Exception unused) {
            iW1 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.SendVideoCommons", "parseVideoDurationS, duration: " + iW1, null);
        return iW1;
    }
}
