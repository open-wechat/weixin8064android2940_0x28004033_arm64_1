package com.tencent.mm.plugin.fts.logic;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class t0 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public int f129425n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f129426o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f129427p = 0;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f129428q;

    public t0(v0 v0Var, l lVar) {
        this.f129428q = v0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "UpdateDirtyAndTimestampContactTask";
    }

    @Override // fs2.c
    public boolean i() throws InterruptedException {
        o("start");
        v0 v0Var = this.f129428q;
        Iterator it = v0Var.f129465m.entrySet().iterator();
        int iK = 50;
        while (it.hasNext()) {
            if (Thread.interrupted() || this.f233039f) {
                v0Var.f129462g.j();
                throw new InterruptedException();
            }
            if (iK >= 50) {
                v0Var.f129462g.j();
                v0Var.f129462g.h();
                iK = 0;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Iterator it5 = ((List) entry.getValue()).iterator();
            while (it5.hasNext()) {
                v0Var.f129462g.l(((Long) it5.next()).longValue());
                iK++;
            }
            String str = (String) entry.getKey();
            com.tencent.mm.storage.d3 d3VarA = ((com.tencent.mm.plugin.fts.p) v0Var.f129463h).a(str);
            if (d3VarA.h1().length() > 0 && v0Var.n(d3VarA)) {
                iK += v0Var.k(d3VarA);
            }
            it.remove();
            v0Var.f129464i.remove(str);
            this.f129425n++;
        }
        o("dirtyContact");
        Iterator it6 = v0Var.f129464i.iterator();
        while (it6.hasNext()) {
            if (Thread.interrupted() || this.f233039f) {
                v0Var.f129462g.j();
                throw new InterruptedException();
            }
            if (iK >= 50) {
                v0Var.f129462g.j();
                v0Var.f129462g.h();
                iK = 0;
            }
            String str2 = (String) it6.next();
            long jB = ((com.tencent.mm.plugin.fts.p) v0Var.f129463h).b(str2);
            com.tencent.mm.storage.d3 d3VarA2 = ((com.tencent.mm.plugin.fts.p) v0Var.f129463h).a(str2);
            if (d3VarA2.h1().length() > 0 && v0Var.n(d3VarA2)) {
                v0Var.f129462g.I(str2, jB);
                iK++;
            }
            it6.remove();
            this.f129426o++;
        }
        v0Var.f129462g.j();
        o("timestampContact");
        c3 c3VarPa = ((com.tencent.mm.plugin.fts.d0) bv4.n0.c(com.tencent.mm.plugin.fts.d0.class)).Pa();
        c3VarPa.f129279h.clear();
        this.f129427p = c3VarPa.f129278g.L();
        o("topHits");
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{Dirty: %d Timestamp: %d tophitsCount: %d}", Integer.valueOf(this.f129425n), Integer.valueOf(this.f129426o), Integer.valueOf(this.f129427p));
    }

    @Override // fs2.c
    public int k() {
        return 16;
    }
}
