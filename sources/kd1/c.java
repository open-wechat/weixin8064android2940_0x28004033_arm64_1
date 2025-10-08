package kd1;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1;
import com.tencent.mm.sdk.platformtools.m2;
import de5.d;
import de5.g;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.charset.CodingErrorAction;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import jd1.e;
import jd1.f;
import jd1.h;
import rd5.t0;

/* loaded from: classes8.dex */
public abstract class c extends f implements Runnable, d, g, e {

    /* renamed from: e, reason: collision with root package name */
    public final URI f288425e;

    /* renamed from: f, reason: collision with root package name */
    public final jd1.g f288426f;

    /* renamed from: h, reason: collision with root package name */
    public InputStream f288428h;

    /* renamed from: i, reason: collision with root package name */
    public OutputStream f288429i;

    /* renamed from: n, reason: collision with root package name */
    public Runnable f288431n;

    /* renamed from: o, reason: collision with root package name */
    public final Map f288432o;

    /* renamed from: r, reason: collision with root package name */
    public final int f288435r;

    /* renamed from: s, reason: collision with root package name */
    public String f288436s;

    /* renamed from: u, reason: collision with root package name */
    public Future f288438u;

    /* renamed from: g, reason: collision with root package name */
    public Socket f288427g = null;

    /* renamed from: m, reason: collision with root package name */
    public final Proxy f288430m = Proxy.NO_PROXY;

    /* renamed from: p, reason: collision with root package name */
    public final CountDownLatch f288433p = new CountDownLatch(1);

    /* renamed from: q, reason: collision with root package name */
    public final CountDownLatch f288434q = new CountDownLatch(1);

    /* renamed from: t, reason: collision with root package name */
    public Timer f288437t = null;

    public c(URI uri, ld1.b bVar, Map map, int i16) {
        this.f288425e = null;
        this.f288426f = null;
        this.f288435r = 0;
        if (uri == null) {
            throw new IllegalArgumentException();
        }
        if (bVar == null) {
            throw new IllegalArgumentException("null as draft is permitted for `WebSocketServer` only!");
        }
        this.f288425e = uri;
        this.f288432o = map;
        this.f288435r = i16;
        this.f288426f = new jd1.g(this, bVar);
        this.f279331d = false;
    }

    public static void h(c cVar) {
        cVar.getClass();
        try {
            Socket socket = cVar.f288427g;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e16) {
            cVar.l(e16);
        }
    }

    private int j() {
        URI uri = this.f288425e;
        int port = uri.getPort();
        if (port != -1) {
            return port;
        }
        String scheme = uri.getScheme();
        if (scheme.equals("wss")) {
            return h1.CTRL_INDEX;
        }
        if (scheme.equals("ws")) {
            return 80;
        }
        throw new RuntimeException("unkonow scheme".concat(scheme));
    }

    public void a(String str, int i16) {
        if (this.f288431n != null) {
            this.f288426f.a(i16, str, false);
        }
    }

    public void b(Timer timer) {
        this.f288437t = timer;
    }

    public Timer c() {
        return this.f288437t;
    }

    public void close() {
        if (this.f288431n != null) {
            this.f288426f.a(1000, "", false);
        }
    }

    public void d(String str) {
        jd1.g gVar = this.f288426f;
        if (str == null) {
            gVar.getClass();
            m2.j("MicroMsg.AppBrandNetWork.WebSocketImpl", "Cannot send 'null' data to a WebSocketImpl.", null);
            return;
        }
        ((ld1.d) gVar.f279337h).getClass();
        nd1.f fVar = new nd1.f();
        try {
            fVar.f310107c = ByteBuffer.wrap(pd1.c.b(str));
        } catch (md1.b e16) {
            m2.e("MicroMsg.AppBrandNetWork.Draft_10", "createFrames setPayload exception" + e16.toString(), null);
        }
        fVar.f310105a = true;
        fVar.f310106b = nd1.d.TEXT;
        gVar.g(Collections.singletonList(fVar));
    }

    public void e(ByteBuffer byteBuffer) {
        jd1.g gVar = this.f288426f;
        if (byteBuffer == null) {
            gVar.getClass();
            m2.j("MicroMsg.AppBrandNetWork.WebSocketImpl", "Cannot send 'null' data to a WebSocketImpl.", null);
            return;
        }
        ((ld1.d) gVar.f279337h).getClass();
        nd1.f fVar = new nd1.f();
        try {
            fVar.f310107c = byteBuffer;
        } catch (md1.b e16) {
            m2.e("MicroMsg.AppBrandNetWork.Draft_10", "createFrames setPayload exception" + e16.toString(), null);
        }
        fVar.f310105a = true;
        fVar.f310106b = nd1.d.BINARY;
        gVar.g(Collections.singletonList(fVar));
    }

    @Override // de5.d
    public void f(Future future) {
        this.f288438u = future;
    }

    @Override // de5.g
    public String getKey() {
        return "WebsocketWriteThread";
    }

    public String getTaskId() {
        return this.f288436s;
    }

    public void i() {
        if (this.f288431n != null) {
            m2.j("MicroMsg.AppBrandNetWork.WebSocketClient", "WebSocketClient objects are not reuseable", null);
            return;
        }
        this.f288431n = this;
        ((t0) t0.f344539d).g(this.f288431n);
    }

    public boolean isOpen() {
        return this.f288426f.f279335f == jd1.c.OPEN;
    }

    public abstract void k(int i16, String str, boolean z16);

    public abstract void l(Exception exc);

    public abstract void m(nd1.e eVar);

    public abstract void n(String str);

    public abstract void o(ByteBuffer byteBuffer);

    public abstract void p(od1.g gVar);

