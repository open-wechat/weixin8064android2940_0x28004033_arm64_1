package go3;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.plugin.scanner.util.ScanCameraLightDetector;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class z0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanCameraLightDetector f255085a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(ScanCameraLightDetector scanCameraLightDetector, Looper looper) {
        super(looper);
        this.f255085a = scanCameraLightDetector;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        a1 a1Var;
        if (message.what != 233 || (a1Var = (a1) message.obj) == null) {
            return;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        byte[] bArr = a1Var.f254815a;
        int i16 = a1Var.f254816b;
        int i17 = a1Var.f254817c;
        ScanCameraLightDetector scanCameraLightDetector = this.f255085a;
        boolean zA = ScanCameraLightDetector.a(scanCameraLightDetector, bArr, i16, i17);
        Boolean boolValueOf = Boolean.valueOf(zA);
        scanCameraLightDetector.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCameraLightDetector", "isYuvDark: %s, currentLight: %s, used %sms", boolValueOf, Float.valueOf(-1.0f), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        if (!zA) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCameraLightDetector", "not dark", null);
            scanCameraLightDetector.f150463c = 0;
            x3.h(new y0(this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCameraLightDetector", "is dark now", null);
        scanCameraLightDetector.f150463c++;
        if (!scanCameraLightDetector.f150462b.equals("continuous-video") || scanCameraLightDetector.f150463c >= 2) {
            scanCameraLightDetector.f150463c = 0;
            x3.h(new x0(this));
        }
    }
}
