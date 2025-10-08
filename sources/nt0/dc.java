package nt0;

import android.content.Context;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;

/* loaded from: classes9.dex */
public class dc implements com.tencent.mm.modelbase.i1 {

    /* renamed from: d */
    public final Map f314179d = new HashMap();

    /* renamed from: e */
    public final Map f314180e = new HashMap();

    /* renamed from: f */
    public final Map f314181f = new HashMap();

    /* renamed from: g */
    public final Map f314182g = new ConcurrentHashMap();

    @Override // com.tencent.mm.modelbase.t0
    public void S6(com.tencent.mm.modelbase.r0 r0Var) {
        String str;
        List list;
        if (r0Var == null || (str = r0Var.f66661d) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SysCmdMsgExtension", "delete subType:%s, msgId:%s", str, r0Var.f66662e);
        String str2 = r0Var.f66661d;
        Map map = this.f314180e;
        synchronized (map) {
            list = (List) ((HashMap) map).get(str2);
        }
        Iterable iterableAll = ((zq.c) zq.g.f(ac.class)).all();
        if ((list == null || list.isEmpty()) && !((zq.e) iterableAll).iterator().hasNext()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SysCmdMsgExtension", "listener list is empty, return now", null);
            return;
        }
        Iterator it = ((zq.e) iterableAll).iterator();
        while (it.hasNext()) {
            zq.q qVar = (zq.q) it.next();
            if (qVar.hasNoKeys() || qVar.hasKey(str2)) {
                ac acVar = (ac) qVar.get();
                if (acVar != null) {
                    acVar.U0(r0Var);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SysCmdMsgExtension", "%s returns null, skip notifying.", qVar);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SysCmdMsgExtension", "listener list size is %d", Integer.valueOf(list.size()));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            ((bc) it5.next()).U0(r0Var);
        }
    }

    public void b(String str, bc bcVar, boolean z16) {
        List linkedList;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || bcVar == null) {
            return;
        }
        Map map = z16 ? this.f314180e : this.f314179d;
        synchronized (map) {
            linkedList = (List) map.get(str);
            if (linkedList == null) {
                linkedList = new LinkedList();
                map.put(str, linkedList);
            }
        }
        synchronized (linkedList) {
            if (!linkedList.contains(bcVar)) {
                linkedList.add(bcVar);
            }
        }
    }

    public void f(String str, r53.o3 o3Var) {
        List linkedList;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || o3Var == null) {
            return;
        }
        synchronized (this.f314181f) {
            linkedList = (List) ((HashMap) this.f314181f).get(str);
            if (linkedList == null) {
                linkedList = new LinkedList();
                ((HashMap) this.f314181f).put(str, linkedList);
            }
        }
        synchronized (linkedList) {
            if (!linkedList.contains(o3Var)) {
                linkedList.add(o3Var);
            }
        }
    }

