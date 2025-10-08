package au0;

import android.os.Process;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import wq4.hu;
import x61.a1;

/* loaded from: classes10.dex */
public final class h0 {

    /* renamed from: f */
    public static final z f9208f = new z(null);

    /* renamed from: a */
    public final n1 f9209a;

    /* renamed from: b */
    public final oh5.g f9210b;

    /* renamed from: c */
    public int f9211c;

    /* renamed from: d */
    public boolean f9212d;

    /* renamed from: e */
    public final oh5.g f9213e;

    public h0(n1 netScene) {
        kotlin.jvm.internal.o.g(netScene, "netScene");
        this.f9209a = netScene;
        this.f9210b = oh5.h.b(oh5.i.f319903d, g0.f9201d);
        this.f9211c = -1;
        this.f9213e = oh5.h.a(d0.f9191d);
    }

    public final void a(List list, int i16, int i17, long j16, hu huVar) {
        if (!c() || huVar == null || j16 == 0) {
            return;
        }
        long j17 = j16 - huVar.f401053v;
        String name = Thread.currentThread().getName();
        int iMyTid = Process.myTid();
        long j18 = huVar.f401054w + j17;
        kotlin.jvm.internal.o.d(name);
        list.add(i16, new a0(i17, j18, name, iMyTid));
    }

    public final void b(Map map, String str, int i16, int i17) {
        int size = e().size();
        long j16 = 0;
        long j17 = 0;
        for (int i18 = 0; i18 < size; i18++) {
            a0 a0Var = (a0) e().get(i18);
            if (j16 <= 0) {
                if (a0Var.f9183a >= i16) {
                    j16 = a0Var.f9184b;
                    j17 = j16;
                }
            } else if (i17 < a0Var.f9183a) {
                break;
            } else {
                j17 = a0Var.f9184b;
            }
        }
        long j18 = j17 - j16;
        if (j18 != 0) {
            map.put(str, Long.valueOf(j18));
        }
    }

    public final boolean c() {
        if (!this.f9209a.profileEnabled()) {
            return false;
        }
        if (!t0.f9252a.b()) {
            return true;
        }
        x.f9260a.e();
        return true;
    }

