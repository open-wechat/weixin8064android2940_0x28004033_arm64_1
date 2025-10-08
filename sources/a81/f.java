package a81;

import com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.websocket.WcWss;
import com.tencent.websocket.WssConfig;
import ia1.j0;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
import java.util.Timer;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes8.dex */
public class f implements k {

    /* renamed from: d, reason: collision with root package name */
    public final String f1560d;

    /* renamed from: e, reason: collision with root package name */
    public final String f1561e;

    /* renamed from: f, reason: collision with root package name */
    public final URI f1562f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f1563g;

    /* renamed from: m, reason: collision with root package name */
    public final WssConfig f1566m;

    /* renamed from: n, reason: collision with root package name */
    public String f1567n;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f1570q;

    /* renamed from: r, reason: collision with root package name */
    public j f1571r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.websocket.a f1572s;

    /* renamed from: u, reason: collision with root package name */
    public final X509TrustManager f1574u;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f1564h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f1565i = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public int f1568o = -1;

    /* renamed from: p, reason: collision with root package name */
    public Timer f1569p = null;

    /* renamed from: t, reason: collision with root package name */
    public e f1573t = e.NOT_YET_CONNECTED;

    public f(String str, String str2, URI uri, Map map, WssConfig wssConfig, ArrayList arrayList, ia1.a aVar) {
        this.f1560d = str;
        this.f1561e = str2;
        this.f1562f = uri;
        this.f1563g = map;
        this.f1566m = wssConfig;
        this.f1570q = arrayList;
        this.f1574u = j0.q(aVar);
        if (map == null) {
            m2.e("MicroMsg.AppBrandWcWssSocket", "header is null", null);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f1564h.add(entry.getKey());
            this.f1565i.add(entry.getValue());
        }
    }

    public static od1.e f(f fVar, int i16, String[] strArr, String[] strArr2) {
        int i17 = 0;
        if (i16 != 1) {
            fVar.getClass();
            if (i16 != 2) {
                m2.s("MicroMsg.AppBrandWcWssSocket", "buildHandshake unknow type:%s", Integer.valueOf(i16));
                return null;
            }
            od1.d dVar = new od1.d();
            if (strArr == null || strArr2 == null) {
                m2.s("MicroMsg.AppBrandWcWssSocket", "buildHandshake header args is null type:%s", Integer.valueOf(i16));
                return dVar;
            }
            if (strArr.length != strArr2.length) {
                m2.s("MicroMsg.AppBrandWcWssSocket", "buildHandshake headerKey != headerValue type:%s", Integer.valueOf(i16));
                return dVar;
            }
            while (i17 < strArr.length) {
                dVar.b(strArr[i17], strArr2[i17]);
                i17++;
            }
            return dVar;
        }
        URI uri = fVar.f1562f;
        String path = uri.getPath();
        String query = uri.getQuery();
        if (path == null || path.length() == 0) {
            path = "/";
        }
        if (query != null) {
            path = path + "?" + query;
        }
        int port = uri.getPort();
        if (port == -1) {
            String scheme = uri.getScheme();
            if (scheme.equals("wss")) {
                port = h1.CTRL_INDEX;
            } else if (scheme.equals("ws")) {
                port = 80;
            } else {
                m2.e("MicroMsg.AppBrandWcWssSocket", "getPort unkonow scheme:%s", scheme);
            }
        }
        String host = (port == -1 || port == 80) ? uri.getHost() : uri.getHost() + ":" + port;
        od1.c cVar = new od1.c();
        if (path == null) {
            m2.j("MicroMsg.AppBrandNetWork.HandshakeImpl1Client", "http resource descriptor must not be null", null);
        } else {
            cVar.f317962b = path;
        }
        cVar.b("Host", host);
        if (strArr == null || strArr2 == null) {
            m2.j("MicroMsg.AppBrandWcWssSocket", "buildHandshake header args is null type:%s", Integer.valueOf(i16));
            Map map = fVar.f1563g;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    cVar.b((String) entry.getKey(), (String) entry.getValue());
                }
            } else {
                m2.s("MicroMsg.AppBrandWcWssSocket", "buildHandshake mHeaders is null type:%s", Integer.valueOf(i16));
            }
        } else if (strArr.length == strArr2.length) {
            while (i17 < strArr.length) {
                cVar.b(strArr[i17], strArr2[i17]);
                i17++;
            }
            m2.j("MicroMsg.AppBrandWcWssSocket", "buildHandshake headerKey.length:%s, type:%s", Integer.valueOf(strArr.length), Integer.valueOf(i16));
        } else {
            m2.s("MicroMsg.AppBrandWcWssSocket", "buildHandshake headerKey != headerValue type:%s", Integer.valueOf(i16));
        }
        return cVar;
    }

    @Override // a81.k
    public void a(String str, int i16) {
        m2.j("MicroMsg.AppBrandWcWssSocket", "close reason:%s,code:%s", str, Integer.valueOf(i16));
        int i17 = this.f1568o;
        if (i17 < 0) {
            ((a) this.f1571r).a("error socket id");
            return;
        }
        e eVar = this.f1573t;
        e eVar2 = e.CLOSING;
        if (eVar != eVar2 && eVar != e.CLOSED) {
            this.f1573t = eVar2;
        }
        WcWss.closeSocket(this.f1560d, i17, i16, str);
    }

    @Override // a81.k
    public void b(Timer timer) {
        this.f1569p = timer;
    }

    @Override // a81.k
    public Timer c() {
        return this.f1569p;
    }

    @Override // a81.k
    public void close() {
        m2.j("MicroMsg.AppBrandWcWssSocket", "close", null);
        a("default_close", 1000);
    }

    @Override // a81.k
    public void d(String str) {
        m2.j("MicroMsg.AppBrandWcWssSocket", "send text", null);
        if (this.f1568o < 0) {
            ((a) this.f1571r).a("error socket id");
            return;
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(str.getBytes("UTF8"));
            byte[] bArr = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr);
            WcWss.sendBuffer(this.f1560d, this.f1568o, bArr, true);
        } catch (UnsupportedEncodingException e16) {
            m2.n("MicroMsg.AppBrandWcWssSocket", e16, "unsupport encoding UnsupportedEncodingException", new Object[0]);
            ((a) this.f1571r).a("unsupport encoding");
        }
    }

    @Override // a81.k
    public void e(ByteBuffer byteBuffer) {
        m2.j("MicroMsg.AppBrandWcWssSocket", "send bytes", null);
        if (this.f1568o < 0) {
            ((a) this.f1571r).a("error socket id");
            return;
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        WcWss.sendBuffer(this.f1560d, this.f1568o, bArr, false);
    }

    @Override // a81.k
    public String getTaskId() {
        return this.f1567n;
    }

    @Override // a81.k
    public boolean isOpen() {
        return this.f1573t == e.OPEN;
    }
}
