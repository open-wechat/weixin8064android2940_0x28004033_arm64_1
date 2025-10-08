package kj5;

import kk5.z2;

/* loaded from: classes14.dex */
public final class c1 extends e {

    /* renamed from: a */
    public final ui5.a f290716a;

    /* renamed from: b */
    public final boolean f290717b;

    /* renamed from: c */
    public final fj5.l f290718c;

    /* renamed from: d */
    public final cj5.c f290719d;

    /* renamed from: e */
    public final boolean f290720e;

    public /* synthetic */ c1(ui5.a aVar, boolean z16, fj5.l lVar, cj5.c cVar, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        this(aVar, z16, lVar, cVar, (i16 & 16) != 0 ? false : z17);
    }

    public sj5.e e(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kk5.z0 z0Var = z2.f291233a;
        ti5.j jVarI = ((kk5.o0) iVar).w0().i();
        ti5.g gVar = jVarI instanceof ti5.g ? (ti5.g) jVarI : null;
        if (gVar != null) {
            return wj5.i.g(gVar);
        }
        return null;
    }

    public c1(ui5.a aVar, boolean z16, fj5.l containerContext, cj5.c containerApplicabilityType, boolean z17) {
        kotlin.jvm.internal.o.g(containerContext, "containerContext");
        kotlin.jvm.internal.o.g(containerApplicabilityType, "containerApplicabilityType");
        this.f290716a = aVar;
        this.f290717b = z16;
        this.f290718c = containerContext;
        this.f290719d = containerApplicabilityType;
        this.f290720e = z17;
    }
}
