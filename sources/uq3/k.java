package uq3;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public int f374957a;

    /* renamed from: b, reason: collision with root package name */
    public int f374958b;

    /* renamed from: c, reason: collision with root package name */
    public Rect f374959c;

    /* renamed from: d, reason: collision with root package name */
    public Rect f374960d;

    @mx3.k1(resType = 2)
    public String dragImagUrl;

    /* renamed from: e, reason: collision with root package name */
    public Rect f374961e;

    /* renamed from: f, reason: collision with root package name */
    public Rect f374962f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f374963g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f374964h = false;

    public static Rect a(Rect rect, int i16, Point point) {
        SnsMethodCalculate.markStartTimeMs("calcRect", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        Rect rect2 = new Rect();
        rect2.left = c(rect.left, i16) + point.x;
        rect2.top = c(rect.top, i16) + point.y;
        rect2.right = c(rect.right, i16) + point.x;
        rect2.bottom = c(rect.bottom, i16) + point.y;
        SnsMethodCalculate.markEndTimeMs("calcRect", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        return rect2;
    }

    public static int c(float f16, int i16) {
        SnsMethodCalculate.markStartTimeMs("getPointsSizeFromXmlData", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        SnsMethodCalculate.markStartTimeMs("safeParseIntPxFromFloat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        int i17 = (int) ((f16 * i16) / 1280.0f);
        if (r8 - i17 > 0.001d) {
            i17++;
        }
        SnsMethodCalculate.markEndTimeMs("safeParseIntPxFromFloat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        SnsMethodCalculate.markEndTimeMs("getPointsSizeFromXmlData", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        return i17;
    }

    public static Rect d(String str) {
        SnsMethodCalculate.markStartTimeMs("parseRect", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("parseRect", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
            return null;
        }
        try {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit != null && strArrSplit.length >= 4) {
                Rect rect = new Rect();
                rect.left = Integer.parseInt(strArrSplit[0]);
                rect.top = Integer.parseInt(strArrSplit[1]);
                rect.right = Integer.parseInt(strArrSplit[2]);
                rect.bottom = Integer.parseInt(strArrSplit[3]);
                SnsMethodCalculate.markEndTimeMs("parseRect", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
                return rect;
            }
        } catch (Exception e16) {
            m2.e("AdDragInfo", "parseRect, exp=" + e16.toString() + ", data=" + str, null);
        }
        SnsMethodCalculate.markEndTimeMs("parseRect", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        return null;
    }

    public Bitmap b() {
        SnsMethodCalculate.markStartTimeMs("getBitmap", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        if (TextUtils.isEmpty(this.dragImagUrl)) {
            SnsMethodCalculate.markEndTimeMs("getBitmap", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
            return null;
        }
        Bitmap bitmap = this.f374963g;
        if (bitmap != null) {
            SnsMethodCalculate.markEndTimeMs("getBitmap", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
            return bitmap;
        }
        String strE = bv3.m.e(this.dragImagUrl);
        if (TextUtils.isEmpty(strE) || !w6.k(strE)) {
            m2.j("AdDragInfo", "no cache, try download, hash=" + hashCode() + ", isDownloading=" + this.f374964h + ", url=" + this.dragImagUrl, null);
            if (!this.f374964h) {
                this.f374964h = true;
                bv3.m.d(this.dragImagUrl, new j(this));
            }
        } else {
            m2.j("AdDragInfo", "hit local cache, hash=" + hashCode(), null);
            ((rd5.t0) rd5.t0.f344539d).g(new h(this, strE));
        }
        Bitmap bitmap2 = this.f374963g;
        SnsMethodCalculate.markEndTimeMs("getBitmap", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        return bitmap2;
    }
}
