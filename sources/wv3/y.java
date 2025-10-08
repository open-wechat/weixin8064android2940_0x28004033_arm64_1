package wv3;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import pw3.x0;

/* loaded from: classes4.dex */
public class y extends a0 {

    /* renamed from: i, reason: collision with root package name */
    public long f417632i;

    /* renamed from: m, reason: collision with root package name */
    public final WeakReference f417633m;

    public y(ShakeCoverView shakeCoverView, int i16, int i17) {
        super(i16, i17);
        boolean z16 = x8.f182599a;
        this.f417632i = SystemClock.elapsedRealtime();
        this.f417633m = new WeakReference(shakeCoverView);
    }

    @Override // wv3.a0
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onRelease", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$SensorListener");
        m2.j("ShakeCoverView", "onRelease", null);
        SnsMethodCalculate.markEndTimeMs("onRelease", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$SensorListener");
    }

    @Override // wv3.a0
    public void b(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$SensorListener");
        ShakeCoverView shakeCoverView = (ShakeCoverView) this.f417633m.get();
        if (shakeCoverView == null) {
            m2.s("ShakeCoverView", "onShake\uff0c shakeCoverView==null", null);
            SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$SensorListener");
            return;
        }
        Context context = shakeCoverView.getContext();
        if (context == null) {
            m2.s("ShakeCoverView", "onShake\uff0c context==null", null);
            SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$SensorListener");
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            m2.e("ShakeCoverView", "onShake, ui finished", null);
            SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$SensorListener");
            return;
        }
        long j16 = this.f417632i;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        if (jElapsedRealtime < 1000) {
            m2.j("ShakeCoverView", "onShake, too short, delay=" + jElapsedRealtime, null);
            SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$SensorListener");
            return;
        }
        this.f417632i = SystemClock.elapsedRealtime();
        x0.H0(new long[]{0, 80});
        c();
        m2.j("ShakeCoverView", "onShake succ", null);
        int i16 = ShakeCoverView.C;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        x xVar = shakeCoverView.B;
        if (xVar != null) {
            xVar.a();
        }
        shakeCoverView.f154059x = true;
        m.b(shakeCoverView.f154048m, 1, shakeCoverView.f154053r);
        SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$SensorListener");
    }
}
