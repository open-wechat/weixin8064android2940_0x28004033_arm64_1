package h05;

import bw.g1;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.g9;
import com.tencent.mm.storage.h9;
import gl.b2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import nt0.n8;
import wk5.n0;
import zk5.k0;

/* loaded from: classes.dex */
public final class b extends qb3.a implements kt4.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f257275d = oh5.h.a(a.f257273d);

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f257276e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public MvvmList f257277f;

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        k0 k0Var = new k0();
        ArrayList arrayList = this.f257276e;
        int size = arrayList.size();
        int i16 = request.f335199b;
        if (i16 < size) {
            int size2 = arrayList.size();
            int size3 = request.f335200c + i16;
            if (size2 > size3) {
                dVar.f335203b = true;
            } else {
                size3 = arrayList.size();
            }
            ArrayList arrayList2 = new ArrayList();
            while (i16 < size3) {
                arrayList2.add(arrayList.get(i16));
                i16++;
            }
            for (d3 d3Var : zu4.e.f447591a.f(arrayList2)) {
                if (((int) d3Var.f61774x2) != 0) {
                    dVar.f335204c.add(new g(d3Var, 2, d3Var.c1()));
                }
            }
        }
        k0Var.g(dVar);
        return new kotlinx.coroutines.flow.r(k0Var);
    }

    public boolean d(g item) {
        kotlin.jvm.internal.o.g(item, "item");
        d3 d3Var = item.f257296d;
        if (!d3Var.u2() || d3Var.x2() || d3Var.r2() || d3Var.o2()) {
            return false;
        }
        String strH1 = d3Var.h1();
        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
        return !n0.y(strH1, "@", false);
    }

    public final void e(kt4.c cVar) {
        MvvmList mvvmList;
        MvvmList mvvmList2;
        d3 d3Var = (d3) cVar.f294028d;
        if (d3Var != null) {
            g gVar = new g(d3Var, 2, d3Var.c1());
            kt4.b bVar = kt4.b.f294019b;
            kt4.b bVar2 = kt4.b.f294020c;
            kt4.b bVar3 = cVar.f294025a;
            if (kotlin.jvm.internal.o.b(bVar3, bVar2)) {
                if (!d(gVar) || (mvvmList2 = this.f257277f) == null) {
                    return;
                }
                MvvmList.p(mvvmList2, gVar, false, 2, null);
                return;
            }
            if (!kotlin.jvm.internal.o.b(bVar3, kt4.b.f294021d)) {
                if (!kotlin.jvm.internal.o.b(bVar3, kt4.b.f294022e) || (mvvmList = this.f257277f) == null) {
                    return;
                }
                mvvmList.t(gVar);
                return;
            }
            if (d(gVar)) {
                MvvmList mvvmList3 = this.f257277f;
                if (mvvmList3 != null) {
                    mvvmList3.y(gVar, true);
                    return;
                }
                return;
            }
            MvvmList mvvmList4 = this.f257277f;
            if (mvvmList4 != null) {
                mvvmList4.t(gVar);
            }
        }
    }

    @Override // qb3.f
    public int getPriority() {
        return 0;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        kt4.c event = (kt4.c) obj;
        kotlin.jvm.internal.o.g(event, "event");
        if (!kotlin.jvm.internal.o.b(event.f294025a, kt4.b.f294023f)) {
            e(event);
            return;
        }
        HashMap map = event.f294029e;
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                e((kt4.c) ((Map.Entry) it.next()).getValue());
            }
        }
    }

    @Override // qb3.f
    public void onCreate() {
        ArrayList arrayList = this.f257276e;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        g9 g9VarE0 = ((h9) n8.b().z()).e0("@t.qq.com");
        if (g9VarE0 != null) {
            arrayList2.add(g9VarE0.f183412b);
        }
        arrayList2.add("blogapp");
        arrayList2.add("tmessage");
        arrayList2.add("officialaccounts");
        arrayList2.add("helper_entry");
        if (((bw.j) ((g1) bv4.n0.c(g1.class))).da("wxid_wi_1d142z0zdj03")) {
            arrayList2.add("wxid_wi_1d142z0zdj03");
        }
        boolean zA = com.tencent.mm.contact.d.f61766g.a();
        zu4.d dVar = zu4.e.f447591a;
        lt4.i iVarD = dVar.g().d(zA ? b2.R1.l(ph5.b0.c("0")) : b2.I1.t("'%@%'"));
        lt4.a aVar = b2.I1;
        lt4.i iVarB = iVarD.d(aVar.s(arrayList2)).b(aVar.j("weixin"));
        lt4.d0 d0VarG = b2.G1.g(ph5.b0.c(aVar));
        d0VarG.f300464c = "MicroMsg.Mvvm.AddressDataSource";
        d0VarG.f300465d = iVarB;
        d0VarG.f300467f = dVar.h();
        Iterator it = d0VarG.a().l(((ug0.l) ((oh5.n) this.f257275d).getValue()).L2()).iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        m2.j("MicroMsg.Mvvm.AddressDataSource", "onCreate blockList=" + arrayList2 + " contactListSize=" + arrayList.size(), null);
    }
}
