package go3;

import com.tencent.mm.autogen.events.ScanDarkDetectEvent;

/* loaded from: classes13.dex */
public class x0 implements Runnable {
    public x0(z0 z0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        ScanDarkDetectEvent scanDarkDetectEvent = new ScanDarkDetectEvent();
        scanDarkDetectEvent.f52075g.f214123a = true;
        scanDarkDetectEvent.e();
    }
}
