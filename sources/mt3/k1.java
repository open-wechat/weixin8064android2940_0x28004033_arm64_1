package mt3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;

/* loaded from: classes4.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f306719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f306720e;

    public k1(l1 l1Var, Bitmap bitmap) {
        this.f306720e = l1Var;
        this.f306719d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        l1 l1Var = this.f306720e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr$1$1");
        Bitmap bitmap = this.f306719d;
        if (bitmap != null) {
            try {
            } catch (Throwable th6) {
                m2.e("MicroMsg.SnsTimelineAdResourceMgr", "setImageToImageView set bitmap, exp=" + th6.toString(), null);
            }
            if (!bitmap.isRecycled()) {
                m1 m1Var = l1Var.f306733m;
                m1 m1Var2 = m1.f306743c;
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
                u2 u2Var = m1Var.f306745b;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
                u2Var.put(l1Var.f306730g, bitmap);
                m1 m1Var3 = l1Var.f306733m;
                ImageView imageView = l1Var.f306732i;
                String str = l1Var.f306730g;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
                m1Var3.b(imageView, str);
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr");
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr$1$1");
                return;
            }
        }
        m2.s("MicroMsg.SnsTimelineAdResourceMgr", "decode bitmap failed!!! Is the bitmap file valid?", null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsTimelineAdResourceMgr$1$1");
    }
}