    public final void l(String str, com.tencent.mm.modelbase.p0 p0Var, boolean z16) throws Throwable {
        List list;
        Map map = z16 ? this.f314180e : this.f314179d;
        synchronized (map) {
            list = (List) map.get(str);
        }
        boolean z17 = false;
        if (z16) {
            Iterable iterableAll = ((zq.c) zq.g.f(ac.class)).all();
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            Iterator it = ((zq.e) iterableAll).iterator();
            while (it.hasNext()) {
                zq.q qVar = (zq.q) it.next();
                if (!zq.g.e(context, qVar)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SysCmdMsgExtension", "Listener (%s) is not registered in current process.", qVar);
                } else if (qVar.hasNoKeys() || qVar.hasKey(str)) {
                    ac acVar = (ac) qVar.get();
                    if (acVar != null) {
                        acVar.D0(p0Var);
                        if (!z17) {
                            z17 = true;
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SysCmdMsgExtension", "%s returns null, skip notifying.", qVar);
                    }
                }
            }
        } else {
            Iterator it5 = ((zq.e) ((zq.c) zq.g.f(zb.class)).all()).iterator();
            while (it5.hasNext()) {
                zq.q qVar2 = (zq.q) it5.next();
                if (qVar2.hasKey(str)) {
                    ((i43.p) ((zb) qVar2.get())).getClass();
                    String strG = yy0.j1.g(p0Var.f66635a.f395287h);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendSysCmdMsgListener", "MassSendTopConfXml:" + strG, null);
                    h43.k0.fa().d(strG);
                    h43.k0.fa().a();
                    h43.a0 a0VarFa = h43.k0.fa();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    a0VarFa.getClass();
                    n8.b().q().w(102409, Long.valueOf(jCurrentTimeMillis));
                }
            }
        }
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SysCmdMsgExtension", "listener list is empty, return now", null);
            if (!z16 || z17) {
                return;
            }
            v55.q0.c(com.tencent.mm.app.z.f51272c, str);
            return;
        }
        boolean z18 = z16 ? true : z17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SysCmdMsgExtension", "listener list size is %d", Integer.valueOf(list.size()));
        Iterator it6 = list.iterator();
        while (it6.hasNext()) {
            ((bc) it6.next()).D0(p0Var);
        }
        if (z18) {
            return;
        }
        v55.q0.c(com.tencent.mm.app.z.f51272c, str);
    }

