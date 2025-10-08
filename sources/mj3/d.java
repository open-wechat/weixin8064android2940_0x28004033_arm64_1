package mj3;

import kotlin.jvm.internal.i;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final c f305625a;

    /* renamed from: b, reason: collision with root package name */
    public final c f305626b;

    public d(long j16, boolean z16, int i16, i iVar) {
        j16 = (i16 & 1) != 0 ? 0L : j16;
        z16 = (i16 & 2) != 0 ? true : z16;
        c cVar = new c(0L, 1, null);
        this.f305625a = cVar;
        c cVar2 = new c(0L, 1, null);
        this.f305626b = cVar2;
        if (z16) {
            cVar2.d(cVar);
            cVar2.c(j16);
        } else {
            cVar.d(cVar2);
            cVar.c(-j16);
        }
    }

    public static void a(d dVar, d dVar2, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        if ((i16 & 4) != 0) {
            z17 = true;
        }
        dVar.getClass();
        if (z16) {
            c cVar = dVar2 != null ? dVar2.f305625a : null;
            c cVar2 = dVar.f305625a;
            cVar2.d(cVar);
            cVar2.c(0L);
        }
        if (z17) {
            c cVar3 = dVar2 != null ? dVar2.f305626b : null;
            c cVar4 = dVar.f305626b;
            cVar4.d(cVar3);
            cVar4.c(0L);
        }
    }

    public final long b() {
        return this.f305626b.a();
    }

    public final long c() {
        return this.f305625a.a();
    }

    public final void d(long j16, long j17) {
        c cVar = this.f305625a;
        cVar.c(cVar.f305622c + (j16 - cVar.a()));
        c cVar2 = this.f305626b;
        cVar2.c(cVar2.f305622c + (j17 - cVar2.a()));
    }

    public final void finalize() {
        this.f305625a.d(null);
        this.f305626b.d(null);
    }

    public String toString() {
        return "start:" + c() + "  end:" + b();
    }
}
