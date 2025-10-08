package go3;

import com.tencent.mm.autogen.events.ScanDarkDetectEvent;

/* loaded from: classes13.dex */
public class y0 implements Runnable {
    public y0(z0 z0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        ScanDarkDetectEvent scanDarkDetectEvent = new ScanDarkDetectEvent();
        scanDarkDetectEvent.f52075g.f214123a = false;
        scanDarkDetectEvent.e();
    }
}
