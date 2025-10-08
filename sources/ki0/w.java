package ki0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ph5.n0;
import qb2.nc;
import v52.g5;
import y62.ms;
import zd2.d4;

/* loaded from: classes3.dex */
public class w {

    /* renamed from: e, reason: collision with root package name */
    public x f289683e;

    /* renamed from: b, reason: collision with root package name */
    public int f289680b = 1;

    /* renamed from: c, reason: collision with root package name */
    public int f289681c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f289679a = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final Map f289682d = new ConcurrentHashMap();

    public w(u uVar) {
    }

    public static w c() {
        return v.f289678a;
    }

    public void a(t tVar) {
        if (tVar != null) {
            qh0.g gVar = qh0.g.f336979a;
            sh0.g gVar2 = qh0.g.f336980b;
            String str = tVar.f289670d;
            ((g5) gVar2).getClass();
            d4 d4Var = (d4) nc.f334681a.i(d4.class);
            int iIntValue = 0;
            if (d4Var != null) {
                List list = d4Var.A;
                kotlin.jvm.internal.o.f(list, "<get-linkMicUserInfoList>(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (kotlin.jvm.internal.o.b(((xd2.p) obj).f422719a, str)) {
                        arrayList.add(obj);
                    }
                }
                xd2.p pVar = (xd2.p) n0.Y(arrayList, 0);
                Integer numValueOf = pVar != null ? Integer.valueOf(pVar.f422741w) : null;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                }
            }
            m2.j("MicroMsg.RemoteUserConfigHelper", "addRemoteUser: userName:" + tVar.f289670d + " seatPosition: " + iIntValue, null);
            tVar.f289677n = iIntValue;
        }
        f();
        this.f289679a.add(tVar);
        g();
    }

    public void b() {
        StringBuilder sb6 = new StringBuilder("clear mRemoteUserConfigList size: ");
        ArrayList arrayList = this.f289679a;
        sb6.append(arrayList.size());
        m2.j("MicroMsg.RemoteUserConfigHelper", sb6.toString(), null);
        f();
        arrayList.clear();
        g();
    }

    public t d(String str) {
        Iterator it = this.f289679a.iterator();
        while (it.hasNext()) {
            t tVar = (t) it.next();
            if (str.equals(tVar.f289670d)) {
                return tVar;
            }
        }
        return null;
    }

    public List e() {
        return this.f289679a;
    }

    public final void f() {
        x xVar = this.f289683e;
        if (xVar != null) {
            int size = this.f289679a.size();
            ms msVar = (ms) xVar;
            msVar.getClass();
            m2.j("TRTCPerformanceDetector", "notifyRemoteUserSizeBeforeChange: size: " + size, null);
            if (msVar.N3()) {
                msVar.f431285o = 0;
                msVar.f431286p = 0;
                msVar.f431287q = 0;
                w wVar = v.f289678a;
                msVar.f431285o = wVar.f289679a.size();
                ArrayList arrayList = wVar.f289679a;
                kotlin.jvm.internal.o.f(arrayList, "getRemoteUserConfigList(...)");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((t) it.next()).f289672f) {
                        msVar.f431286p++;
                    } else {
                        msVar.f431287q++;
                    }
                }
                m2.j("TRTCPerformanceDetector", "updateMicSize micTotalSize: " + msVar.f431285o + " micVideoSize: " + msVar.f431286p + " micAudioSize: " + msVar.f431287q + ' ', null);
                msVar.O3();
            }
        }
    }

    public final void g() {
        x xVar = this.f289683e;
        if (xVar != null) {
            int size = this.f289679a.size();
            ms msVar = (ms) xVar;
            m2.j("TRTCPerformanceDetector", "notifyRemoteUserSizeChange size: " + size, null);
            if (msVar.N3() && size > 0) {
                m2.j("TRTCPerformanceDetector", "onPerformanceStart performanceEnable: " + msVar.N3(), null);
                if (msVar.N3()) {
                    msVar.f431288r = true;
                    ac5.d dVar = (ac5.d) ((oh5.n) msVar.f431284n).getValue();
                    if (dVar != null) {
                        dVar.start();
                    }
                }
            }
        }
    }

    public void h(String str) {
        m2.j("MicroMsg.RemoteUserConfigHelper", "removeRemoteUser: target userName:" + str, null);
        f();
        Iterator it = this.f289679a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (str.equals(((t) it.next()).f289670d)) {
                m2.j("MicroMsg.RemoteUserConfigHelper", "removeRemoteUser: find userName:" + str + ", remove", null);
                it.remove();
                break;
            }
        }
        g();
    }

    public void i(String str) {
        int i16;
        m2.j("MicroMsg.RemoteUserConfigHelper", "setCurrentSessionId: sessionId:" + str, null);
        if (str != null) {
            Iterator it = this.f289679a.iterator();
            while (it.hasNext()) {
                t tVar = (t) it.next();
                try {
                    i16 = Integer.parseInt(tVar.f289675i);
                } catch (NumberFormatException unused) {
                    i16 = 0;
                }
                j(str, tVar.f289670d, i16, tVar.f289676m);
            }
        }
    }

    public void j(String str, String str2, int i16, boolean z16) {
        m2.j("MicroMsg.RemoteUserConfigHelper", "updateCacheUserInfoMap: sessionId:" + str + ", userId:" + str2 + ", roomId:" + i16 + ", isAnchor:" + z16, null);
        if (str == null || str2 == null) {
            return;
        }
        Map map = this.f289682d;
        Map concurrentHashMap = (Map) ((ConcurrentHashMap) map).get(str);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap();
        }
        t tVar = new t("");
        tVar.f289675i = i16 + "";
        tVar.f289676m = z16;
        concurrentHashMap.put(str2, tVar);
        ((ConcurrentHashMap) map).put(str, concurrentHashMap);
    }
}