    public final void q(e eVar, int i16, String str, boolean z16) throws IOException {
        this.f288433p.countDown();
        this.f288434q.countDown();
        Future future = this.f288438u;
        if (future != null) {
            future.cancel(false);
        }
        Runnable runnable = this.f288431n;
        if (runnable != null && (runnable instanceof b)) {
            ((b) runnable).f288423d = true;
        }
        try {
            Socket socket = this.f288427g;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e16) {
            l(e16);
        }
        k(i16, str, z16);
    }

    public final void r() throws UnsupportedEncodingException, md1.d {
        byte[] bytes;
        URI uri = this.f288425e;
        String rawPath = uri.getRawPath();
        String rawQuery = uri.getRawQuery();
        if (rawPath == null || rawPath.length() == 0) {
            rawPath = "/";
        }
        if (rawQuery != null) {
            rawPath = rawPath + "?" + rawQuery;
        }
        int iJ = j();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(uri.getHost());
        sb6.append(iJ != 80 ? ":" + iJ : "");
        String string = sb6.toString();
        od1.c cVar = new od1.c();
        if (rawPath == null) {
            m2.j("MicroMsg.AppBrandNetWork.HandshakeImpl1Client", "http resource descriptor must not be null", null);
        } else {
            cVar.f317962b = rawPath;
        }
        cVar.b("Host", string);
        Map map = this.f288432o;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                cVar.b((String) entry.getKey(), (String) entry.getValue());
            }
        }
        jd1.g gVar = this.f288426f;
        h hVar = gVar.f279336g;
        od1.b bVarD = gVar.f279337h.d(cVar);
        gVar.f279341o = bVarD;
        if (cVar.f317962b == null) {
            return;
        }
        try {
            hVar.g(gVar, bVarD);
            ld1.b bVar = gVar.f279337h;
            od1.e eVar = gVar.f279341o;
            bVar.getClass();
            StringBuilder sb7 = new StringBuilder(100);
            if (eVar instanceof od1.a) {
                sb7.append("GET ");
                sb7.append(((od1.c) eVar).f317962b);
                sb7.append(" HTTP/1.1");
            } else if (eVar instanceof od1.g) {
                sb7.append("HTTP/1.1 101 " + ((od1.d) ((od1.g) eVar)).f317964c);
            } else {
                sb7.append("GET ");
                sb7.append(((od1.c) eVar).f317962b);
                sb7.append(" HTTP/1.1");
                m2.e("MicroMsg.AppBrandNetWork.Draft", "unknow role", null);
            }
            sb7.append(APLogFileUtil.SEPARATOR_LINE);
            od1.f fVar = (od1.f) eVar;
            for (String str : Collections.unmodifiableSet(fVar.f317965a.keySet())) {
                String strA = fVar.a(str);
                sb7.append(str);
                sb7.append(": ");
                sb7.append(strA);
                sb7.append(APLogFileUtil.SEPARATOR_LINE);
            }
            sb7.append(APLogFileUtil.SEPARATOR_LINE);
            String string2 = sb7.toString();
            CodingErrorAction codingErrorAction = pd1.c.f326637a;
            try {
                bytes = string2.getBytes("ASCII");
            } catch (UnsupportedEncodingException e16) {
                m2.e("MicroMsg.AppBrandNetWork.Charsetfunctions", e16.toString(), null);
                bytes = new byte[0];
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + 0);
            byteBufferAllocate.put(bytes);
            byteBufferAllocate.flip();
            Iterator it = Collections.singletonList(byteBufferAllocate).iterator();
            while (it.hasNext()) {
                gVar.f279333d.add((ByteBuffer) it.next());
                gVar.f279336g.getClass();
            }
        } catch (RuntimeException e17) {
            ((c) hVar).l(e17);
            throw new md1.d("rejected because of" + e17);
        } catch (md1.b unused) {
            throw new md1.d("Handshake data rejected by client.");
        }
    }

    @Override // java.lang.Runnable
    public void run() throws md1.b, IOException {
        int i16;
        try {
            Socket socket = this.f288427g;
            if (socket == null) {
                this.f288427g = new Socket(this.f288430m);
            } else if (socket.isClosed()) {
                throw new IOException();
            }
            this.f288427g.setTcpNoDelay(this.f279331d);
            if (!this.f288427g.isBound()) {
                this.f288427g.connect(new InetSocketAddress(this.f288425e.getHost(), j()), this.f288435r);
            }
            this.f288428h = this.f288427g.getInputStream();
            this.f288429i = this.f288427g.getOutputStream();
            r();
            this.f288431n = new b(this, null);
            ((t0) t0.f344539d).g(this.f288431n);
            int i17 = jd1.g.f279332s;
            byte[] bArr = new byte[16384];
            while (true) {
                try {
                    jd1.c cVar = this.f288426f.f279335f;
                    boolean z16 = true;
                    if (cVar == jd1.c.CLOSING) {
                        break;
                    }
                    if (cVar != jd1.c.CLOSED) {
                        z16 = false;
                    }
                    if (z16 || (i16 = this.f288428h.read(bArr)) == -1) {
                        break;
                    } else {
                        this.f288426f.c(ByteBuffer.wrap(bArr, 0, i16));
                    }
                } catch (IOException unused) {
                    this.f288426f.e();
                    return;
                } catch (RuntimeException e16) {
                    l(e16);
                    this.f288426f.b(1006, e16.getMessage(), false);
                    return;
                }
            }
            this.f288426f.e();
        } catch (Exception e17) {
            this.f288426f.b(-1, e17.getMessage(), false);
        }
    }

    public void s(Socket socket) {
        if (this.f288427g != null) {
            m2.j("MicroMsg.AppBrandNetWork.WebSocketClient", "socket has already been set", null);
        } else {
            this.f288427g = socket;
        }
    }
}
