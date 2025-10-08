package wx3;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.TextureView;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVExporter;
import mx3.t0;

/* loaded from: classes4.dex */
public class v {

    /* renamed from: a */
    public u f418037a;

    /* renamed from: b */
    public final int f418038b;

    /* renamed from: c */
    public final int f418039c;

    public v() {
        int i16;
        this.f418038b = TAVExporter.VIDEO_EXPORT_WIDTH;
        this.f418039c = 1280;
        try {
            int[] iArrC = ka.c(a3.f181960a);
            int i17 = iArrC[0];
            if (i17 <= 0 || (i16 = iArrC[1]) <= 0) {
                return;
            }
            int iMin = Math.min(i17, i16);
            this.f418038b = iMin;
            int iMax = Math.max(iArrC[0], iArrC[1]);
            this.f418039c = iMax;
            m2.j("SphereImageView.SphereImageLoader", "screen.w=" + iMin + ", screen.h=" + iMax, null);
        } catch (Exception e16) {
            m2.e("SphereImageView.SphereImageLoader", "init exp=" + e16.toString(), null);
        }
    }

    public static String a(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getShotImgPath", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
        String strL = t0.l("sphere_shot_" + str, str2);
        SnsMethodCalculate.markEndTimeMs("getShotImgPath", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
        return strL;
    }

    public static Bitmap b(String str, String str2) {
        Bitmap bitmap;
        String strA;
        SnsMethodCalculate.markStartTimeMs("getSphereImageViewFrameShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
        if (TextUtils.isEmpty(str)) {
            m2.e("SphereImageView.SphereImageLoader", "getSphereImageViewFrameShot, imageUrl is empty, scene=" + str2, null);
            SnsMethodCalculate.markEndTimeMs("getSphereImageViewFrameShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            return null;
        }
        try {
            strA = a(str2, str);
        } catch (Exception e16) {
            bitmap = null;
            m2.e("SphereImageView.SphereImageLoader", "getSphereImageViewFrameShot, exp:" + e16.toString() + ", scene=" + str2, null);
        } catch (OutOfMemoryError e17) {
            m2.e("SphereImageView.SphereImageLoader", "getSphereImageViewFrameShot, OOM:" + e17.toString() + ", scene=" + str2, null);
        }
        if (TextUtils.isEmpty(strA) || !w6.k(strA)) {
            m2.e("SphereImageView.SphereImageLoader", "getSphereImageViewFrameShot, file not exists, scene=" + str2 + ", path=" + strA, null);
            bitmap = null;
            SnsMethodCalculate.markEndTimeMs("getSphereImageViewFrameShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            return bitmap;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmapC = com.tencent.mm.graphics.e.c(strA);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        int width = bitmapC == null ? 0 : bitmapC.getWidth();
        int height = bitmapC == null ? 0 : bitmapC.getHeight();
        StringBuilder sb6 = new StringBuilder("getSphereImageViewFrameShot, timeCost=");
        sb6.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb6.append(", bmp==null?");
        sb6.append(bitmapC == null);
        sb6.append(", w=");
        sb6.append(width);
        sb6.append(", h=");
        sb6.append(height);
        sb6.append(", path=");
        sb6.append(strA);
        m2.j("SphereImageView.SphereImageLoader", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("getSphereImageViewFrameShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
        return bitmapC;
    }

    public static boolean c(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("hasSphereImageViewFrameShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
        if (TextUtils.isEmpty(str)) {
            m2.e("SphereImageView.SphereImageLoader", "hasSphereImageViewFrameShot, imageUrl is empty, scene=" + str2, null);
            SnsMethodCalculate.markEndTimeMs("hasSphereImageViewFrameShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            return false;
        }
        try {
            String strA = a(str2, str);
            boolean z16 = !TextUtils.isEmpty(strA) && w6.k(strA);
            m2.j("SphereImageView.SphereImageLoader", "hasSphereImageViewFrameShot, ret=" + z16 + ", scene=" + str2, null);
            SnsMethodCalculate.markEndTimeMs("hasSphereImageViewFrameShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            return z16;
        } catch (Exception e16) {
            m2.e("SphereImageView.SphereImageLoader", "hasSphereImageViewFrameShot, exp:" + e16.toString() + ", scene=" + str2, null);
            SnsMethodCalculate.markEndTimeMs("hasSphereImageViewFrameShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            return false;
        }
    }

    public static boolean d(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("isValidSphereImageViewShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
        if (bitmap == null || bitmap.getWidth() < 20 || bitmap.getHeight() < 20) {
            SnsMethodCalculate.markEndTimeMs("isValidSphereImageViewShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            return false;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int pixel = 0;
        for (int i16 = 0; i16 < 10; i16++) {
            for (int i17 = 0; i17 < 10; i17++) {
                pixel += bitmap.getPixel(i16, i17) & 16777215;
            }
        }
        if (pixel != 0) {
            SnsMethodCalculate.markEndTimeMs("isValidSphereImageViewShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            return true;
        }
        int i18 = width - 10;
        for (int i19 = i18; i19 < width; i19++) {
            for (int i26 = 0; i26 < 10; i26++) {
                pixel += bitmap.getPixel(i19, i26) & 16777215;
            }
        }
        if (pixel != 0) {
            SnsMethodCalculate.markEndTimeMs("isValidSphereImageViewShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            return true;
        }
        for (int i27 = 0; i27 < 10; i27++) {
            for (int i28 = height - 10; i28 < height; i28++) {
                pixel += bitmap.getPixel(i27, i28) & 16777215;
            }
        }
        if (pixel != 0) {
            SnsMethodCalculate.markEndTimeMs("isValidSphereImageViewShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            return true;
        }
        while (i18 < width) {
            for (int i29 = height - 10; i29 < height; i29++) {
                pixel += bitmap.getPixel(i18, i29) & 16777215;
            }
            i18++;
        }
        if (pixel != 0) {
            SnsMethodCalculate.markEndTimeMs("isValidSphereImageViewShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            return true;
        }
        int i36 = width / 2;
        int i37 = height / 2;
        for (int i38 = i36 - 5; i38 < i36 + 5; i38++) {
            for (int i39 = i37 - 5; i39 < i37 + 5; i39++) {
                pixel += bitmap.getPixel(i38, i39) & 16777215;
            }
        }
        if (pixel != 0) {
            SnsMethodCalculate.markEndTimeMs("isValidSphereImageViewShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isValidSphereImageViewShot", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
        return false;
    }

    public static void f(TextureView textureView, String str, String str2) {
        long jCurrentTimeMillis;
        Bitmap bitmap;
        SnsMethodCalculate.markStartTimeMs("saveSphereImageViewShootAsyn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
            bitmap = textureView.getBitmap();
        } catch (Throwable th6) {
            m2.e("SphereImageView.SphereImageLoader", "saveSphereImageViewShootAsyn, exp=" + th6.toString(), null);
        }
        if (bitmap != null && bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && !TextUtils.isEmpty(str)) {
            new s(bitmap, str, str2).execute(new Void[0]);
            m2.j("SphereImageView.SphereImageLoader", "saveSphereImageViewShootAsyn, timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            SnsMethodCalculate.markEndTimeMs("saveSphereImageViewShootAsyn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            return;
        }
        m2.e("SphereImageView.SphereImageLoader", "saveSphereImageViewShootAsyn, params err", null);
        SnsMethodCalculate.markEndTimeMs("saveSphereImageViewShootAsyn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(java.lang.String r14, int r15, int r16, java.lang.String r17) {
        /*
            r13 = this;
            r7 = r14
            r4 = r15
            r5 = r16
            java.lang.String r8 = "loadImage"
            java.lang.String r9 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r9)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "loadImage, view.w="
            r0.<init>(r1)
            r0.append(r15)
            java.lang.String r1 = ", view.h="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = ", scene="
            r0.append(r1)
            r6 = r17
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "SphereImageView.SphereImageLoader"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            if (r4 == 0) goto Lcb
            if (r5 != 0) goto L39
            goto Lcb
        L39:
            r10 = r13
            wx3.u r0 = r10.f418037a
            if (r0 == 0) goto L41
            r0.b(r14)
        L41:
            java.lang.String r3 = "getImgCacheFilePath"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r9)
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            if (r0 == 0) goto L51
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r9)
            r0 = r2
            goto L82
        L51:
            java.lang.String r0 = "adId"
            java.lang.String r0 = mx3.t0.l(r0, r14)     // Catch: java.lang.Exception -> L67
            boolean r11 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L67
            if (r11 != 0) goto L7d
            boolean r11 = com.tencent.mm.vfs.w6.k(r0)     // Catch: java.lang.Exception -> L67
            if (r11 == 0) goto L7d
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r9)
            goto L82
        L67:
            r0 = move-exception
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "getImgCacheFilePath, exp:"
            r11.<init>(r12)
            java.lang.String r0 = r0.toString()
            r11.append(r0)
            java.lang.String r0 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r2)
        L7d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r9)
            java.lang.String r0 = ""
        L82:
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 != 0) goto Lae
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r11 = "hit disk cache, path="
            r3.<init>(r11)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
            wx3.r r11 = new wx3.r
            r1 = r11
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r11.execute(r0)
            goto Lc7
        Lae:
            java.lang.String r0 = "no cache, download"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            wx3.q r0 = new wx3.q
            r1 = r0
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r1.<init>(r2, r3, r4, r5, r6)
            r1 = 0
            r2 = 133(0x85, float:1.86E-43)
            mx3.t0.c(r14, r1, r2, r1, r0)
        Lc7:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r9)
            return
        Lcb:
            r10 = r13
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wx3.v.e(java.lang.String, int, int, java.lang.String):void");
    }
}
