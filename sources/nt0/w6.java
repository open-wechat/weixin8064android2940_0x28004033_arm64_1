package nt0;

import java.util.Iterator;

/* loaded from: classes7.dex */
public class w6 implements z7, v7 {

    /* renamed from: a */
    public final z7 f314517a;

    public w6(z7 z7Var) {
        this.f314517a = z7Var;
    }

    @Override // nt0.z7
    public void a(String str, String str2, y7 y7Var) {
        Iterator it = v6.f314509a.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        Iterator it5 = ((zq.c) zq.g.f(wa.class)).all().iterator();
        while (it5.hasNext()) {
            wa waVar = (wa) ((zq.q) it5.next()).get();
            if (waVar.Of(str, 0)) {
                waVar.Ec().a(str, str2, y7Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetContactServiceProxy", "[getNow] has consume. interceptor=%s", waVar);
                return;
            }
        }
        this.f314517a.a(str, str2, y7Var);
    }

    @Override // nt0.z7
    public void b(String str, int i16, y7 y7Var) {
        Iterator it = v6.f314509a.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        Iterator it5 = ((zq.c) zq.g.f(wa.class)).all().iterator();
        while (it5.hasNext()) {
            wa waVar = (wa) ((zq.q) it5.next()).get();
            if (waVar.Of(str, i16)) {
                waVar.Ec().b(str, i16, y7Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetContactServiceProxy", "[getNow] has consume. interceptor=%s", waVar);
                return;
            }
        }
        this.f314517a.b(str, i16, y7Var);
    }

    @Override // nt0.z7
    public void c() {
        this.f314517a.c();
    }

    @Override // nt0.z7
    public void d(String str) {
        Iterator it = v6.f314509a.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        Iterator it5 = ((zq.c) zq.g.f(wa.class)).all().iterator();
        while (it5.hasNext()) {
            wa waVar = (wa) ((zq.q) it5.next()).get();
            if (waVar.Of(str, 0)) {
                waVar.Ec().d(str);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetContactServiceProxy", "[clearMapRecentDown] has consume. interceptor=%s", waVar);
                return;
            }
        }
        this.f314517a.d(str);
    }

    @Override // nt0.z7
    public void e(String str) {
        Iterator it = v6.f314509a.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        Iterator it5 = ((zq.c) zq.g.f(wa.class)).all().iterator();
        while (it5.hasNext()) {
            wa waVar = (wa) ((zq.q) it5.next()).get();
            if (waVar.Of(str, 0)) {
                waVar.Ec().e(str);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetContactServiceProxy", "[removeCallBack] has consume. interceptor=%s", waVar);
                return;
            }
        }
        this.f314517a.e(str);
    }

    @Override // nt0.z7
    public void f(String str, String str2) {
        Iterator it = v6.f314509a.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        Iterator it5 = ((zq.c) zq.g.f(wa.class)).all().iterator();
        while (it5.hasNext()) {
            wa waVar = (wa) ((zq.q) it5.next()).get();
            if (waVar.Of(str, 0)) {
                waVar.Ec().f(str, str2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetContactServiceProxy", "[addContact] has consume. interceptor=%s", waVar);
                return;
            }
        }
        this.f314517a.f(str, str2);
    }

    @Override // nt0.z7
    public void g(String str, int i16, String str2) {
        Iterator it = v6.f314509a.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        Iterator it5 = ((zq.c) zq.g.f(wa.class)).all().iterator();
        while (it5.hasNext()) {
            wa waVar = (wa) ((zq.q) it5.next()).get();
            if (waVar.Of(str, i16)) {
                waVar.Ec().g(str, i16, str2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetContactServiceProxy", "[addContactExtra] has consume. interceptor=%s", waVar);
                return;
            }
        }
        this.f314517a.g(str, i16, str2);
    }
}
