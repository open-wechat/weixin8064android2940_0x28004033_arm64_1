package bv3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public abstract class z {

    /* renamed from: a */
    public static volatile y f18361a;

    public static void a(ImageView imageView, String str, float f16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        SnsMethodCalculate.markStartTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        if (imageView != null) {
            try {
            } catch (Throwable th6) {
                m2.e("SnsAd.AdImageLoader", "setImageBitmapAsync, exp=" + th6.toString(), null);
            }
            if (TextUtils.isEmpty(str)) {
                m2.s("SnsAd.AdImageLoader", "are you sure the input param is valid?", null);
                SnsMethodCalculate.markEndTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
            } else {
                String str2 = (String) imageView.getTag(R.id.n1z);
                if (str.equals(TextUtils.isEmpty(str2) ? "" : mx3.t0.l("adId", str2))) {
                    ((rd5.t0) rd5.t0.f344539d).g(new u(imageView.getWidth(), imageView.getHeight(), str, str2, f16, z16, imageView));
                    SnsMethodCalculate.markEndTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
                } else {
                    m2.s("SnsAd.AdImageLoader", "the input file path is not same as the tag file path", null);
                    SnsMethodCalculate.markEndTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
                }
            }
        } else {
            m2.s("SnsAd.AdImageLoader", "are you sure the input param is valid?", null);
            SnsMethodCalculate.markEndTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        }
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
    }

    public static void b(qv3.c cVar, String str, float f16) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        SnsMethodCalculate.markStartTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        if (cVar != null) {
            try {
            } catch (Throwable th6) {
                m2.e("SnsAd.AdImageLoader", "setImageBitmapAsync, exp=" + th6.toString(), null);
            }
            if (TextUtils.isEmpty(str)) {
                m2.s("SnsAd.AdImageLoader", "are you sure the input param is valid?", null);
                SnsMethodCalculate.markEndTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
            } else {
                SnsMethodCalculate.markStartTimeMs("getWidth", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                float f17 = cVar.f340500d;
                SnsMethodCalculate.markEndTimeMs("getWidth", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                SnsMethodCalculate.markStartTimeMs("getHeight", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                float f18 = cVar.f340501e;
                SnsMethodCalculate.markEndTimeMs("getHeight", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                ((rd5.t0) rd5.t0.f344539d).g(new x((int) f17, (int) f18, str, f16, cVar));
                SnsMethodCalculate.markEndTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
            }
        } else {
            m2.s("SnsAd.AdImageLoader", "are you sure the input param is valid?", null);
            SnsMethodCalculate.markEndTimeMs("setImageBitmapAsync", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        }
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
    }

    public static void c(String str, ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("checkLoadImage", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        if (!str.equals((String) imageView.getTag(R.id.n1z))) {
            imageView.setImageDrawable(null);
            SnsMethodCalculate.markStartTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
            if (TextUtils.isEmpty(str)) {
                SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
            } else {
                imageView.hashCode();
                imageView.setTag(R.id.n1z, str);
                mx3.t0.a(str, false, 41, 0, new r(imageView, str));
                SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkLoadImage", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
    }

    public static void d(String str, ImageView imageView, int i16) {
        SnsMethodCalculate.markStartTimeMs("checkLoadImage", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        if (imageView == null || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("checkLoadImage", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
            return;
        }
        try {
            if (!str.equals((String) imageView.getTag(R.id.n1z))) {
                SnsMethodCalculate.markStartTimeMs("loadImageEx", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
                if (TextUtils.isEmpty(str)) {
                    SnsMethodCalculate.markEndTimeMs("loadImageEx", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
                } else {
                    imageView.hashCode();
                    imageView.setTag(R.id.n1z, str);
                    mx3.t0.a(str, false, 41, 0, new s(i16, imageView, str));
                    SnsMethodCalculate.markEndTimeMs("loadImageEx", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("checkLoadImage", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
    }

    public static void e(String str, ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("checkLoadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        if (imageView == null || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("checkLoadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
            return;
        }
        if (!str.equals((String) imageView.getTag(R.id.n1z))) {
            imageView.setImageDrawable(null);
            h(str, imageView);
        }
        SnsMethodCalculate.markEndTimeMs("checkLoadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
    }

    public static void f(String str, ImageView imageView) {
        Bitmap bitmap;
        SnsMethodCalculate.markStartTimeMs("checkLoadImageByCdnWithCache", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        if (imageView == null || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("checkLoadImageByCdnWithCache", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
            return;
        }
        if (str.equals((String) imageView.getTag(R.id.n1z))) {
            m2.j("SnsAd.AdImageLoader", "same url", null);
        } else {
            if (f18361a != null) {
                SnsMethodCalculate.markStartTimeMs("getBitmap", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$23");
                SnsMethodCalculate.markStartTimeMs("access$3800", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                synchronized (com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0.class) {
                    SnsMethodCalculate.markStartTimeMs("getBitmapFromCache", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                    bitmap = (Bitmap) ((rj.l) com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0.V).get(str);
                    SnsMethodCalculate.markEndTimeMs("getBitmapFromCache", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                }
                SnsMethodCalculate.markEndTimeMs("access$3800", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                SnsMethodCalculate.markEndTimeMs("getBitmap", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$23");
                if (bitmap != null && !bitmap.isRecycled()) {
                    imageView.setTag(R.id.n1z, str);
                    imageView.setImageBitmap(bitmap);
                    m2.j("SnsAd.AdImageLoader", "hit mem cache", null);
                    SnsMethodCalculate.markEndTimeMs("checkLoadImageByCdnWithCache", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
                    return;
                }
            }
            imageView.setImageDrawable(null);
            i(str, imageView, 0.0f, true);
        }
        SnsMethodCalculate.markEndTimeMs("checkLoadImageByCdnWithCache", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
    }

    public static Drawable g(Resources resources, String str) {
        Bitmap bitmapF;
        SnsMethodCalculate.markStartTimeMs("getDrawableFromFile", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        try {
            bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, null);
        } catch (Throwable th6) {
            m2.e("SnsAd.AdImageLoader", "getDrawableFromFile exp=" + th6.toString() + ", path=" + str, null);
        }
        if (bitmapF != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmapF);
            SnsMethodCalculate.markEndTimeMs("getDrawableFromFile", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
            return bitmapDrawable;
        }
        m2.e("SnsAd.AdImageLoader", "getDrawableFromFile bitmap==null, path=" + str, null);
        SnsMethodCalculate.markEndTimeMs("getDrawableFromFile", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        return null;
    }

    public static void h(String str, ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("loadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        i(str, imageView, 0.0f, false);
        SnsMethodCalculate.markEndTimeMs("loadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
    }

    public static void i(String str, ImageView imageView, float f16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("loadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("loadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
            return;
        }
        m2.j("SnsAd.AdImageLoader", "loadImageByCdn, hash=" + imageView.hashCode() + ", withCache=" + z16 + ", url=" + str, null);
        imageView.setTag(R.id.n1z, str);
        mx3.t0.c(str, false, 1, 0, new v(imageView, str, f16, z16));
        SnsMethodCalculate.markEndTimeMs("loadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
    }
}
