package nj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class u extends uj5.v implements uj5.i0 {

    /* renamed from: h, reason: collision with root package name */
    public static final u f312329h;

    /* renamed from: i, reason: collision with root package name */
    public static final uj5.j0 f312330i = new s();

    /* renamed from: d, reason: collision with root package name */
    public final uj5.g f312331d;

    /* renamed from: e, reason: collision with root package name */
    public List f312332e;

    /* renamed from: f, reason: collision with root package name */
    public byte f312333f;

    /* renamed from: g, reason: collision with root package name */
    public int f312334g;

    static {
        u uVar = new u(true);
        f312329h = uVar;
        uVar.f312332e = Collections.emptyList();
    }

    public u(uj5.p pVar, a aVar) {
        super(pVar);
        this.f312333f = (byte) -1;
        this.f312334g = -1;
        this.f312331d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        for (int i16 = 0; i16 < this.f312332e.size(); i16++) {
            jVar.o(1, (uj5.h0) this.f312332e.get(i16));
        }
        jVar.r(this.f312331d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312334g;
        if (i16 != -1) {
            return i16;
        }
        int iD = 0;
        for (int i17 = 0; i17 < this.f312332e.size(); i17++) {
            iD += uj5.j.d(1, (uj5.h0) this.f312332e.get(i17));
        }
        int size = iD + this.f312331d.size();
        this.f312334g = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312333f;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f312332e.size(); i16++) {
            if (!((z) this.f312332e.get(i16)).isInitialized()) {
                this.f312333f = (byte) 0;
                return false;
            }
        }
        this.f312333f = (byte) 1;
        return true;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new t();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        t tVar = new t();
        tVar.d(this);
        return tVar;
    }

    public u(boolean z16) {
        this.f312333f = (byte) -1;
        this.f312334g = -1;
        this.f312331d = uj5.g.f373453d;
    }

    public u(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f312333f = (byte) -1;
        this.f312334g = -1;
        this.f312332e = Collections.emptyList();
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
                                this.f312332e = new ArrayList();
                                z17 |= true;
                            }
                            this.f312332e.add(hVar.g(z.f312406p, lVar));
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
                    this.f312332e = Collections.unmodifiableList(this.f312332e);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312331d = fVarM.c();
                    throw th7;
                }
                this.f312331d = fVarM.c();
                throw th6;
            }
        }
        if (z17 & true) {
            this.f312332e = Collections.unmodifiableList(this.f312332e);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312331d = fVarM.c();
            throw th8;
        }
        this.f312331d = fVarM.c();
    }
}
