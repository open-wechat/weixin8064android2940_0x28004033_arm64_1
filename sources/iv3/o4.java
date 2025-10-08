package iv3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class o4 implements bv3.l {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f272934a;

    /* renamed from: b, reason: collision with root package name */
    public final int f272935b;

    public o4(AdSocialAttitudeView adSocialAttitudeView) {
        this.f272934a = new WeakReference(adSocialAttitudeView);
        this.f272935b = is4.a.b(adSocialAttitudeView.getContext(), 16);
    }

    @Override // bv3.l
    public void a(Bitmap bitmap, boolean z16) {
        WeakReference weakReference;
        SnsMethodCalculate.markStartTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$DownloadCallback");
        try {
            weakReference = this.f272934a;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("DownloadCallback", "onDownloadResult, exp=" + th6.toString(), null);
        }
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$DownloadCallback");
            return;
        }
        AdSocialAttitudeView adSocialAttitudeView = (AdSocialAttitudeView) weakReference.get();
        if (adSocialAttitudeView == null) {
            SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$DownloadCallback");
            return;
        }
        Object tag = AdSocialAttitudeView.j(adSocialAttitudeView).getTag(R.id.n5q);
        if (tag instanceof String) {
            String str = (String) tag;
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            String str2 = adSocialAttitudeView.S;
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            if (!TextUtils.isEmpty(str2)) {
                SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                String str3 = adSocialAttitudeView.S;
                SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                if (str3.equals(str) && AdSocialAttitudeView.j(adSocialAttitudeView) != null) {
                    SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    Drawable bitmapDrawable = adSocialAttitudeView.R;
                    SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                    if (z16 && bitmap != null) {
                        bitmapDrawable = new BitmapDrawable(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources(), bitmap);
                        int i16 = this.f272935b;
                        bitmapDrawable.setBounds(0, 0, i16, i16);
                    }
                    AdSocialAttitudeView.j(adSocialAttitudeView).setImageDrawable(bitmapDrawable);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$DownloadCallback");
    }
}