    public void n(String str, bc bcVar, boolean z16) {
        List list;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || bcVar == null) {
            return;
        }
        Map map = z16 ? this.f314180e : this.f314179d;
        synchronized (map) {
            list = (List) map.get(str);
        }
        if (list != null) {
            synchronized (list) {
                list.remove(bcVar);
            }
        }
    }

    public void o(String str, r53.o3 o3Var) {
        List list;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || o3Var == null) {
            return;
        }
        synchronized (this.f314181f) {
            list = (List) ((HashMap) this.f314181f).get(str);
        }
        if (list != null) {
            synchronized (list) {
                list.remove(o3Var);
            }
        }
    }

    @Override // com.tencent.mm.modelbase.t0
    public com.tencent.mm.modelbase.q0 v5(com.tencent.mm.modelbase.p0 p0Var) {
        Map mapC;
        String str;
        List list;
        wq4.b4 b4Var = p0Var.f66635a;
        int i16 = b4Var.f395286g;
        if (i16 == 10001) {
            l(yy0.j1.g(b4Var.f395284e), p0Var, false);
            ql3.f.INSTANCE.kvStat(10395, String.valueOf(b4Var.f395294r));
            return null;
        }
        if (i16 != 10002) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SysCmdMsgExtension", "cmdAM msgType is %d, ignore, return now", Integer.valueOf(i16));
            return null;
        }
        String strG = yy0.j1.g(b4Var.f395287h);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strG)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SysCmdMsgExtension", "null msg content", null);
            return null;
        }
        if (strG.startsWith("~SEMI_XML~")) {
            mapC = com.tencent.mm.sdk.platformtools.r7.a(strG);
            if (mapC == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SysCmdMsgExtension", "SemiXml values is null, msgContent %s", strG);
                return null;
            }
            str = "brand_service";
        } else {
            int iIndexOf = strG.indexOf("<sysmsg");
            if (iIndexOf != -1) {
                mapC = com.tencent.mm.sdk.platformtools.da.c(strG.substring(iIndexOf), "sysmsg", null);
                if (mapC == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SysCmdMsgExtension", "XmlParser values is null, msgContent %s", strG);
                    return null;
                }
                str = (String) mapC.get(".sysmsg.$type");
            } else {
                int iIndexOf2 = strG.indexOf("<appmsg");
                if (iIndexOf2 == -1) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SysCmdMsgExtension", "msgContent not start with <sysmsg or <appmsg", null);
                    return null;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SysCmdMsgExtension", "msgContent start with <appmsg", null);
                mapC = com.tencent.mm.sdk.platformtools.da.c(strG.substring(iIndexOf2), "appmsg", null);
                if (mapC == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SysCmdMsgExtension", "XmlParser values is null, msgContent %s", strG);
                    return null;
                }
                str = (String) mapC.get(".appmsg.title");
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SysCmdMsgExtension", "recieve a syscmd_newxml %s subType %s", strG, str);
        if (str != null) {
            boolean z16 = nl.w.f312609a;
            nl.w.d("MicroMsg.NotifyPowerInspector", "noteAddXmlMsgType: type=".concat(str));
            if (com.tencent.mm.sdk.platformtools.a3.q() && AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
                nl.y yVar = nl.w.f312620l;
                if (yVar.b() || !nl.w.f312610b) {
                    yVar.c(str);
                }
            }
            l(str, p0Var, true);
            synchronized (this.f314181f) {
                list = (List) ((HashMap) this.f314181f).get(str);
            }
            Iterable iterableAll = ((zq.c) zq.g.f(r53.b4.class)).all();
            if ((list == null || list.isEmpty()) && !((zq.e) iterableAll).iterator().hasNext()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SysCmdMsgExtension", "listener list is empty, return now", null);
                v55.q0.b(com.tencent.mm.app.z.f51272c, str);
            } else {
                Iterator it = ((zq.e) iterableAll).iterator();
                boolean z17 = false;
                while (it.hasNext()) {
                    zq.q qVar = (zq.q) it.next();
                    if (qVar.hasNoKeys() || qVar.hasKey(str)) {
                        r53.b4 b4Var2 = (r53.b4) qVar.get();
                        if (b4Var2 != null) {
                            b4Var2.Y(str, mapC, p0Var);
                            if (!z17) {
                                z17 = true;
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SysCmdMsgExtension", "%s returns null, skip notifying.", qVar);
                        }
                    }
                }
                if (list != null) {
                    synchronized (list) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SysCmdMsgExtension", "listener list size is %d", Integer.valueOf(list.size()));
                        Iterator it5 = list.iterator();
                        while (it5.hasNext()) {
                            ((r53.o3) it5.next()).Y(str, mapC, p0Var);
                        }
                    }
                    z17 = true;
                }
                if (!z17) {
                    v55.q0.b(com.tencent.mm.app.z.f51272c, str);
                }
            }
            r53.n3 n3Var = (r53.n3) ((ConcurrentHashMap) this.f314182g).get(str);
            if (n3Var != null) {
                ((a0) n3Var).a(str, mapC, p0Var);
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SysCmdMsgExtension", "no NewXmlConsumer to consume cmd %s!!", str);
            for (zq.q qVar2 : ((zq.c) zq.g.f(r53.a4.class)).all()) {
                if (qVar2.hasKey(str)) {
                    return ((r53.a4) qVar2.get()).B6(str, mapC, p0Var);
                }
            }
            String str2 = com.tencent.mm.app.z.f51272c;
            if (!v55.q0.a(str)) {
                try {
                    Set set = v55.q0.f378961b;
                    if (!((HashSet) set).contains(str)) {
                        synchronized (set) {
                            if (!((HashSet) set).contains(str)) {
                                try {
                                    Lock lock = v55.q0.f378966g;
                                    lock.lock();
                                    ((HashSet) set).add(str);
                                    lock.unlock();
                                } catch (Throwable th6) {
                                    v55.q0.f378966g.unlock();
                                    throw th6;
                                }
                            }
                        }
                    }
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MissingMessageListenerReporter", th7, "fail to call reportMissingINewXmlConsumer(%s,%s)", str2, str);
                }
            }
            String str3 = com.tencent.mm.app.z.f51272c;
            Lock lock2 = v55.q0.f378965f;
            if (!v55.q0.a(str)) {
                try {
                    lock2.lock();
                    if (((HashSet) v55.q0.f378961b).contains(str) && ((HashSet) v55.q0.f378962c).contains(str) && ((HashSet) v55.q0.f378963d).contains(str) && v55.q0.f378960a.b("reportMissingAllNewXmlHandlerOnDemand")) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MissingMessageListenerReporter", String.format("%s;%s", "<AllNewXmlHandler>", str), null);
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
        return null;
    }
}
