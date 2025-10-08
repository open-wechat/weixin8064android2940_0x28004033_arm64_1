package gc;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.tencent.liteapp.WxaLiteAppWidgetAdapter;

/* loaded from: classes8.dex */
public final class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237227d;

    /* renamed from: e */
    public final /* synthetic */ long f237228e;

    /* renamed from: f */
    public final /* synthetic */ int f237229f;

    public w(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter, long j16, int i16) {
        this.f237227d = wxaLiteAppWidgetAdapter;
        this.f237228e = j16;
        this.f237229f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Vibrator vibrator = (Vibrator) this.f237227d.f27503q.getSystemService("vibrator");
        if (vibrator == null) {
            return;
        }
        int i16 = Build.VERSION.SDK_INT;
        long j16 = this.f237228e;
        if (i16 < 26 || !vibrator.hasAmplitudeControl()) {
            vibrator.vibrate(j16);
        } else {
            vibrator.vibrate(VibrationEffect.createOneShot(j16, this.f237229f));
        }
    }
}