    public final void d(boolean z16) {
        String string;
        if (((Boolean) this.f9210b.getValue()).booleanValue()) {
            synchronized (e()) {
                String strF = f(this.f9211c);
                if (e().size() <= 1) {
                    m2.j("MicroMsg.NetSceneState", "#dumpStates " + strF + ": states=" + e().size(), null);
                    StringBuilder sb6 = new StringBuilder("states=");
                    sb6.append(e().size());
                    string = sb6.toString();
                } else {
                    long j16 = ((a0) ph5.n0.g0(e())).f9184b - ((a0) ph5.n0.V(e())).f9184b;
                    List listSubList = e().subList(1, e().size());
                    ArrayList arrayList = new ArrayList(ph5.d0.q(listSubList, 10));
                    int i16 = 0;
                    for (Object obj : listSubList) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        a0 a0Var = (a0) obj;
                        a0 a0Var2 = (a0) e().get(i16);
                        arrayList.add(new oh5.l(new oh5.l(a0Var2, a0Var), Long.valueOf(a0Var.f9184b - a0Var2.f9184b)));
                        i16 = i17;
                        j16 = j16;
                    }
                    long j17 = j16;
                    if (z16) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        int i18 = 0;
                        for (Object obj2 : ph5.n0.D0(arrayList, new c0())) {
                            int i19 = i18 + 1;
                            if (i18 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            oh5.l lVar = (oh5.l) obj2;
                            if (i18 >= 5) {
                                break;
                            }
                            linkedHashMap.put("top-" + i18, ((a0) ((oh5.l) lVar.f319907d).f319907d).f9183a + ">>" + ((a0) ((oh5.l) lVar.f319907d).f319908e).f9183a);
                            linkedHashMap.put("top-" + i18 + "-thread", ((a0) ((oh5.l) lVar.f319907d).f319908e).f9185c);
                            linkedHashMap.put("top-" + i18 + "-time", lVar.f319908e);
                            i18 = i19;
                        }
                        zn.a.a(10001, "cgiProfile", null, linkedHashMap, t0.f9252a.a(this.f9209a), String.valueOf(j17), String.valueOf(e().size()));
                    }
                    string = "states=" + e().size() + ", cost=" + j17 + "ms, " + ph5.n0.e0(arrayList, ", ", null, null, 0, null, b0.f9188d, 30, null);
                }
                m2.j("MicroMsg.NetSceneState", "#dumpStates " + strF + ": " + string, null);
            }
        }
    }

    public final List e() {
        return (List) ((oh5.n) this.f9213e).getValue();
    }

    public final String f(int i16) {
        n1 n1Var = this.f9209a;
        if (i16 == -1 || i16 == 0) {
            return "_@" + n1Var.hashCode();
        }
        return t0.f9252a.a(n1Var) + '@' + n1Var.hashCode();
    }

    public final void g(int i16) {
        String str;
        if (c()) {
            synchronized (e()) {
                if (e().size() >= 64) {
                    List<a0> listE = e();
                    ArrayList arrayList = new ArrayList(ph5.d0.q(listE, 10));
                    for (a0 a0Var : listE) {
                        arrayList.add(" - STATE " + a0Var.f9183a + " at " + z.a(f9208f, a0Var.f9184b, "HH:mm:ss"));
                    }
                    m2.s("MicroMsg.NetSceneState", "Duplicated states " + f(i16) + ": " + i16 + ", states=\n" + ph5.n0.e0(arrayList, "\n", null, null, 0, null, null, 62, null), null);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (e().isEmpty()) {
                    str = "states=0";
                } else {
                    a0 a0Var2 = (a0) ph5.n0.V(e());
                    str = "states=" + e().size() + ", cost=" + (jCurrentTimeMillis - ((a0) ph5.n0.g0(e())).f9184b) + '/' + (jCurrentTimeMillis - a0Var2.f9184b) + "ms";
                }
                String name = Thread.currentThread().getName();
                int iMyTid = Process.myTid();
                m2.j("MicroMsg.NetSceneState", "#mark " + f(i16) + ' ' + this.f9211c + ">>" + i16 + '(' + name + '-' + iMyTid + "): " + str, null);
                this.f9211c = i16;
                List listE2 = e();
                kotlin.jvm.internal.o.d(name);
                listE2.add(new a0(i16, jCurrentTimeMillis, name, iMyTid));
            }
        }
    }

    public final void h(int i16) {
        if (c()) {
            boolean z16 = false;
            if (-1 <= i16 && i16 < 1000) {
                z16 = true;
            }
            if (!z16) {
                g(i16);
            } else {
                throw new IllegalStateException("Can NOT use preserved state as custom: " + i16);
            }
        }
    }

    public final Map i() {
        LinkedHashMap linkedHashMap;
        Long l16;
        synchronized (e()) {
            List listE = e();
            if (listE.size() > 1) {
                ph5.g0.t(listE, new f0());
            }
            linkedHashMap = new LinkedHashMap();
            Iterator it = e().iterator();
            if (it.hasNext()) {
                Long lValueOf = Long.valueOf(((a0) it.next()).f9184b);
                while (it.hasNext()) {
                    Long lValueOf2 = Long.valueOf(((a0) it.next()).f9184b);
                    if (lValueOf.compareTo(lValueOf2) > 0) {
                        lValueOf = lValueOf2;
                    }
                }
                l16 = lValueOf;
            } else {
                l16 = null;
            }
            Long l17 = l16;
            long jLongValue = l17 != null ? l17.longValue() : 0L;
            List listE2 = e();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(jLongValue);
            sb6.append('|');
            String strE0 = ph5.n0.e0(listE2, "|>", sb6.toString(), null, 0, null, new e0(jLongValue), 28, null);
            b(linkedHashMap, "cgi_total_cost", 0, 300);
            b(linkedHashMap, "cgi_idle_cost", 0, 210);
            b(linkedHashMap, "cgi_dispatch_cost", 210, a1.CTRL_INDEX);
            b(linkedHashMap, "cgi_auth_cost", a1.CTRL_INDEX, 240);
            b(linkedHashMap, "cgi_create_task_cost", 240, 242);
            b(linkedHashMap, "cgi_mars_boot_cost", 242, 250);
            b(linkedHashMap, "cgi_connect_cost", 250, 251);
            b(linkedHashMap, "cgi_handshake_cost", 251, 254);
            b(linkedHashMap, "cgi_send_packet_cost", 254, 256);
            b(linkedHashMap, "cgi_read_packet_cost", 256, CdnLogic.kAppTypeFestivalVideo);
            b(linkedHashMap, "cgi_decode_packet_cost", CdnLogic.kAppTypeFestivalVideo, 259);
            b(linkedHashMap, "cgi_mars_end_cost", 259, 260);
            b(linkedHashMap, "cgi_mars_to_push_cost", 260, 281);
            b(linkedHashMap, "cgi_end_cost", 281, 300);
            linkedHashMap.put("cgi_link_details", strE0);
        }
        return linkedHashMap;
    }
}
