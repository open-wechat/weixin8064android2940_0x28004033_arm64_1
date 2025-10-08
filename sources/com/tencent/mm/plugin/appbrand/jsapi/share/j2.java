package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager;
import com.tencent.mm.plugin.appbrand.page.m5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.r6;
import java.io.IOException;

/* loaded from: classes8.dex */
public abstract class j2 {
    public static StringBuilder a(String str, int i16) {
        int iT3 = ((s11.e) bv4.n0.c(s11.e.class)).t3(str);
        StringBuilder sb6 = new StringBuilder("1_");
        sb6.append(str);
        sb6.append("_");
        sb6.append(com.tencent.mm.sdk.platformtools.z2.a(rj.v.a(iT3)));
        sb6.append("_");
        sb6.append(x8.i1());
        sb6.append("_");
        sb6.append(i16);
        return sb6;
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        return str.startsWith("file://") ? str.replace("file://", "") : str.startsWith("delayLoadFile://") ? str.replace("delayLoadFile://", "") : str;
    }

    public static void c(p5 p5Var, String str, Bitmap bitmap) {
        if (bitmap == null) {
            if (bitmap != null) {
                return;
            } else {
                return;
            }
        }
        try {
            try {
                if (!bitmap.isRecycled()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, str, true);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareHelper", "saveFile(appId : %s, pageView : %s, saveFileCost : %sms)", p5Var.getAppId(), Integer.valueOf(p5Var.hashCode()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    Bundle bundle = new Bundle();
                    bundle.putString("delay_load_img_path", "file://".concat(str));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareHelper", "notifyToRefreshImg(cost : %s)", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    bundle.putInt("action", 2);
                    com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, e.class, null);
                }
                if (bitmap != null || bitmap.isRecycled()) {
                    return;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareHelper", "bitmap recycle %s", bitmap);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ShareHelper", "save temp bitmap to file failed, . exception : %s", e16);
                if (bitmap.isRecycled()) {
                    return;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareHelper", "bitmap recycle %s", bitmap);
                }
            }
        } catch (Throwable th6) {
            if (!bitmap.isRecycled()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareHelper", "bitmap recycle %s", bitmap);
                bitmap.recycle();
            }
            throw th6;
        }
        bitmap.recycle();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(33:96|(1:98)(1:99)|(2:170|100)|(2:168|101)|105|(1:107)(1:108)|174|109|172|110|114|(1:116)(1:117)|(2:166|118)|(2:162|119)|123|(1:125)(1:126)|176|127|128|(1:131)(1:132)|178|133|(2:160|134)|138|(1:140)(1:141)|164|142|(1:144)|147|(1:149)(1:150)|(1:153)|154|155) */
    /* JADX WARN: Can't wrap try/catch for region: R(36:96|(1:98)(1:99)|170|100|168|101|105|(1:107)(1:108)|174|109|172|110|114|(1:116)(1:117)|166|118|(2:162|119)|123|(1:125)(1:126)|176|127|128|(1:131)(1:132)|178|133|(2:160|134)|138|(1:140)(1:141)|164|142|(1:144)|147|(1:149)(1:150)|(1:153)|154|155) */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x003b, code lost:
    
        r6 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x003c, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareHelper", "encode current page path error!", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x006a, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareHelper", "encode thumb Icon url error!", null);
        r22 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0080, code lost:
    
        r6 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x00a1, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareHelper", "encode messageExtraData error!", null);
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x009c A[Catch: UnsupportedEncodingException -> 0x00a1, TRY_LEAVE, TryCatch #2 {UnsupportedEncodingException -> 0x00a1, blocks: (B:142:0x0092, B:144:0x009c), top: B:164:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(java.lang.String r28, int r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, int r37, java.lang.String r38, java.lang.String r39, int r40, java.lang.String r41, int r42, int r43, java.lang.String r44) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.share.j2.d(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, int, java.lang.String, int, int, java.lang.String):void");
    }

    public static String e(com.tencent.luggage.sdk.jsapi.component.b bVar, String str, boolean z16) {
        if (bVar == null) {
            return null;
        }
        String appId = bVar.getAppId();
        if (x8.K0(str)) {
            if (!z16) {
                return null;
            }
            bVar.p(new com.tencent.luggage.sdk.jsapi.component.j(bVar));
            if (bVar.getFileSystem() == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareHelper", "tryToGetLocalFilePath NULL fs with appId(%s)", bVar.getAppId());
                return null;
            }
            r6 r6VarAllocTempFile = bVar.getFileSystem().allocTempFile("share_" + System.nanoTime());
            if (r6VarAllocTempFile == null) {
                return null;
            }
            String strO = r6VarAllocTempFile.o();
            if (bVar.P0(jd.g.class) != null) {
                c(bVar, strO, bVar.Z0());
                return strO;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("action", 1);
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, e.class, null);
            bVar.U1().a(f65.d.f226144c, new i2(bVar, strO));
            return "delayLoadFile://" + strO;
        }
        if (str.startsWith("wxfile://")) {
            r6 absoluteFile = bVar.getFileSystem().getAbsoluteFile(str);
            if (absoluteFile == null || !absoluteFile.m()) {
                return null;
            }
            return "file://" + absoluteFile.o();
        }
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            String strGenMediaFilePath = AppBrandLocalMediaObjectManager.genMediaFilePath(appId, "share_" + System.nanoTime());
            Bitmap bitmapB = m5.b(bVar.T1(), str);
            if (bitmapB != null && !bitmapB.isRecycled()) {
                try {
                    try {
                        com.tencent.mm.sdk.platformtools.x.z0(bitmapB, 100, Bitmap.CompressFormat.PNG, strGenMediaFilePath, true);
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ShareHelper", "save temp bitmap to file failed, . exception : %s", e16);
                        if (!bitmapB.isRecycled()) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareHelper", "bitmap recycle %s", bitmapB);
                        }
                    }
                    if (!bitmapB.isRecycled()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareHelper", "bitmap recycle %s", bitmapB);
                        bitmapB.recycle();
                    }
                    return "file://" + strGenMediaFilePath;
                } catch (Throwable th6) {
                    if (!bitmapB.isRecycled()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareHelper", "bitmap recycle %s", bitmapB);
                        bitmapB.recycle();
                    }
                    throw th6;
                }
            }
        }
        return null;
    }
}
