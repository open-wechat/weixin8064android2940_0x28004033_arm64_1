package dq2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class t implements z00.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f215494a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f215495b;

    public t(x xVar, b bVar) {
        this.f215495b = xVar;
        this.f215494a = bVar;
    }

    @Override // z00.o
    public void a(ld5.a aVar) {
        m2.j("MicroMsg.SoterBiometricPayManager", "authentication success", null);
        this.f215495b.getClass();
        b bVar = this.f215494a;
        if (bVar != null) {
            bVar.a(c.b(aVar));
        }
    }

    @Override // z00.o
    public void b() {
    }

    @Override // z00.o
    public void c(int i16, ld5.a aVar) {
        i14.n.c(3, aVar.f237616a, 1L);
        m2.j("MicroMsg.SoterBiometricPayManager", "authentication failed: %s", Integer.valueOf(i16));
        b bVar = this.f215494a;
        if (i16 == 1) {
            if (bVar != null) {
                c cVar = new c();
                cVar.f215465a = 2002;
                bVar.a(cVar);
                return;
            }
            return;
        }
        if (aVar.f237616a == 1021) {
            ((e14.m) this.f215495b.f215502d).a();
        }
        if (bVar != null) {
            bVar.a(c.b(aVar));
        }
    }
}
