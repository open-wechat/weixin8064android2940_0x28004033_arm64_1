package al5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class n extends g {

    /* renamed from: g */
    public final kotlinx.coroutines.flow.j f4232g;

    public n(kotlinx.coroutines.flow.j jVar, th5.l lVar, int i16, zk5.u uVar) {
        super(lVar, i16, uVar);
        this.f4232g = jVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x005e  */
    @Override // al5.g, kotlinx.coroutines.flow.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kotlinx.coroutines.flow.k r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            oh5.f0 r0 = oh5.f0.f319900a
            int r1 = r5.f4201e
            r2 = -3
            if (r1 != r2) goto L5e
            th5.l r1 = r7.getContext()
            th5.l r2 = r5.f4200d
            th5.l r2 = r1.plus(r2)
            boolean r3 = kotlin.jvm.internal.o.b(r2, r1)
            if (r3 == 0) goto L20
            java.lang.Object r6 = r5.j(r6, r7)
            uh5.a r7 = uh5.a.f373049d
            if (r6 != r7) goto L67
            goto L66
        L20:
            int r3 = th5.f.Y0
            th5.e r3 = th5.e.f364636d
            th5.i r4 = r2.get(r3)
            th5.i r1 = r1.get(r3)
            boolean r1 = kotlin.jvm.internal.o.b(r4, r1)
            if (r1 == 0) goto L5e
            th5.l r1 = r7.getContext()
            boolean r3 = r6 instanceof al5.q0
            if (r3 == 0) goto L3c
            r3 = 1
            goto L3e
        L3c:
            boolean r3 = r6 instanceof al5.j0
        L3e:
            if (r3 == 0) goto L41
            goto L47
        L41:
            al5.u0 r3 = new al5.u0
            r3.<init>(r6, r1)
            r6 = r3
        L47:
            al5.m r1 = new al5.m
            r3 = 0
            r1.<init>(r5, r3)
            java.lang.Object r3 = kotlinx.coroutines.internal.r0.b(r2)
            java.lang.Object r6 = al5.h.a(r2, r6, r3, r1, r7)
            uh5.a r7 = uh5.a.f373049d
            if (r6 != r7) goto L5a
            goto L5b
        L5a:
            r6 = r0
        L5b:
            if (r6 != r7) goto L67
            goto L66
        L5e:
            java.lang.Object r6 = super.a(r6, r7)
            uh5.a r7 = uh5.a.f373049d
            if (r6 != r7) goto L67
        L66:
            r0 = r6
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: al5.n.a(kotlinx.coroutines.flow.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // al5.g
    public Object f(zk5.r0 r0Var, Continuation continuation) {
        Object objJ = j(new q0(r0Var), continuation);
        return objJ == uh5.a.f373049d ? objJ : oh5.f0.f319900a;
    }

    public abstract Object j(kotlinx.coroutines.flow.k kVar, Continuation continuation);

    @Override // al5.g
    public String toString() {
        return this.f4232g + " -> " + super.toString();
    }
}
