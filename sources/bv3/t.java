package bv3;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f18338d;

    /* renamed from: e */
    public final /* synthetic */ u f18339e;

    public t(u uVar, Bitmap bitmap) {
        this.f18339e = uVar;
        this.f18338d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f18339e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$3$1");
        try {
            String str = (String) uVar.f18346m.getTag(R.id.n1z);
            if (uVar.f18342f.equals(TextUtils.isEmpty(str) ? "" : mx3.t0.l("adId", str))) {
                uVar.f18346m.setImageBitmap(this.f18338d);
            } else {
                m2.s("SnsAd.AdImageLoader", "url changed", null);
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.AdImageLoader", "setImageBitmapAsync set bitmap, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$3$1");
    }
}
