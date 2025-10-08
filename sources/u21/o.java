package u21;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public String f369156a;

    /* renamed from: b, reason: collision with root package name */
    public int f369157b;

    /* renamed from: e, reason: collision with root package name */
    public final m f369160e = new l(this);

    /* renamed from: c, reason: collision with root package name */
    public final Map f369158c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Map f369159d = new HashMap();

    public o(h hVar) {
    }

    public boolean a() {
        t tVar = s.f369164a;
        tVar.f369169e = null;
        synchronized (tVar) {
            if (tVar.f369165a) {
                tVar.f369165a = false;
                ServerSocket serverSocket = tVar.f369168d;
                if (serverSocket != null && serverSocket.isClosed()) {
                    try {
                        tVar.f369168d.close();
                    } catch (IOException unused) {
                    }
                }
            }
        }
        ((HashMap) this.f369158c).clear();
        ((HashMap) this.f369159d).clear();
        return true;
    }

    public boolean b() {
        t tVar = s.f369164a;
        tVar.f369169e = this.f369160e;
        synchronized (tVar) {
            if (!tVar.f369165a) {
                tVar.f369165a = true;
                try {
                    String strB = z.b();
                    tVar.f369166b = strB;
                    ServerSocket serverSocket = new ServerSocket(0, 32, InetAddress.getByName(strB));
                    tVar.f369168d = serverSocket;
                    tVar.f369167c = serverSocket.getLocalPort();
                    Thread thread = new Thread(new r(tVar));
                    thread.setName("DLNA-Server-Thread");
                    thread.start();
                } catch (IOException unused) {
                }
            }
        }
        this.f369156a = tVar.f369166b;
        this.f369157b = tVar.f369167c;
        return true;
    }

    public final String c(String str) {
        return "http://" + this.f369156a + ":" + this.f369157b + str;
    }
}
