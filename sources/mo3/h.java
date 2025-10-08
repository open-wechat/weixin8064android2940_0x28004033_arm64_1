package mo3;

import android.content.Context;
import android.os.PowerManager;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import nt0.kc;
import oh5.n;
import qp4.m1;
import rd5.t0;
import ug0.o;
import wk5.i0;
import wk5.n0;

@cv4.b
/* loaded from: classes14.dex */
public final class h extends o implements ss4.e {

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f306079m = oh5.h.a(g.f306078d);

    /* renamed from: n, reason: collision with root package name */
    public de5.c f306080n;

    /* renamed from: o, reason: collision with root package name */
    public int f306081o;

    /* renamed from: p, reason: collision with root package name */
    public ss4.f f306082p;

    /* renamed from: q, reason: collision with root package name */
    public long f306083q;

    @Override // ug0.o
    public void Ba() {
        de5.c cVar = this.f306080n;
        if (cVar != null) {
            cVar.cancel(true);
        }
    }

    public ss4.f Ca() {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object next5;
        Object next6;
        ss4.f fVar = this.f306082p;
        if (fVar != null && kc.c() - this.f306083q < 120000) {
            return fVar;
        }
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        new LinkedHashMap();
        int i16 = 0;
        while (true) {
            boolean z16 = true;
            if (i16 >= 31) {
                break;
            }
            String strT = Fa().t("index_" + i16, "");
            e eVar = new e(this);
            kotlin.jvm.internal.o.d(strT);
            List listB0 = n0.b0(strT, new String[]{";"}, false, 0, 6, null);
            if (!(listB0.size() == 6)) {
                listB0 = null;
            }
            if (listB0 != null) {
                eVar.f306070a = Long.parseLong((String) listB0.get(0));
                eVar.f306071b = Integer.parseInt((String) listB0.get(1));
                eVar.f306072c = Integer.parseInt((String) listB0.get(2));
                eVar.f306073d = Integer.parseInt((String) listB0.get(3));
                eVar.f306074e = Integer.parseInt((String) listB0.get(4));
                eVar.f306075f = Integer.parseInt((String) listB0.get(5));
            } else {
                z16 = false;
            }
            if (z16) {
                arrayList.add(eVar);
            }
            i16++;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((e) obj).f306071b != iMyPid) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long j16 = ((e) next).f306070a;
                do {
                    Object next7 = it.next();
                    long j17 = ((e) next7).f306070a;
                    if (j16 < j17) {
                        j16 = j17;
                        next = next7;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        e eVar2 = (e) next;
        long j18 = eVar2 != null ? eVar2.f306070a : 0L;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((e) obj2).f306071b == iMyPid) {
                arrayList3.add(obj2);
            }
        }
        ss4.f fVar2 = new ss4.f();
        fVar2.Q(iMyPid);
        Iterator it5 = arrayList3.iterator();
        if (it5.hasNext()) {
            next2 = it5.next();
            if (it5.hasNext()) {
                long j19 = ((e) next2).f306070a;
                do {
                    Object next8 = it5.next();
                    long j26 = ((e) next8).f306070a;
                    if (j19 > j26) {
                        next2 = next8;
                        j19 = j26;
                    }
                } while (it5.hasNext());
            }
        } else {
            next2 = null;
        }
        e eVar3 = (e) next2;
        fVar2.L(eVar3 != null ? eVar3.f306070a : kc.c());
        String strE = m1.e(fVar2.u());
        kotlin.jvm.internal.o.f(strE, "formatTimeForLog(...)");
        fVar2.M(i0.r(strE, " ", "_", false));
        fVar2.C((int) ((kc.c() - fVar2.u()) / 60000));
        if (j18 > 0) {
            fVar2.H((int) ((fVar2.u() - j18) / 60000));
        }
        fVar2.W(((int) ((kc.c() - fVar2.u()) / 120000)) + 1);
        fVar2.S(arrayList3.size());
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (((e) obj3).f306074e == 1) {
                arrayList4.add(obj3);
            }
        }
        fVar2.O(arrayList4.size());
        if (fVar2.B() > 0) {
            fVar2.U(fVar2.z() / fVar2.B());
            fVar2.P(fVar2.w() / fVar2.B());
        }
        Iterator it6 = arrayList3.iterator();
        while (true) {
            if (!it6.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it6.next();
            if (((e) next3).f306072c == 1) {
                break;
            }
        }
        e eVar4 = (e) next3;
        if (eVar4 != null) {
            fVar2.D((int) ((kc.c() - eVar4.f306070a) / 60000));
        }
        Iterator it7 = arrayList3.iterator();
        while (true) {
            if (!it7.hasNext()) {
                next4 = null;
                break;
            }
            next4 = it7.next();
            if (((e) next4).f306073d == 1) {
                break;
            }
        }
        e eVar5 = (e) next4;
        if (eVar5 != null) {
            fVar2.E((int) ((kc.c() - eVar5.f306070a) / 60000));
        }
        Iterator it8 = arrayList3.iterator();
        while (true) {
            if (!it8.hasNext()) {
                next5 = null;
                break;
            }
            next5 = it8.next();
            if (((e) next5).f306075f == 1) {
                break;
            }
        }
        e eVar6 = (e) next5;
        if (eVar6 != null) {
            fVar2.J((int) ((kc.c() - eVar6.f306070a) / 60000));
        }
        Iterator it9 = arrayList3.iterator();
        while (true) {
            if (!it9.hasNext()) {
                next6 = null;
                break;
            }
            next6 = it9.next();
            if (((e) next6).f306074e == 1) {
                break;
            }
        }
        e eVar7 = (e) next6;
        if (eVar7 != null) {
            fVar2.G((int) ((kc.c() - eVar7.f306070a) / 60000));
        }
        e eVar8 = (e) ph5.n0.X(arrayList3);
        if (eVar8 != null) {
            fVar2.K((int) ((kc.c() - eVar8.f306070a) / 60000));
        }
        if (!arrayList3.isEmpty()) {
            if (fVar2.A() <= 0.5d) {
                if (fVar2.r() > 0) {
                    if (fVar2.k() < 5) {
                        fVar2.R(1);
                    } else if (fVar2.x() < 0.2d) {
                        fVar2.R(2);
                    } else {
                        fVar2.R(10);
                    }
                } else if (fVar2.m() > 0) {
                    if (fVar2.x() < 0.2d) {
                        fVar2.R(3);
                    } else {
                        fVar2.R(4);
                    }
                } else if (fVar2.x() < 0.2d) {
                    fVar2.R(5);
                } else {
                    fVar2.R(6);
                }
            } else if (fVar2.x() < 0.5d) {
                fVar2.R(7);
            } else if (fVar2.o() > 10) {
                fVar2.R(8);
            } else if (fVar2.s() > 10) {
                fVar2.R(9);
            } else {
                fVar2.R(14);
            }
        } else if (fVar2.r() >= 5) {
            fVar2.R(12);
        } else if (fVar2.r() == -1) {
            fVar2.R(11);
        } else {
            fVar2.R(13);
        }
        this.f306082p = fVar2;
        this.f306083q = kc.c();
        m2.j("MicroMsg.ProcessStatusFeatureService", "processStatus " + fVar2.toJson(), null);
        return fVar2;
    }

    public final r4 Fa() {
        return (r4) ((n) this.f306079m).getValue();
    }

    @Override // ug0.o
    public void ma(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f306081o = Fa().n("lastTickIndex", -1) + 1;
        Object systemService = a3.f181960a.getSystemService("power");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        this.f306080n = ((t0) t0.f344539d).d(new f(this, (PowerManager) systemService), 120000L, 120000L);
    }
}
