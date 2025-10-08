package bv3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f18340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f18341e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f18342f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f18343g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f18344h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f18345i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ImageView f18346m;

    public u(int i16, int i17, String str, String str2, float f16, boolean z16, ImageView imageView) {
        this.f18340d = i16;
        this.f18341e = i17;
        this.f18342f = str;
        this.f18343g = str2;
        this.f18344h = f16;
        this.f18345i = z16;
        this.f18346m = imageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmapF;
        int i16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$3");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i17 = this.f18340d;
            if (i17 <= 0 || (i16 = this.f18341e) <= 0) {
                bitmapF = com.tencent.mm.sdk.platformtools.x.F(this.f18342f, options);
                or3.a.c(this.f18343g, bitmapF, options);
            } else {
                bitmapF = com.tencent.mm.sdk.platformtools.x.I(this.f18342f, i17, i16, false, options);
                or3.a.c(this.f18343g, bitmapF, options);
            }
            float f16 = this.f18344h;
            if (f16 > 0.0f && bitmapF != null) {
                bitmapF = com.tencent.mm.sdk.platformtools.x.o0(bitmapF, false, f16 * bitmapF.getWidth());
            }
            if (bitmapF != null) {
                if (this.f18345i) {
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
                    y yVar = z.f18361a;
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
                    if (yVar != null && !TextUtils.isEmpty(this.f18343g) && !bitmapF.isRecycled()) {
                        ((com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.v) yVar).a(this.f18343g, bitmapF);
                    }
                }
                ((rd5.t0) rd5.t0.f344539d).B(new t(this, bitmapF));
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.AdImageLoader", "setImageBitmapAsync decode bitmap, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$3");
    }
}
