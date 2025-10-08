package h71;

import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;

/* loaded from: classes8.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Socket f259585d;

    /* renamed from: e, reason: collision with root package name */
    public Future f259586e;

    /* renamed from: f, reason: collision with root package name */
    public final CountDownLatch f259587f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f259588g;

    public p(r rVar, Socket socket, CountDownLatch countDownLatch) {
        this.f259588g = rVar;
        this.f259585d = socket;
        this.f259587f = countDownLatch;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c0, code lost:
    
        if (r1.equals(r3) == false) goto L23;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 637
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h71.p.run():void");
    }
}
