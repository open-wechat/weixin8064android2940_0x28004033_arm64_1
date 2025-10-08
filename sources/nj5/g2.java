package nj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class g2 extends uj5.v implements uj5.i0 {

    /* renamed from: h */
    public static final g2 f312038h;

    /* renamed from: i */
    public static final uj5.j0 f312039i = new e2();

    /* renamed from: d */
    public final uj5.g f312040d;

    /* renamed from: e */
    public List f312041e;

    /* renamed from: f */
    public byte f312042f;

    /* renamed from: g */
    public int f312043g;

    static {
        g2 g2Var = new g2(true);
        f312038h = g2Var;
        g2Var.f312041e = Collections.emptyList();
    }

    public g2(uj5.p pVar, a aVar) {
        super(pVar);
        this.f312042f = (byte) -1;
        this.f312043g = -1;
        this.f312040d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        for (int i16 = 0; i16 < this.f312041e.size(); i16++) {
            jVar.o(1, (uj5.h0) this.f312041e.get(i16));
        }
        jVar.r(this.f312040d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312043g;
        if (i16 != -1) {
            return i16;
        }
        int iD = 0;
        for (int i17 = 0; i17 < this.f312041e.size(); i17++) {
            iD += uj5.j.d(1, (uj5.h0) this.f312041e.get(i17));
        }
        int size = iD + this.f312040d.size();
        this.f312043g = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312042f;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f312042f = (byte) 1;
        return true;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new f2();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        f2 f2Var = new f2();
        f2Var.d(this);
        return f2Var;
    }

    public g2(boolean z16) {
        this.f312042f = (byte) -1;
        this.f312043g = -1;
        this.f312040d = uj5.g.f373453d;
    }

    public g2(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312042f = (byte) -1;
        this.f312043g = -1;
        this.f312041e = Collections.emptyList();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        boolean z17 = false;
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    if (iN != 0) {
                        if (iN != 10) {
                            if (!hVar.q(iN, jVarJ)) {
                            }
                        } else {
                            if (!(z17 & true)) {
                                this.f312041e = new ArrayList();
                                z17 |= true;
                            }
                            this.f312041e.add(hVar.g(d2.f311966r, lVar));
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
                if (z17 & true) {
                    this.f312041e = Collections.unmodifiableList(this.f312041e);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312040d = fVarM.c();
                    throw th7;
                }
                this.f312040d = fVarM.c();
                throw th6;
            }
        }
        if (z17 & true) {
            this.f312041e = Collections.unmodifiableList(this.f312041e);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312040d = fVarM.c();
            throw th8;
        }
        this.f312040d = fVarM.c();
    }
}
