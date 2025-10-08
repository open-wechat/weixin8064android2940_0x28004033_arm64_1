package l7;

import java.io.IOException;
import java.net.Socket;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes11.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final CountDownLatch f296290d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f296291e;

    public h(i iVar, CountDownLatch countDownLatch) {
        this.f296291e = iVar;
        this.f296290d = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        this.f296290d.countDown();
        i iVar = this.f296291e;
        iVar.getClass();
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Socket socketAccept = iVar.f296295d.accept();
                Objects.toString(socketAccept);
                iVar.f296293b.submit(new g(iVar, socketAccept));
            } catch (IOException e16) {
                new r("Error during waiting connection", e16);
                return;
            }
        }
    }
}
