package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* loaded from: classes6.dex */
public class k5 implements l5 {
    public k5(i5 i5Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.l5
    public j5 a(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, int i16, int i17, int i18) {
        f51.d dVar = f51.g.f225965d;
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = lVar.getFileSystem();
        String str2 = null;
        if (fileSystem == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressImage.javayhu", "compressImage fail:fileSystem is null", null);
            return new j5(false, "fail:runtime fileSystem is null", f51.f.f225949d);
        }
        com.tencent.mm.vfs.r6 absoluteFile = lVar.getFileSystem().getAbsoluteFile(str);
        if (absoluteFile == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiCompressImage.javayhu", "compressImage fail:file doesn't exist", null);
            return new j5(false, "fail:file doesn't exist", f51.g.f225962a);
        }
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                Bitmap bitmapKb = w1.a().kb(absoluteFile.o(), options);
                if (bitmapKb == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCompressImage.javayhu", "compressImage fail:decode image fail", null);
                    return new j5(false, "fail:decode image fail", f51.g.f225963b);
                }
                Bitmap bitmapC = h5.C(bitmapKb, i17, i18);
                String str3 = qd.a.d(options) ? "jpg" : "png";
                String str4 = vj0.b.L() + "microMsg.tmp." + System.currentTimeMillis() + "." + str3;
                try {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapC, i16, qd.a.d(options) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, str4, true);
                    if (qd.a.d(options)) {
                        u31.d.b(absoluteFile.o(), str4);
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
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCompressImage.javayhu", "compressImage fail:compress image exception", e);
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
