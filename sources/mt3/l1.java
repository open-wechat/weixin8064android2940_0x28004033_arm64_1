package mt3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class l1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f306727d;

    /* renamed from: e */
    public final /* synthetic */ int f306728e;

    /* renamed from: f */
    public final /* synthetic */ int f306729f;

    /* renamed from: g */
    public final /* synthetic */ String f306730g;

    /* renamed from: h */
    public final /* synthetic */ String f306731h;

    /* renamed from: i */
    public final /* synthetic */ ImageView f306732i;

    /* renamed from: m */
    public final /* synthetic */ m1 f306733m;

    public l1(m1 m1Var, int i16, int i17, int i18, String str, String str2, ImageView imageView) {
        this.f306733m = m1Var;
        this.f306727d = i16;
        this.f306728e = i17;
        this.f306729f = i18;
        this.f306730g = str;
        this.f306731h = str2;
        this.f306732i = imageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmapC;
        int i16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr$1");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i17 = this.f306727d;
            if (i17 == 0) {
                int i18 = this.f306728e;
                bitmapC = (i18 <= 0 || (i16 = this.f306729f) <= 0) ? com.tencent.mm.sdk.platformtools.x.F(this.f306730g, options) : com.tencent.mm.sdk.platformtools.x.I(this.f306730g, i18, i16, false, options);
                or3.a.c(this.f306731h, bitmapC, options);
            } else {
                bitmapC = i17 == 1 ? this.f306733m.c(this.f306730g) : null;
            }
            ((rd5.t0) rd5.t0.f344539d).B(new k1(this, bitmapC));
        } catch (Throwable th6) {
            m2.e("MicroMsg.SnsTimelineAdResourceMgr", "setImageToImageView decode bitmap, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr$1");
    }
}
