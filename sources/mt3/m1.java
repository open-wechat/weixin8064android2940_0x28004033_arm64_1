package mt3;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;

/* loaded from: classes4.dex */
public class m1 {

    /* renamed from: c, reason: collision with root package name */
    public static final m1 f306743c = new m1();

    /* renamed from: a, reason: collision with root package name */
    public final on0.l f306744a = new on0.l(5);

    /* renamed from: b, reason: collision with root package name */
    public final u2 f306745b = new u2(10);

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("checkCleanBitmapCache", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
        try {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_ad_timeline_bitmap_cache_clear, 0);
            m2.j("MicroMsg.SnsTimelineAdResourceMgr", "checkCleanBitmapCache is " + iSa + ", newBitmapCache size is " + this.f306745b.size(), null);
            boolean z16 = iSa == 1;
            SnsMethodCalculate.markEndTimeMs("checkCleanBitmapCache", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
            return z16;
        } catch (Throwable th6) {
            m2.e("MicroMsg.SnsTimelineAdResourceMgr", "checkCleanBitmapCache, exp is " + th6, null);
            SnsMethodCalculate.markEndTimeMs("checkCleanBitmapCache", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
            return false;
        }
    }

    public final boolean b(ImageView imageView, String str) {
        SnsMethodCalculate.markStartTimeMs("fillImageViewWithCache", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
        if (imageView == null || TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.SnsTimelineAdResourceMgr", "the imageView is null or filepath is empty", null);
            SnsMethodCalculate.markEndTimeMs("fillImageViewWithCache", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
            return false;
        }
        String str2 = (String) bv3.y0.d(imageView, R.id.nae);
        if (TextUtils.isEmpty(str2)) {
            m2.e("MicroMsg.SnsTimelineAdResourceMgr", "the imageView does not attach one url, in fillImageViewWithCache", null);
            SnsMethodCalculate.markEndTimeMs("fillImageViewWithCache", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
            return false;
        }
        if (!str.equalsIgnoreCase(mx3.t0.l("adId", str2))) {
            m2.s("MicroMsg.SnsTimelineAdResourceMgr", "the bitmap file path is not same as the attachFilePath, in fillImageViewWithCache!", null);
            SnsMethodCalculate.markEndTimeMs("fillImageViewWithCache", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
            return false;
        }
        Bitmap bitmap = (Bitmap) this.f306745b.get(str);
        if (bitmap == null || bitmap.isRecycled()) {
            m2.s("MicroMsg.SnsTimelineAdResourceMgr", "the bitmap is null or recycled!!!", null);
            SnsMethodCalculate.markEndTimeMs("fillImageViewWithCache", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
            return false;
        }
        imageView.setImageBitmap(bitmap);
        SnsMethodCalculate.markEndTimeMs("fillImageViewWithCache", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
        return true;
    }

    public Bitmap c(String str) {
        Bitmap bitmap;
        SnsMethodCalculate.markStartTimeMs("getBitmap", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
        on0.l lVar = this.f306744a;
        if (lVar.k(str) && (bitmap = (Bitmap) lVar.i(str)) != null) {
            m2.j("MicroMsg.SnsTimelineAdResourceMgr", "hit cache %s", str);
            SnsMethodCalculate.markEndTimeMs("getBitmap", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
            return bitmap;
        }
        m2.j("MicroMsg.SnsTimelineAdResourceMgr", "not hit cache %s", str);
        Bitmap bitmapB = ew3.a.b(str, null, 0.1f);
        if (bitmapB != null) {
            lVar.put(str, bitmapB);
        }
        SnsMethodCalculate.markEndTimeMs("getBitmap", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
        return bitmapB;
    }

    public void d(ImageView imageView, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("setImageToImageView", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
        try {
            if (!b(imageView, str)) {
                m2.j("MicroMsg.SnsTimelineAdResourceMgr", "there is no cache bitmap, it should reload from flash!", null);
                e(imageView, str, i16);
            }
        } catch (Throwable unused) {
            m2.e("MicroMsg.SnsTimelineAdResourceMgr", "there is something wrong in setImageToImageView", null);
        }
        SnsMethodCalculate.markEndTimeMs("setImageToImageView", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
    }

    public final void e(ImageView imageView, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("setImageToImageViewInner", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
        if (imageView == null || TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.SnsTimelineAdResourceMgr", "the imageView is null or filepath is empty", null);
            SnsMethodCalculate.markEndTimeMs("setImageToImageViewInner", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
            return;
        }
        String str2 = (String) bv3.y0.d(imageView, R.id.nae);
        if (TextUtils.isEmpty(str2)) {
            m2.e("MicroMsg.SnsTimelineAdResourceMgr", "the imageView does not attach one url", null);
            SnsMethodCalculate.markEndTimeMs("setImageToImageViewInner", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
        } else {
            if (!str.equalsIgnoreCase(mx3.t0.l("adId", str2))) {
                m2.s("MicroMsg.SnsTimelineAdResourceMgr", "the bitmap file path is not same as the attachFilePath!", null);
                SnsMethodCalculate.markEndTimeMs("setImageToImageViewInner", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
                return;
            }
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            ((rd5.t0) rd5.t0.f344539d).g(new l1(this, i16, width, height, str, str2, imageView));
            SnsMethodCalculate.markEndTimeMs("setImageToImageViewInner", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
        }
    }
}
