package y1;

/* loaded from: classes12.dex */
public final class m implements k {

    /* renamed from: a */
    public final p f428663a;

    /* renamed from: b */
    public final v1.t f428664b;

    /* renamed from: c */
    public i3.s f428665c;

    public m(p focusModifier, int i16, kotlin.jvm.internal.i iVar) {
        focusModifier = (i16 & 1) != 0 ? new p(j0.Inactive, null, 2, null) : focusModifier;
        kotlin.jvm.internal.o.g(focusModifier, "focusModifier");
        this.f428663a = focusModifier;
        p2.f fVar = w.f428689a;
        this.f428664b = focusModifier.p(w.f428690b);
    }

    public void a(boolean z16) {
        j0 j0Var;
        p pVar = this.f428663a;
        j0 j0Var2 = pVar.f428674f;
        if (k0.c(pVar, z16)) {
            int iOrdinal = j0Var2.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                j0Var = j0.Active;
            } else if (iOrdinal == 3 || iOrdinal == 4) {
                j0Var = j0.Deactivated;
            } else {
                if (iOrdinal != 5) {
                    throw new oh5.j();
                }
                j0Var = j0.Inactive;
            }
            pVar.a(j0Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:343:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(int r17) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.m.b(int):boolean");
    }
}
