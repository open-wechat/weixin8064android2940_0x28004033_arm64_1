package gk5;

import java.util.List;
import nj5.h2;

/* loaded from: classes14.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final t f248038a;

    /* renamed from: b, reason: collision with root package name */
    public final g f248039b;

    public s0(t c16) {
        kotlin.jvm.internal.o.g(c16, "c");
        this.f248038a = c16;
        q qVar = c16.f248040a;
        this.f248039b = new g(qVar.f248009b, qVar.f248019l);
    }

    public final x0 a(ti5.m mVar) {
        if (mVar instanceof ti5.d1) {
            sj5.c cVar = ((wi5.z0) ((ti5.d1) mVar)).f392461h;
            t tVar = this.f248038a;
            return new w0(cVar, tVar.f248041b, tVar.f248043d, tVar.f248046g);
        }
        if (mVar instanceof ik5.x) {
            return ((ik5.x) mVar).B;
        }
        return null;
    }

    public final ui5.k b(uj5.h0 h0Var, int i16, c cVar) {
        if (pj5.f.f327806c.c(i16).booleanValue()) {
            return new ik5.s0(this.f248038a.f248040a.f248008a, new k0(this, h0Var, cVar));
        }
        int i17 = ui5.k.Z0;
        return ui5.i.f373303a;
    }

    public final ui5.k c(nj5.u0 u0Var, boolean z16) {
        if (pj5.f.f327806c.c(u0Var.f312337g).booleanValue()) {
            return new ik5.s0(this.f248038a.f248040a.f248008a, new l0(this, z16, u0Var));
        }
        int i16 = ui5.k.Z0;
        return ui5.i.f373303a;
    }

    public final ti5.f d(nj5.r proto, boolean z16) {
        kotlin.jvm.internal.o.g(proto, "proto");
        t tVar = this.f248038a;
        ti5.m mVar = tVar.f248042c;
        kotlin.jvm.internal.o.e(mVar, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        ti5.g gVar = (ti5.g) mVar;
        int i16 = proto.f312279g;
        c cVar = c.FUNCTION;
        ik5.c cVar2 = new ik5.c(gVar, null, b(proto, i16, cVar), z16, ti5.c.DECLARATION, proto, tVar.f248041b, tVar.f248043d, tVar.f248044e, tVar.f248046g, null);
        t tVarB = t.b(this.f248038a, cVar2, ph5.p0.f327427d, null, null, null, null, 60, null);
        List list = proto.f312280h;
        kotlin.jvm.internal.o.f(list, "getValueParameterList(...)");
        cVar2.G0(tVarB.f248048i.g(list, proto, cVar), b1.a(z0.f248074a, (h2) pj5.f.f327807d.c(proto.f312279g)));
        cVar2.C0(gVar.k());
        cVar2.f392366x = gVar.k0();
        cVar2.C = !pj5.f.f327818o.c(proto.f312279g).booleanValue();
        return cVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ti5.v1 e(nj5.j0 r33) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gk5.s0.e(nj5.j0):ti5.v1");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ti5.o1 f(nj5.u0 r37) {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gk5.s0.f(nj5.u0):ti5.o1");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List g(java.util.List r27, uj5.h0 r28, gk5.c r29) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gk5.s0.g(java.util.List, uj5.h0, gk5.c):java.util.List");
    }
}
