package nj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class z extends uj5.v implements uj5.i0 {

    /* renamed from: o */
    public static final z f312405o;

    /* renamed from: p */
    public static final uj5.j0 f312406p = new v();

    /* renamed from: d */
    public final uj5.g f312407d;

    /* renamed from: e */
    public int f312408e;

    /* renamed from: f */
    public x f312409f;

    /* renamed from: g */
    public List f312410g;

    /* renamed from: h */
    public g0 f312411h;

    /* renamed from: i */
    public y f312412i;

    /* renamed from: m */
    public byte f312413m;

    /* renamed from: n */
    public int f312414n;

    static {
        z zVar = new z(true);
        f312405o = zVar;
        zVar.f312409f = x.RETURNS_CONSTANT;
        zVar.f312410g = Collections.emptyList();
        zVar.f312411h = g0.f312025r;
        zVar.f312412i = y.AT_MOST_ONCE;
    }

    public z(uj5.p pVar, a aVar) {
        super(pVar);
        this.f312413m = (byte) -1;
        this.f312414n = -1;
        this.f312407d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        if ((this.f312408e & 1) == 1) {
            jVar.l(1, this.f312409f.f312376d);
        }
        for (int i16 = 0; i16 < this.f312410g.size(); i16++) {
            jVar.o(2, (uj5.h0) this.f312410g.get(i16));
        }
        if ((this.f312408e & 2) == 2) {
            jVar.o(3, this.f312411h);
        }
        if ((this.f312408e & 4) == 4) {
            jVar.l(4, this.f312412i.f312388d);
        }
        jVar.r(this.f312407d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312414n;
        if (i16 != -1) {
            return i16;
        }
        int iA = (this.f312408e & 1) == 1 ? uj5.j.a(1, this.f312409f.f312376d) + 0 : 0;
        for (int i17 = 0; i17 < this.f312410g.size(); i17++) {
            iA += uj5.j.d(2, (uj5.h0) this.f312410g.get(i17));
        }
        if ((this.f312408e & 2) == 2) {
            iA += uj5.j.d(3, this.f312411h);
        }
        if ((this.f312408e & 4) == 4) {
            iA += uj5.j.a(4, this.f312412i.f312388d);
        }
        int size = iA + this.f312407d.size();
        this.f312414n = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312413m;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f312410g.size(); i16++) {
            if (!((g0) this.f312410g.get(i16)).isInitialized()) {
                this.f312413m = (byte) 0;
                return false;
            }
        }
        if (!((this.f312408e & 2) == 2) || this.f312411h.isInitialized()) {
            this.f312413m = (byte) 1;
            return true;
        }
        this.f312413m = (byte) 0;
        return false;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new w();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        w wVar = new w();
        wVar.d(this);
        return wVar;
    }

    public z(boolean z16) {
        this.f312413m = (byte) -1;
        this.f312414n = -1;
        this.f312407d = uj5.g.f373453d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4 */
    public z(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312413m = (byte) -1;
        this.f312414n = -1;
        x xVar = x.RETURNS_CONSTANT;
        this.f312409f = xVar;
        this.f312410g = Collections.emptyList();
        this.f312411h = g0.f312025r;
        y yVar = y.AT_MOST_ONCE;
        this.f312412i = yVar;
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        char c16 = 0;
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    if (iN != 0) {
                        y yVar2 = null;
                        x xVar2 = null;
                        e0 e0Var = null;
                        if (iN == 8) {
                            int iK = hVar.k();
                            if (iK == 0) {
                                xVar2 = xVar;
                            } else if (iK == 1) {
                                xVar2 = x.CALLS;
                            } else if (iK == 2) {
                                xVar2 = x.RETURNS_NOT_NULL;
                            }
                            if (xVar2 == null) {
                                jVarJ.v(iN);
                                jVarJ.v(iK);
                            } else {
                                this.f312408e |= 1;
                                this.f312409f = xVar2;
                            }
                        } else if (iN == 18) {
                            int i16 = (c16 == true ? 1 : 0) & 2;
                            c16 = c16;
                            if (i16 != 2) {
                                this.f312410g = new ArrayList();
                                c16 = (c16 == true ? 1 : 0) | 2;
                            }
                            this.f312410g.add(hVar.g(g0.f312026s, lVar));
                        } else if (iN == 26) {
                            if ((this.f312408e & 2) == 2) {
                                g0 g0Var = this.f312411h;
                                g0Var.getClass();
                                e0Var = new e0();
                                e0Var.d(g0Var);
                            }
                            g0 g0Var2 = (g0) hVar.g(g0.f312026s, lVar);
                            this.f312411h = g0Var2;
                            if (e0Var != null) {
                                e0Var.d(g0Var2);
                                this.f312411h = e0Var.c();
                            }
                            this.f312408e |= 2;
                        } else if (iN != 32) {
                            if (!hVar.q(iN, jVarJ)) {
                            }
                        } else {
                            int iK2 = hVar.k();
                            if (iK2 == 0) {
                                yVar2 = yVar;
                            } else if (iK2 == 1) {
                                yVar2 = y.EXACTLY_ONCE;
                            } else if (iK2 == 2) {
                                yVar2 = y.AT_LEAST_ONCE;
                            }
                            if (yVar2 == null) {
                                jVarJ.v(iN);
                                jVarJ.v(iK2);
                            } else {
                                this.f312408e |= 4;
                                this.f312412i = yVar2;
                            }
                        }
                    }
                    z16 = true;
                } catch (uj5.z e16) {
                    e16.f373541d = this;
                    throw e16;
                } catch (IOException e17) {
                    uj5.z zVar = new uj5.z(e17.getMessage());
                    zVar.f373541d = this;
                    throw zVar;
                }
            } catch (Throwable th6) {
                if (((c16 == true ? 1 : 0) & 2) == 2) {
                    this.f312410g = Collections.unmodifiableList(this.f312410g);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312407d = fVarM.c();
                    throw th7;
                }
                this.f312407d = fVarM.c();
                throw th6;
            }
        }
        if (((c16 == true ? 1 : 0) & 2) == 2) {
            this.f312410g = Collections.unmodifiableList(this.f312410g);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312407d = fVarM.c();
            throw th8;
        }
        this.f312407d = fVarM.c();
    }
}
