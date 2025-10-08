package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.appbrand.appcache.u9;
import com.tencent.mm.plugin.appbrand.t8;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class m5 implements l5 {
    public m5(i5 i5Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.l5
    public j5 a(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, int i16, int i17, int i18) {
        f51.d dVar = f51.g.f225965d;
        f51.d dVar2 = f51.f.f225949d;
        String str2 = null;
        if (lVar == null || !(lVar instanceof t8)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressImage.javayhu", "compressImage fail:not in service context", null);
            return new j5(false, "fail:internal error invalid js component", dVar2);
        }
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = lVar.getFileSystem();
        if (fileSystem == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressImage.javayhu", "compressImage fail:runtime fileSystem is null", null);
            return new j5(false, "fail:runtime fileSystem is null", dVar2);
        }
        InputStream inputStreamQ = u9.q(((t8) lVar).getRuntime(), str);
        if (inputStreamQ == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressImage.javayhu", "compressImage fail:file doesn't exist", null);
            return new j5(false, "fail:file doesn't exist", f51.g.f225962a);
        }
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                Bitmap bitmapO9 = w1.a().O9(inputStreamQ, null, options);
                if (bitmapO9 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCompressImage.javayhu", "compressImage fail:decode image fail", null);
                    return new j5(false, "fail:decode image fail", f51.g.f225963b);
                }
                Bitmap bitmapC = h5.C(bitmapO9, i17, i18);
                String str3 = qd.a.d(options) ? "jpg" : "png";
                String str4 = vj0.b.L() + "microMsg.tmp." + System.currentTimeMillis() + "." + str3;
                try {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapC, i16, qd.a.d(options) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, str4, true);
                    if (qd.a.d(options)) {
                        u31.d.a(inputStreamQ, str4);
                    }
                    zc1.e0 e0Var = new zc1.e0();
                    if (fileSystem.createTempFileFrom(new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str4)), str3, false, e0Var) != com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressImage.javayhu", "compressImage fail:create tmp file fail", null);
                        return new j5(false, "fail:create tmp file fail", f51.g.f225964c);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCompressImage.javayhu", "compressImage ok, dstPath:%s, tmpPath:%s", str4, e0Var.f443487a);
                    return new j5(true, (String) e0Var.f443487a, f51.f.f225946a);
                } catch (Exception e16) {
                    e = e16;
                    str2 = str4;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCompressImage.javayhu", "compressImage fail:compress image exception:%s", e);
                    com.tencent.mm.vfs.w6.h(str2);
                    return new j5(false, "fail:compress image exception", dVar);
                }
            } catch (NullPointerException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCompressImage.javayhu", "compressImage fail:compress image NPE", e17);
                return new j5(false, "fail:compress image NPE", dVar);
            } catch (OutOfMemoryError e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCompressImage.javayhu", "compressImage fail:compress image OOM", e18);
                return new j5(false, "fail:compress image OOM", f51.f.f225960o);
            }
        } catch (Exception e19) {
            e = e19;
        }
    }
}
