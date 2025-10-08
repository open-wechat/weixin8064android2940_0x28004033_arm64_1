package l7;

import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ProxySelector;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes11.dex */
public class i {

    /* renamed from: a */
    public final Object f296292a = new Object();

    /* renamed from: b */
    public final ExecutorService f296293b = Executors.newFixedThreadPool(8);

    /* renamed from: c */
    public final Map f296294c = new ConcurrentHashMap();

    /* renamed from: d */
    public final ServerSocket f296295d;

    /* renamed from: e */
    public final int f296296e;

    /* renamed from: f */
    public final c f296297f;

    public i(c cVar, f fVar) throws InterruptedException {
        cVar.getClass();
        this.f296297f = cVar;
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f296295d = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.f296296e = localPort;
            List list = m.f296309d;
            ProxySelector.setDefault(new m(ProxySelector.getDefault(), "127.0.0.1", localPort));
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new h(this, countDownLatch)).start();
            countDownLatch.await();
        } catch (IOException | InterruptedException e16) {
            this.f296293b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e16);
        }
    }

    public File a(String str) {
        c cVar = this.f296297f;
        return new File(cVar.f296275a, ((m7.i) cVar.f296276b).a(str));
    }

    public final k b(String str) {
        k kVar;
        synchronized (this.f296292a) {
            kVar = (k) ((ConcurrentHashMap) this.f296294c).get(str);
            if (kVar == null) {
                kVar = new k(str, this.f296297f);
                ((ConcurrentHashMap) this.f296294c).put(str, kVar);
            }
        }
        return kVar;
    }

    public final int c() {
        int i16;
        synchronized (this.f296292a) {
            Iterator it = ((ConcurrentHashMap) this.f296294c).values().iterator();
            i16 = 0;
            while (it.hasNext()) {
                i16 += ((k) it.next()).f296299a.get();
            }
        }
        return i16;
    }

    public final void d(Socket socket) throws IOException {
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException unused) {
        } catch (IOException e16) {
            new r("Error closing socket input stream", e16);
        }
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException unused2) {
        }
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (IOException e17) {
            new r("Error closing socket", e17);
        }
    }
}
