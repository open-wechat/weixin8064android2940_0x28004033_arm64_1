package a81;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.websocket.WcWss;
import com.tencent.websocket.WssConfig;
import ia1.j0;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import org.json.JSONObject;
import u51.o;
import ue.a0;

/* loaded from: classes8.dex */
public class c implements i {

    /* renamed from: b, reason: collision with root package name */
    public final String f1551b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1552c;

    /* renamed from: d, reason: collision with root package name */
    public final ia1.a f1553d;

    public c(ia1.a aVar) {
        this.f1551b = aVar.B;
        this.f1552c = aVar.f268701n;
        this.f1553d = aVar;
    }

    @Override // a81.i
    public k a(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = i.f1575a;
        synchronized (arrayList) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                if (str.equals(kVar.getTaskId())) {
                    return kVar;
                }
            }
            return null;
        }
    }

    @Override // a81.i
    public void b(k kVar, ByteBuffer byteBuffer) {
        if (kVar != null) {
            kVar.e(byteBuffer);
        }
    }

    @Override // a81.i
    public void c(k kVar, int i16, String str) {
        if (kVar != null) {
            try {
                m2.j("MicroMsg.AppBrandNetworkWcWssSocket", "try to close socket code:%d,reason:%s", Integer.valueOf(i16), str);
                kVar.a(str, i16);
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandNetworkWcWssSocket", e16, "send error Exception", new Object[0]);
            }
            h(kVar);
        }
    }

    @Override // a81.i
    public void d(k kVar, String str) {
        if (kVar != null) {
            kVar.d(str);
        }
    }

    @Override // a81.i
    public void e(String str, String str2, int i16, int i17, JSONObject jSONObject, Map map, h hVar) throws Throwable {
        h hVar2;
        String str3;
        ArrayList arrayList = i.f1575a;
        synchronized (arrayList) {
            try {
                if (arrayList.size() >= this.f1552c) {
                    ((o) hVar).b("max connected");
                    m2.j("MicroMsg.AppBrandNetworkWcWssSocket", "max connected mTaskList.size():%d,mMaxWebsocketConnect:%d", Integer.valueOf(arrayList.size()), Integer.valueOf(this.f1552c));
                    return;
                }
                String strOptString = jSONObject.optString("url");
                try {
                    URI uri = new URI(strOptString);
                    boolean zOptBoolean = jSONObject.optBoolean("tcpNoDelay", false);
                    boolean zOptBoolean2 = jSONObject.optBoolean("perMessageDeflate", false);
                    map.put("User-Agent", this.f1551b);
                    String strZ = j0.z(jSONObject);
                    if (!x8.K0(strZ)) {
                        m2.j("MicroMsg.AppBrandNetworkWcWssSocket", "protocols %s", strZ);
                        map.put("Sec-WebSocket-Protocol", strZ);
                    }
                    String strJ = j0.j(uri);
                    if (!x8.K0(strJ)) {
                        m2.j("MicroMsg.AppBrandNetworkWcWssSocket", "Origin %s", strJ);
                        map.put("Origin", strJ);
                    }
                    boolean zD = a0.d(strOptString, "ws://");
                    m2.j("MicroMsg.AppBrandNetworkWcWssSocket", "connectSocket, taskId=%s, url= %s, appType = %d, timeout = %d, tcpNoDelay = %b, skipDimain = %b, perMessageDeflate = %b", str2, strOptString, Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(zOptBoolean), Boolean.valueOf(zD), Boolean.valueOf(zOptBoolean2));
                    try {
                        f fVar = new f(str, strOptString, uri, map, new WssConfig(i17, i17, zOptBoolean, zD, i16, zOptBoolean2), new ArrayList(), this.f1553d);
                        str3 = strOptString;
                        hVar2 = hVar;
                        try {
                            a aVar = new a(this, str2, fVar, hVar, str3);
                            m2.j("MicroMsg.AppBrandWcWssSocket", "setCallBack", null);
                            fVar.f1571r = aVar;
                            fVar.f1572s = new d(fVar);
                            fVar.f1567n = str2;
                            if (!a0.d(str3, "ws://") && !a0.d(str3, "wss://")) {
                                m2.s("MicroMsg.AppBrandNetworkWcWssSocket", "url error: %s not ws:// or wss://", str3);
                                ((o) hVar2).b("url not ws or wss");
                                return;
                            }
                            Timer timer = new Timer("AppWcSocket");
                            b bVar = new b(this, fVar, hVar2, timer);
                            synchronized (arrayList) {
                                if ("0".equals(fVar.f1567n)) {
                                    arrayList.clear();
                                }
                                arrayList.add(fVar);
                            }
                            fVar.f1569p = timer;
                            timer.schedule(bVar, i17);
                            m2.j("MicroMsg.AppBrandWcWssSocket", "connect", null);
                            if (fVar.f1563g == null) {
                                ((a) fVar.f1571r).a("header is null");
                                return;
                            }
                            int iA = WcWss.a(fVar.f1572s, fVar.f1560d, fVar.f1561e, fVar.f1564h.toArray(), fVar.f1565i.toArray(), null, fVar.f1566m, fVar.f1570q.toArray());
                            fVar.f1568o = iA;
                            if (iA < 0) {
                                ((a) fVar.f1571r).a("call connect fail code:" + fVar.f1568o);
                            }
                            m2.j("MicroMsg.AppBrandWcWssSocket", "connect mWcWssId:%s", Integer.valueOf(fVar.f1568o));
                        } catch (Exception e16) {
                            e = e16;
                            m2.n("MicroMsg.AppBrandNetworkWcWssSocket", e, "Exception: url %s", str3);
                            ((o) hVar2).c(e.getMessage());
                        }
                    } catch (Exception e17) {
                        e = e17;
                        hVar2 = hVar;
                        str3 = strOptString;
                    }
                } catch (Exception e18) {
                    m2.n("MicroMsg.AppBrandNetworkWcWssSocket", e18, "connect fail Exception", new Object[0]);
                    ((o) hVar).b("url not well format");
                }
            } catch (Throwable th6) {
                th = th6;
                while (true) {
                    try {
                        throw th;
                    } catch (Throwable th7) {
                        th = th7;
                    }
                }
            }
        }
    }

    @Override // a81.i
    public boolean f(k kVar) {
        if (kVar != null) {
            return kVar.isOpen();
        }
        return false;
    }

    @Override // a81.i
    public void g(k kVar) {
        if (kVar != null) {
            try {
                m2.j("MicroMsg.AppBrandNetworkWcWssSocket", "try to close socket", null);
                kVar.close();
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandNetworkWcWssSocket", e16, "send error Exception", new Object[0]);
                i(kVar);
            }
            h(kVar);
        }
    }

    public final synchronized void h(k kVar) {
        if (kVar == null) {
            return;
        }
        ArrayList arrayList = i.f1575a;
        synchronized (arrayList) {
            arrayList.remove(kVar);
        }
    }

    public final void i(k kVar) {
        if (kVar == null) {
            return;
        }
        Timer timerC = kVar.c();
        m2.j("MicroMsg.AppBrandNetworkWcWssSocket", "try to stop connectTimer", null);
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
