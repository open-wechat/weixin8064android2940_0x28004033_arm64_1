package qu3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f340357d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LivingDescBarLayout f340358e;

    public o1(p1 p1Var, String str, LivingDescBarLayout livingDescBarLayout) {
        this.f340357d = str;
        this.f340358e = livingDescBarLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper$2");
        try {
            Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(this.f340357d, null);
            if (bitmapF != null && !bitmapF.isRecycled()) {
                ((rd5.t0) rd5.t0.f344539d).B(new n1(this, bitmapF));
            }
        } catch (Throwable th6) {
            m2.e("SnsAdRollHelper", "setImageBitmapAsync decode bitmap drawable, exp = " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper$2");
    }
}
