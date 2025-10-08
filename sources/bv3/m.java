package bv3;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class m {

    /* renamed from: a */
    public static final rj.j f18311a = new rj.l(3);

    public static void a(String str, ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("checkLoadImage", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        if (TextUtils.isEmpty(str) || imageView == null) {
            SnsMethodCalculate.markEndTimeMs("checkLoadImage", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
            return;
        }
        if (!str.equals((String) imageView.getTag(R.id.n1z))) {
            imageView.setImageDrawable(null);
            f(str, imageView);
        }
        SnsMethodCalculate.markEndTimeMs("checkLoadImage", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
    }

    public static void b(String str, ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("checkLoadImageNotSetNull", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        if (TextUtils.isEmpty(str) || imageView == null) {
            SnsMethodCalculate.markEndTimeMs("checkLoadImageNotSetNull", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
            return;
        }
        if (!str.equals((String) imageView.getTag(R.id.n1z))) {
            f(str, imageView);
        }
        SnsMethodCalculate.markEndTimeMs("checkLoadImageNotSetNull", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
    }

    public static void c(String str, String str2, mx3.e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("downloadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        String strG = mx3.t0.g();
        String strJ = mx3.t0.j(str2, str);
        String str3 = strG + strJ;
        m2.j("SnsAd.AdCdnImageLoaderMM", "downloadImageByCdn, fileName=" + strJ + ", url=" + str, null);
        if (w6.k(str3)) {
            m2.j("SnsAd.AdCdnImageLoaderMM", "hit local cache, fileName=" + strJ, null);
            if (e0Var != null) {
                ((rd5.t0) rd5.t0.f344539d).B(new e(e0Var, str3));
            }
            SnsMethodCalculate.markEndTimeMs("downloadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
            return;
        }
        w6.v(strG);
        q84 q84VarG = tv0.y.g(strJ, 2, str, str, 1, 1, "");
        pw3.q0 q0Var = new pw3.q0(q84VarG);
        q0Var.d(3);
        q0Var.e(q84VarG.f408099d);
        ((rd5.t0) rd5.t0.f344539d).B(new f(q84VarG, str3, str, e0Var, q0Var, strG, strJ));
        SnsMethodCalculate.markEndTimeMs("downloadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
    }

    public static void d(String str, mx3.e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("downloadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        c(str, "adId_mm", e0Var);
        SnsMethodCalculate.markEndTimeMs("downloadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
    }

    public static String e(String str) {
        SnsMethodCalculate.markStartTimeMs("getPathForImgMM", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        String str2 = mx3.t0.g() + mx3.t0.j("adId_mm", str);
        SnsMethodCalculate.markEndTimeMs("getPathForImgMM", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        return str2;
    }

    public static void f(String str, ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
            return;
        }
        imageView.setTag(R.id.n1z, str);
        imageView.hashCode();
        Bitmap bitmap = (Bitmap) ((rj.l) f18311a).get(str);
        if (bitmap == null || bitmap.isRecycled()) {
            d(str, new b(new WeakReference(imageView), str));
            SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        } else {
            imageView.setImageBitmap(bitmap);
            SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        }
    }

    public static void g(String str, l lVar) {
        Bitmap bitmap;
        SnsMethodCalculate.markStartTimeMs("loadImageAsync", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        if (lVar == null) {
            m2.e("SnsAd.AdCdnImageLoaderMM", "loadImageAsync, drawableCallback is null, can not return image", null);
            SnsMethodCalculate.markEndTimeMs("loadImageAsync", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            m2.e("SnsAd.AdCdnImageLoaderMM", "loadImageAsync, imageUrl is null, you need operate this previously", null);
            SnsMethodCalculate.markEndTimeMs("loadImageAsync", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
            return;
        }
        lVar.hashCode();
        try {
            bitmap = (Bitmap) ((rj.l) f18311a).get(str);
        } catch (Throwable th6) {
            m2.e("SnsAd.AdCdnImageLoaderMM", "loadImageAsync, exp=" + th6.toString(), null);
        }
        if (bitmap == null || bitmap.isRecycled()) {
            d(str, new g(lVar, str));
            SnsMethodCalculate.markEndTimeMs("loadImageAsync", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        } else {
            lVar.a(bitmap, true);
            SnsMethodCalculate.markEndTimeMs("loadImageAsync", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM");
        }
    }
}
