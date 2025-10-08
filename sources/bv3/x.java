package bv3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f18354d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f18355e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f18356f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f18357g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ qv3.c f18358h;

    public x(int i16, int i17, String str, float f16, qv3.c cVar) {
        this.f18354d = i16;
        this.f18355e = i17;
        this.f18356f = str;
        this.f18357g = f16;
        this.f18358h = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$6");
        int i16 = this.f18355e;
        String str = this.f18356f;
        int i17 = this.f18354d;
        try {
            Bitmap bitmapF = (i17 <= 0 || i16 <= 0) ? com.tencent.mm.sdk.platformtools.x.F(str, null) : com.tencent.mm.sdk.platformtools.x.H(str, i17, i16);
            float f16 = this.f18357g;
            if (f16 > 0.0f && bitmapF != null && !bitmapF.isRecycled()) {
                bitmapF = com.tencent.mm.sdk.platformtools.x.o0(com.tencent.mm.sdk.platformtools.x.f0(bitmapF, i17, i16, true), true, f16);
            }
            if (bitmapF != null && !bitmapF.isRecycled()) {
                this.f18358h.f(bitmapF);
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.AdImageLoader", "setImageBitmapAsync decode bitmap, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$6");
    }
}
