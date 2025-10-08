package h32;

import com.tencent.mm.plugin.finder.storage.t40;
import com.tencent.mm.plugin.finder.storage.u40;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import g32.v3;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import nt0.w1;
import wq4.a01;
import wq4.eu0;
import wq4.kd;
import wq4.oh5;
import wq4.zt0;
import wq4.zz0;

/* loaded from: classes9.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f258812a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f258813b = oh5.h.a(o.f258811d);

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f258814c = oh5.h.a(a.f258691d);

    /* JADX WARN: Removed duplicated region for block: B:43:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(h32.p r8, com.tencent.mm.modelbase.f r9, java.util.LinkedList r10, java.util.List r11, int r12, di5.l r13) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h32.p.a(h32.p, com.tencent.mm.modelbase.f, java.util.LinkedList, java.util.List, int, di5.l):void");
    }

    public final void b(String req, di5.l call, int i16, String wxUsername, zt0 zt0Var) {
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(call, "call");
        kotlin.jvm.internal.o.g(wxUsername, "wxUsername");
        ConcurrentHashMap concurrentHashMap = this.f258812a;
        if (concurrentHashMap.containsKey(req)) {
            m2.s("Finder.ContactFetcher", "fetchContact[req] is loading. just return", null);
        } else {
            concurrentHashMap.put(req, this);
            d(ph5.b0.c(req), new b(this, req, call), i16, wxUsername, zt0Var);
        }
    }

    public final void c(eu0 req, di5.l call) {
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(call, "call");
        String string = req.getString(0);
        ConcurrentHashMap concurrentHashMap = this.f258812a;
        if (concurrentHashMap.containsKey(string)) {
            m2.s("Finder.ContactFetcher", "fetchContact2[req] is loading. just return", null);
            return;
        }
        concurrentHashMap.put(string == null ? "" : string, this);
        List listC = ph5.b0.c(req);
        c cVar = new c(this, string, call);
        LinkedList linkedList = new LinkedList();
        v3 v3Var = new v3();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        zz0 zz0Var = new zz0();
        zz0Var.set(1, i4.f235504a.a(3953));
        zz0Var.set(3, 1);
        zz0Var.set(4, k12.b.f285577e.A());
        zz0Var.getList(5).addAll(listC);
        lVar.f66574a = zz0Var;
        a01 a01Var = new a01();
        a01Var.set(0, new kd());
        kd kdVar = (kd) a01Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = a01Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetcontactlist";
        lVar.f66577d = 3953;
        v3Var.k(lVar.a());
        v3Var.j().H(new i(listC, linkedList, cVar, this));
    }

    public final void d(List reqList, di5.l call, int i16, String wxUsername, zt0 zt0Var) {
        kotlin.jvm.internal.o.g(reqList, "reqList");
        kotlin.jvm.internal.o.g(call, "call");
        kotlin.jvm.internal.o.g(wxUsername, "wxUsername");
        LinkedList linkedList = new LinkedList();
        if (i16 != 0) {
            if (i16 == 4) {
                v3 v3Var = new v3();
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                zz0 zz0Var = new zz0();
                zz0Var.set(1, i4.f235504a.a(3953));
                zz0Var.getList(2).addAll(reqList);
                zz0Var.set(3, 4);
                zz0Var.set(4, k12.b.f285577e.A());
                zz0Var.set(12, "");
                zz0Var.set(13, null);
                lVar.f66574a = zz0Var;
                a01 a01Var = new a01();
                a01Var.set(0, new kd());
                kd kdVar = (kd) a01Var.getCustom(0);
                if (kdVar != null) {
                    kdVar.f403045e = new oh5();
                }
                lVar.f66575b = a01Var;
                lVar.f66576c = "/cgi-bin/micromsg-bin/findergetcontactlist";
                lVar.f66577d = 3953;
                v3Var.k(lVar.a());
                m2.j("Finder.CgiGetFinderContact", "[CgiGetFinderContact] username=" + reqList, null);
                v3Var.j().H(new h(this, linkedList, reqList, call));
                return;
            }
            if (i16 != 8) {
                return;
            }
        }
        v3 v3Var2 = new v3();
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        zz0 zz0Var2 = new zz0();
        zz0Var2.set(1, i4.f235504a.a(3953));
        zz0Var2.getList(2).addAll(reqList);
        zz0Var2.set(3, Integer.valueOf(i16));
        zz0Var2.set(4, k12.b.f285577e.A());
        zz0Var2.set(12, wxUsername);
        zz0Var2.set(13, zt0Var);
        lVar2.f66574a = zz0Var2;
        a01 a01Var2 = new a01();
        a01Var2.set(0, new kd());
        kd kdVar2 = (kd) a01Var2.getCustom(0);
        if (kdVar2 != null) {
            kdVar2.f403045e = new oh5();
        }
        lVar2.f66575b = a01Var2;
        lVar2.f66576c = "/cgi-bin/micromsg-bin/findergetcontactlist";
        lVar2.f66577d = 3953;
        v3Var2.k(lVar2.a());
        m2.j("Finder.CgiGetFinderContact", "[CgiGetFinderContact] username=" + reqList, null);
        v3Var2.j().H(new g(this, linkedList, reqList, i16, call));
    }

    public final void e(di5.l call) {
        kotlin.jvm.internal.o.g(call, "call");
        String strL = w1.l();
        ConcurrentHashMap concurrentHashMap = this.f258812a;
        if (concurrentHashMap.containsKey(strL)) {
            m2.s("Finder.ContactFetcher", "fetchAliasContact[req] is loading. just return", null);
            return;
        }
        concurrentHashMap.put(strL == null ? "" : strL, this);
        m mVar = new m(this, strL, call);
        LinkedList linkedList = new LinkedList();
        v3 v3Var = new v3();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        zz0 zz0Var = new zz0();
        zz0Var.set(1, i4.f235504a.a(3953));
        zz0Var.set(3, 5);
        zz0Var.set(4, k12.b.f285577e.A());
        lVar.f66574a = zz0Var;
        a01 a01Var = new a01();
        a01Var.set(0, new kd());
        kd kdVar = (kd) a01Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = a01Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetcontactlist";
        lVar.f66577d = 3953;
        v3Var.k(lVar.a());
        m2.j("Finder.CgiGetFinderContact", "[CgiGetFinderContact] ", null);
        v3Var.j().H(new n(linkedList, mVar, this));
    }

    public final t40 f() {
        return (t40) ((oh5.n) this.f258814c).getValue();
    }

    public final u40 g() {
        return (u40) ((oh5.n) this.f258813b).getValue();
    }
}
