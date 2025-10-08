package nz1;

import android.os.SystemClock;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class p implements Runnable {
    public p(FaceDetectUI faceDetectUI) {
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Runtime.getRuntime().gc();
        m2.j("MicroMsg.FaceDetectUI", "hy: gc uses: %d ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }
}
