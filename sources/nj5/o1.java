package nj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class o1 extends uj5.s {

    /* renamed from: u, reason: collision with root package name */
    public static final o1 f312244u;

    /* renamed from: v, reason: collision with root package name */
    public static final uj5.j0 f312245v = new m1();

    /* renamed from: e, reason: collision with root package name */
    public final uj5.g f312246e;

    /* renamed from: f, reason: collision with root package name */
    public int f312247f;

    /* renamed from: g, reason: collision with root package name */
    public int f312248g;

    /* renamed from: h, reason: collision with root package name */
    public int f312249h;

    /* renamed from: i, reason: collision with root package name */
    public List f312250i;

    /* renamed from: m, reason: collision with root package name */
    public l1 f312251m;

    /* renamed from: n, reason: collision with root package name */
    public int f312252n;

    /* renamed from: o, reason: collision with root package name */
    public l1 f312253o;

    /* renamed from: p, reason: collision with root package name */
    public int f312254p;

    /* renamed from: q, reason: collision with root package name */
    public List f312255q;

    /* renamed from: r, reason: collision with root package name */
    public List f312256r;

    /* renamed from: s, reason: collision with root package name */
    public byte f312257s;

    /* renamed from: t, reason: collision with root package name */
    public int f312258t;

    static {
        o1 o1Var = new o1(true);
        f312244u = o1Var;
        o1Var.l();
    }

    public o1(uj5.q qVar, a aVar) {
        super(qVar);
        this.f312257s = (byte) -1;
        this.f312258t = -1;
        this.f312246e = qVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        uj5.r rVarI = i();
        if ((this.f312247f & 1) == 1) {
            jVar.m(1, this.f312248g);
        }
        if ((this.f312247f & 2) == 2) {
            jVar.m(2, this.f312249h);
        }
        for (int i16 = 0; i16 < this.f312250i.size(); i16++) {
            jVar.o(3, (uj5.h0) this.f312250i.get(i16));
        }
        if ((this.f312247f & 4) == 4) {
            jVar.o(4, this.f312251m);
        }
        if ((this.f312247f & 8) == 8) {
            jVar.m(5, this.f312252n);
        }
        if ((this.f312247f & 16) == 16) {
            jVar.o(6, this.f312253o);
        }
        if ((this.f312247f & 32) == 32) {
            jVar.m(7, this.f312254p);
        }
        for (int i17 = 0; i17 < this.f312255q.size(); i17++) {
            jVar.o(8, (uj5.h0) this.f312255q.get(i17));
        }
        for (int i18 = 0; i18 < this.f312256r.size(); i18++) {
            jVar.m(31, ((Integer) this.f312256r.get(i18)).intValue());
        }
        rVarI.a(200, jVar);
        jVar.r(this.f312246e);
    }

    @Override // uj5.i0
    public uj5.h0 getDefaultInstanceForType() {
        return f312244u;
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312258t;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f312247f & 1) == 1 ? uj5.j.b(1, this.f312248g) + 0 : 0;
        if ((this.f312247f & 2) == 2) {
            iB += uj5.j.b(2, this.f312249h);
        }
        for (int i17 = 0; i17 < this.f312250i.size(); i17++) {
            iB += uj5.j.d(3, (uj5.h0) this.f312250i.get(i17));
        }
        if ((this.f312247f & 4) == 4) {
            iB += uj5.j.d(4, this.f312251m);
        }
        if ((this.f312247f & 8) == 8) {
            iB += uj5.j.b(5, this.f312252n);
        }
        if ((this.f312247f & 16) == 16) {
            iB += uj5.j.d(6, this.f312253o);
        }
        if ((this.f312247f & 32) == 32) {
            iB += uj5.j.b(7, this.f312254p);
        }
        for (int i18 = 0; i18 < this.f312255q.size(); i18++) {
            iB += uj5.j.d(8, (uj5.h0) this.f312255q.get(i18));
        }
        int iC = 0;
        for (int i19 = 0; i19 < this.f312256r.size(); i19++) {
            iC += uj5.j.c(((Integer) this.f312256r.get(i19)).intValue());
        }
        int size = iB + iC + (this.f312256r.size() * 2) + e() + this.f312246e.size();
        this.f312258t = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312257s;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!((this.f312247f & 2) == 2)) {
            this.f312257s = (byte) 0;
            return false;
        }
        for (int i16 = 0; i16 < this.f312250i.size(); i16++) {
            if (!((s1) this.f312250i.get(i16)).isInitialized()) {
                this.f312257s = (byte) 0;
                return false;
            }
        }
        if (((this.f312247f & 4) == 4) && !this.f312251m.isInitialized()) {
            this.f312257s = (byte) 0;
            return false;
        }
        if (((this.f312247f & 16) == 16) && !this.f312253o.isInitialized()) {
            this.f312257s = (byte) 0;
            return false;
        }
        for (int i17 = 0; i17 < this.f312255q.size(); i17++) {
            if (!((k) this.f312255q.get(i17)).isInitialized()) {
                this.f312257s = (byte) 0;
                return false;
            }
        }
        if (d()) {
            this.f312257s = (byte) 1;
            return true;
        }
        this.f312257s = (byte) 0;
        return false;
    }

    public final void l() {
        this.f312248g = 6;
        this.f312249h = 0;
        this.f312250i = Collections.emptyList();
        l1 l1Var = l1.f312154z;
        this.f312251m = l1Var;
        this.f312252n = 0;
        this.f312253o = l1Var;
        this.f312254p = 0;
        this.f312255q = Collections.emptyList();
        this.f312256r = Collections.emptyList();
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new n1();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        n1 n1Var = new n1();
        n1Var.e(this);
        return n1Var;
    }

    public o1(boolean z16) {
        this.f312257s = (byte) -1;
        this.f312258t = -1;
        this.f312246e = uj5.g.f373453d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    public o1(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312257s = (byte) -1;
        this.f312258t = -1;
        l();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        int i16 = 0;
        while (true) {
            ?? J2 = 4;
            if (!z16) {
                try {
                    try {
                        int iN = hVar.n();
                        k1 k1VarM = null;
                        switch (iN) {
                            case 0:
                                z16 = true;
                            case 8:
                                this.f312247f |= 1;
                                this.f312248g = hVar.k();
                            case 16:
                                this.f312247f |= 2;
                                this.f312249h = hVar.k();
                            case 26:
                                if ((i16 & 4) != 4) {
                                    this.f312250i = new ArrayList();
                                    i16 |= 4;
                                }
                                this.f312250i.add(hVar.g(s1.f312300t, lVar));
                            case 34:
                                if ((this.f312247f & 4) == 4) {
                                    l1 l1Var = this.f312251m;
                                    l1Var.getClass();
                                    k1VarM = l1.m(l1Var);
                                }
                                l1 l1Var2 = (l1) hVar.g(l1.A, lVar);
                                this.f312251m = l1Var2;
                                if (k1VarM != null) {
                                    k1VarM.b(l1Var2);
                                    this.f312251m = k1VarM.d();
                                }
                                this.f312247f |= 4;
                            case 40:
                                this.f312247f |= 8;
                                this.f312252n = hVar.k();
                            case 50:
                                if ((this.f312247f & 16) == 16) {
                                    l1 l1Var3 = this.f312253o;
                                    l1Var3.getClass();
                                    k1VarM = l1.m(l1Var3);
                                }
                                l1 l1Var4 = (l1) hVar.g(l1.A, lVar);
                                this.f312253o = l1Var4;
                                if (k1VarM != null) {
                                    k1VarM.b(l1Var4);
                                    this.f312253o = k1VarM.d();
                                }
                                this.f312247f |= 16;
                            case 56:
                                this.f312247f |= 32;
                                this.f312254p = hVar.k();
                            case 66:
                                if ((i16 & 128) != 128) {
                                    this.f312255q = new ArrayList();
                                    i16 |= 128;
                                }
                                this.f312255q.add(hVar.g(k.f312128n, lVar));
                            case 248:
                                if ((i16 & 256) != 256) {
                                    this.f312256r = new ArrayList();
                                    i16 |= 256;
                                }
                                this.f312256r.add(Integer.valueOf(hVar.k()));
                            case 250:
                                int iD = hVar.d(hVar.k());
                                if ((i16 & 256) != 256 && hVar.b() > 0) {
                                    this.f312256r = new ArrayList();
                                    i16 |= 256;
                                }
                                while (hVar.b() > 0) {
                                    this.f312256r.add(Integer.valueOf(hVar.k()));
                                }
                                hVar.c(iD);
                                break;
                            default:
                                J2 = j(hVar, jVarJ, lVar, iN);
                                if (J2 == 0) {
                                    z16 = true;
                                }
                        }
                    } catch (uj5.z e16) {
                        e16.f373541d = this;
                        throw e16;
                    } catch (IOException e17) {
                        uj5.z zVar = new uj5.z(e17.getMessage());
                        zVar.f373541d = this;
                        throw zVar;
                    }
                } catch (Throwable th6) {
                    if ((i16 & 4) == J2) {
                        this.f312250i = Collections.unmodifiableList(this.f312250i);
                    }
                    if ((i16 & 128) == 128) {
                        this.f312255q = Collections.unmodifiableList(this.f312255q);
                    }
                    if ((i16 & 256) == 256) {
                        this.f312256r = Collections.unmodifiableList(this.f312256r);
                    }
                    try {
                        jVarJ.i();
                    } catch (IOException unused) {
                    } catch (Throwable th7) {
                        this.f312246e = fVarM.c();
                        throw th7;
                    }
                    this.f312246e = fVarM.c();
                    h();
                    throw th6;
                }
            } else {
                if ((i16 & 4) == 4) {
                    this.f312250i = Collections.unmodifiableList(this.f312250i);
                }
                if ((i16 & 128) == 128) {
                    this.f312255q = Collections.unmodifiableList(this.f312255q);
                }
                if ((i16 & 256) == 256) {
                    this.f312256r = Collections.unmodifiableList(this.f312256r);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused2) {
                } catch (Throwable th8) {
                    this.f312246e = fVarM.c();
                    throw th8;
                }
                this.f312246e = fVarM.c();
                h();
                return;
            }
        }
    }
}
