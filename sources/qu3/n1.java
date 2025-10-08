package qu3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class n1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f340347d;

    /* renamed from: e */
    public final /* synthetic */ o1 f340348e;

    public n1(o1 o1Var, Bitmap bitmap) {
        this.f340348e = o1Var;
        this.f340347d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper$2$1");
        try {
            this.f340348e.f340358e.setIconImage(new BitmapDrawable(this.f340347d));
        } catch (Throwable th6) {
            m2.e("SnsAdRollHelper", "setImageBitmapAsync set bitmap drawable, exp = " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdRollHelper$2$1");
    }
}
