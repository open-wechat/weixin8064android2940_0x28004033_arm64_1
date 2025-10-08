package w13;

import android.animation.ValueAnimator;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class i implements SensorEventListener {

    /* renamed from: d, reason: collision with root package name */
    public final float f388360d = is4.a.h(a3.f181960a, R.dimen.f36695hx);

    /* renamed from: e, reason: collision with root package name */
    public int f388361e;

    /* renamed from: f, reason: collision with root package name */
    public float f388362f;

    /* renamed from: g, reason: collision with root package name */
    public ValueAnimator f388363g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyF2FQRCodeUI f388364h;

    public i(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI) {
        this.f388364h = luckyMoneyF2FQRCodeUI;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
        m2.j("LuckyMoneyF2FQRCodeUI", "onAccuracyChanged", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d A[PHI: r2
  0x003d: PHI (r2v16 float) = (r2v7 float), (r2v8 float) binds: [B:14:0x003b, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSensorChanged(android.hardware.SensorEvent r7) {
        /*
            r6 = this;
            android.hardware.Sensor r0 = r7.sensor
            int r0 = r0.getType()
            r1 = 1
            if (r0 != r1) goto L82
            com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI r0 = r6.f388364h
            int r2 = r0.K
            if (r2 > 0) goto L10
            return
        L10:
            int r2 = r6.f388361e
            if (r2 != 0) goto L1e
            int r2 = qo4.l1.a(r0)
            float r3 = r6.f388360d
            int r3 = (int) r3
            int r2 = r2 + r3
            r6.f388361e = r2
        L1e:
            float[] r7 = r7.values
            r7 = r7[r1]
            float r2 = r6.f388362f
            float r2 = r7 - r2
            float r2 = java.lang.Math.abs(r2)
            double r2 = (double) r2
            r4 = 4587366580439587226(0x3fa999999999999a, double:0.05)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L35
            return
        L35:
            r6.f388362f = r7
            r2 = -1069547520(0xffffffffc0400000, float:-3.0)
            int r3 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r3 >= 0) goto L3f
        L3d:
            r7 = r2
            goto L45
        L3f:
            r2 = 0
            int r3 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r3 <= 0) goto L45
            goto L3d
        L45:
            r2 = 1077936128(0x40400000, float:3.0)
            float r7 = r7 / r2
            int r2 = r6.f388361e
            float r3 = (float) r2
            float r7 = r7 * r3
            float r2 = (float) r2
            float r7 = r7 + r2
            android.view.View r2 = r0.f136402h
            r2.getPaddingTop()
            android.animation.ValueAnimator r2 = r6.f388363g
            if (r2 == 0) goto L5a
            r2.cancel()
        L5a:
            r2 = 2
            float[] r2 = new float[r2]
            android.view.View r0 = r0.f136402h
            int r0 = r0.getPaddingTop()
            float r0 = (float) r0
            r3 = 0
            r2[r3] = r0
            r2[r1] = r7
            android.animation.ValueAnimator r7 = android.animation.ValueAnimator.ofFloat(r2)
            r0 = 200(0xc8, double:9.9E-322)
            android.animation.ValueAnimator r7 = r7.setDuration(r0)
            r6.f388363g = r7
            w13.h r0 = new w13.h
            r0.<init>(r6)
            r7.addUpdateListener(r0)
            android.animation.ValueAnimator r7 = r6.f388363g
            r7.start()
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w13.i.onSensorChanged(android.hardware.SensorEvent):void");
    }
}
