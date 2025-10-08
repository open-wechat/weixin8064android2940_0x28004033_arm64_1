package wv3;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import pw3.x0;

/* loaded from: classes4.dex */
public class z extends a0 {

    /* renamed from: i */
    public long f417634i;

    /* renamed from: m */
    public final WeakReference f417635m;

    public z(ShakeRandomEncoreView shakeRandomEncoreView, int i16, int i17) {
        super(i16, i17);
        boolean z16 = x8.f182599a;
        this.f417634i = SystemClock.elapsedRealtime();
        this.f417635m = new WeakReference(shakeRandomEncoreView);
        m2.j("ShakeRandomEncoreView", "onShake, init, hash=" + hashCode(), null);
    }

    @Override // wv3.a0
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onRelease", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView$SensorListener");
        m2.j("ShakeRandomEncoreView", "onRelease", null);
        SnsMethodCalculate.markEndTimeMs("onRelease", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView$SensorListener");
    }

    @Override // wv3.a0
    public void b(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView$SensorListener");
        ShakeRandomEncoreView shakeRandomEncoreView = (ShakeRandomEncoreView) this.f417635m.get();
        if (shakeRandomEncoreView == null) {
            m2.s("ShakeRandomEncoreView", "onShake\uff0c shakeView==null", null);
            SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView$SensorListener");
            return;
        }
        Context context = shakeRandomEncoreView.getContext();
        if (context == null) {
            m2.s("ShakeRandomEncoreView", "onShake\uff0c context==null", null);
            SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView$SensorListener");
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            m2.e("ShakeRandomEncoreView", "onShake, ui finished", null);
            SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView$SensorListener");
            return;
        }
        long j16 = this.f417634i;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        if (jElapsedRealtime < 600) {
            m2.j("ShakeRandomEncoreView", "onShake, too short, delay=" + jElapsedRealtime + ", hash=" + hashCode(), null);
            SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView$SensorListener");
            return;
        }
        this.f417634i = SystemClock.elapsedRealtime();
        x0.H0(new long[]{0, 80});
        c();
        m2.j("ShakeRandomEncoreView", "onShake succ, hash=" + hashCode(), null);
        SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
        x xVar = shakeRandomEncoreView.f154067i;
        if (xVar != null) {
            xVar.a();
        }
        SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView");
        SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeRandomEncoreView$SensorListener");
    }
}
