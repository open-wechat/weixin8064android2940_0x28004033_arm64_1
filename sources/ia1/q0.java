package ia1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.nio.ByteBuffer;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class q0 implements a81.i, w {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f268820a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final SSLSocketFactory f268821c;

    /* renamed from: d, reason: collision with root package name */
    public final int f268822d;

    /* renamed from: e, reason: collision with root package name */
    public final String f268823e;

    public q0(a aVar) throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContextP = j0.p(aVar);
        if (sSLContextP != null) {
            this.f268821c = sSLContextP.getSocketFactory();
        }
        this.f268823e = aVar.B;
        this.f268822d = aVar.f268701n;
        m2.j("MicroMsg.AppBrandNetworkWebSocket", "mTLSSkipHostnameCheck is %b", Boolean.valueOf(aVar.G));
    }

    @Override // a81.i
    public a81.k a(String str) {
        if (str == null) {
            return null;
        }
        synchronized (this.f268820a) {
            Iterator it = this.f268820a.iterator();
            while (it.hasNext()) {
                a81.k kVar = (a81.k) it.next();
                if (str.equals(kVar.getTaskId())) {
                    return kVar;
                }
            }
            return null;
        }
    }

    @Override // a81.i
    public void b(a81.k kVar, ByteBuffer byteBuffer) {
        kVar.e(byteBuffer);
    }

    @Override // a81.i
    public void c(a81.k kVar, int i16, String str) {
        if (kVar != null) {
            try {
                m2.j("MicroMsg.AppBrandNetworkWebSocket", "try to close socket", null);
                kVar.a(str, i16);
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandNetworkWebSocket", e16, "Exception: send error", new Object[0]);
            }
            i(kVar);
        }
    }

    @Override // a81.i
    public void d(a81.k kVar, String str) {
        if (kVar != null) {
            kVar.d(str);
        }
    }

    @Override // a81.i
    public void e(String str, String str2, int i16, int i17, JSONObject jSONObject, Map map, a81.h hVar) {
        SSLSocket sSLSocket;
        String[] supportedCipherSuites;
        synchronized (this.f268820a) {
            if (this.f268820a.size() >= this.f268822d) {
                ((u51.o) hVar).b("max connected");
                m2.j("MicroMsg.AppBrandNetworkWebSocket", "max connected mTaskList.size():%d,mMaxWebsocketConnect:%d", Integer.valueOf(this.f268820a.size()), Integer.valueOf(this.f268822d));
                return;
            }
            String strOptString = jSONObject.optString("url");
            try {
                URI uri = new URI(strOptString);
                boolean zOptBoolean = jSONObject.optBoolean("tcpNoDelay", false);
                m2.j("MicroMsg.AppBrandNetworkWebSocket", "connectSocket, url= %s, timeout = %d, tcpNoDelay = %b, taskId=%s", strOptString, Integer.valueOf(i17), Boolean.valueOf(zOptBoolean), str2);
                map.put("User-Agent", this.f268823e);
                String strZ = j0.z(jSONObject);
                if (!x8.K0(strZ)) {
                    m2.j("MicroMsg.AppBrandNetworkWebSocket", "protocols %s", strZ);
                    map.put("Sec-WebSocket-Protocol", strZ);
                }
                String strJ = j0.j(uri);
                if (!x8.K0(strJ)) {
                    m2.j("MicroMsg.AppBrandNetworkWebSocket", "Origin %s", strJ);
                    map.put("Origin", strJ);
                }
                try {
                    k0 k0Var = new k0(this, uri, new ld1.f(), map, i17, strOptString, str2, hVar);
                    k0Var.f288436s = str2;
                    k0Var.f279331d = zOptBoolean;
                    if (ue.a0.d(strOptString, "ws://")) {
                        m2.j("MicroMsg.AppBrandNetworkWebSocket", "url is %s ,user ws connect", strOptString);
                        k0Var.s(new Socket(Proxy.NO_PROXY));
                        k0Var.i();
                        h(k0Var);
                        Timer timer = new Timer("AppNetSocket");
                        l0 l0Var = new l0(this, k0Var, hVar, timer);
                        k0Var.f288437t = timer;
                        timer.schedule(l0Var, i17);
                        return;
                    }
                    if (!ue.a0.d(strOptString, "wss://")) {
                        m2.j("MicroMsg.AppBrandNetworkWebSocket", "url error: %s not ws:// or wss://", strOptString);
                        ((u51.o) hVar).b("url not ws or wss");
                        return;
                    }
                    m2.j("MicroMsg.AppBrandNetworkWebSocket", "url is %s ,user wss connect", strOptString);
                    SSLSocketFactory sSLSocketFactory = this.f268821c;
                    if (sSLSocketFactory == null) {
                        sSLSocketFactory = (SSLSocketFactory) SSLSocketFactory.getDefault();
                    }
                    k0Var.s(sSLSocketFactory.createSocket());
                    if ((str.equals("wx577c74fb940daaea") || str.equals("wx850d691fd02de8a1")) && (supportedCipherSuites = (sSLSocket = (SSLSocket) k0Var.f288427g).getSupportedCipherSuites()) != null) {
                        sSLSocket.setEnabledCipherSuites(supportedCipherSuites);
                    }
                    k0Var.i();
                    h(k0Var);
                    Timer timer2 = new Timer("AppTestSocket");
                    m0 m0Var = new m0(this, k0Var, hVar, timer2);
                    k0Var.f288437t = timer2;
                    timer2.schedule(m0Var, i17);
                } catch (Exception e16) {
                    m2.n("MicroMsg.AppBrandNetworkWebSocket", e16, "Exception: url %s", strOptString);
                    ((u51.o) hVar).c(e16.getMessage());
                }
            } catch (Exception e17) {
                m2.n("MicroMsg.AppBrandNetworkWebSocket", e17, "Exception: connect fail", new Object[0]);
                ((u51.o) hVar).b("url not well format");
            }
        }
    }

    @Override // a81.i
    public boolean f(a81.k kVar) {
        if (kVar != null) {
            return kVar.isOpen();
        }
        return false;
    }

    @Override // a81.i
    public void g(a81.k kVar) {
        if (kVar != null) {
            try {
                m2.j("MicroMsg.AppBrandNetworkWebSocket", "try to close socket", null);
                kVar.close();
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandNetworkWebSocket", e16, "Exception: send error", new Object[0]);
                j(kVar);
            }
            i(kVar);
        }
    }

    public final void h(a81.k kVar) {
        if (kVar == null) {
            return;
        }
        synchronized (this.f268820a) {
            if ("0".equals(kVar.getTaskId())) {
                this.f268820a.clear();
            }
            this.f268820a.add(kVar);
        }
    }

    public final synchronized void i(a81.k kVar) {
        if (kVar == null) {
            return;
        }
        synchronized (this.f268820a) {
            this.f268820a.remove(kVar);
        }
    }

    public final void j(a81.k kVar) {
        if (kVar == null) {
            return;
        }
        Timer timerC = kVar.c();
        m2.j("MicroMsg.AppBrandNetworkWebSocket", "try to stop connectTimer", null);
        if (timerC != null) {
            timerC.cancel();
            kVar.b(null);
        }
    }

    @Override // a81.i
    public void release() {
        g(a("0"));
    }
}
