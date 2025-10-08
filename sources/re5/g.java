package re5;

/* loaded from: classes15.dex */
public final class g extends ke5.e {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f344679b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, ke5.e eVar) {
        super(eVar);
        this.f344679b = hVar;
    }

    @Override // ke5.e
    public void b(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28, int i29, int i36, int i37) {
        int iM = m(i18, i19);
        ke5.e eVar = this.f288965a;
        if (eVar != null) {
            eVar.b(i16, i17, iM, i19, i26, j16, i27, i28, i29, i36, i37);
        }
    }

    @Override // ke5.e
    public void c(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28, int i29, int i36) {
        int iM = m(i18, i19);
        ke5.e eVar = this.f288965a;
        if (eVar != null) {
            eVar.c(i16, i17, iM, i19, i26, j16, i27, i28, i29, i36);
        }
    }

    @Override // ke5.e
    public void d(int i16, int i17, int i18, int i19, int i26, int[] iArr) {
        h hVar = this.f344679b;
        int iC = hVar.f344680a.c(i18);
        int iE = hVar.f344680a.e(i26);
        ke5.e eVar = this.f288965a;
        if (eVar != null) {
            eVar.d(i16, i17, iC, i19, iE, iArr);
        }
    }

    @Override // ke5.e
    public void e(int i16, int i17, int i18, int i19, int i26, int i27, int i28) {
        h hVar = this.f344679b;
        int iC = hVar.f344680a.c(i18);
        int iE = hVar.f344680a.e(i28);
        ke5.e eVar = this.f288965a;
        if (eVar != null) {
            eVar.e(i16, i17, iC, i19, i26, i27, iE);
        }
    }

    @Override // ke5.e
    public void f(int i16, int i17, int i18, int i19, int i26, long j16, int i27) {
        int iM = m(i18, i19);
        ke5.e eVar = this.f288965a;
        if (eVar != null) {
            eVar.f(i16, i17, iM, i19, i26, j16, i27);
        }
    }

    @Override // ke5.e
    public void h(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28) {
        int iM = m(i18, i19);
        ke5.e eVar = this.f288965a;
        if (eVar != null) {
            eVar.h(i16, i17, iM, i19, i26, j16, i27, i28);
        }
    }

    @Override // ke5.e
    public void j(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28, int i29) {
        int iM = m(i18, i19);
        ke5.e eVar = this.f288965a;
        if (eVar != null) {
            eVar.j(i16, i17, iM, i19, i26, j16, i27, i28, i29);
        }
    }

    @Override // ke5.e
    public void k(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28) {
        int iM = m(i18, i19);
        ke5.e eVar = this.f288965a;
        if (eVar != null) {
            eVar.k(i16, i17, iM, i19, i26, j16, i27, i28);
        }
    }

    @Override // ke5.e
    public void l(int i16, int i17, int i18, int i19, int i26, long j16) {
        int iM = m(i18, i19);
        ke5.e eVar = this.f288965a;
        if (eVar != null) {
            eVar.l(i16, i17, iM, i19, i26, j16);
        }
    }

    public final int m(int i16, int i17) {
        h hVar = this.f344679b;
        switch (i17) {
            case 2:
                return hVar.f344680a.g(i16);
            case 3:
                return hVar.f344680a.f(i16);
            case 4:
                return hVar.f344680a.c(i16);
            case 5:
                return hVar.f344680a.b(i16);
            case 6:
                throw new IllegalArgumentException("METHOD_AND_PROTO_REF should not use this method to do transform.");
            case 7:
                i iVar = (i) hVar.f344680a;
                me5.b bVar = iVar.f344686f;
                int iE = bVar.e(i16);
                if (iE >= 0) {
                    return bVar.f304618e[iE];
                }
                if (i16 < 0 || !iVar.f344702v.a(i16)) {
                    return i16;
                }
                return -1;
            case 8:
                i iVar2 = (i) hVar.f344680a;
                me5.b bVar2 = iVar2.f344687g;
                int iE2 = bVar2.e(i16);
                if (iE2 >= 0) {
                    return bVar2.f304618e[iE2];
                }
                if (i16 < 0 || !iVar2.f344703w.a(i16)) {
                    return i16;
                }
                return -1;
            case 9:
                return hVar.f344680a.e(i16);
            default:
                return i16;
        }
    }
}
