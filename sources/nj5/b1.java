package nj5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class b1 extends uj5.v implements uj5.i0 {

    /* renamed from: h */
    public static final b1 f311937h;

    /* renamed from: i */
    public static final uj5.j0 f311938i = new v0();

    /* renamed from: d */
    public final uj5.g f311939d;

    /* renamed from: e */
    public List f311940e;

    /* renamed from: f */
    public byte f311941f;

    /* renamed from: g */
    public int f311942g;

    static {
        b1 b1Var = new b1(true);
        f311937h = b1Var;
        b1Var.f311940e = Collections.emptyList();
    }

    public b1(uj5.p pVar, a aVar) {
        super(pVar);
        this.f311941f = (byte) -1;
        this.f311942g = -1;
        this.f311939d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        for (int i16 = 0; i16 < this.f311940e.size(); i16++) {
            jVar.o(1, (uj5.h0) this.f311940e.get(i16));
        }
        jVar.r(this.f311939d);
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f311942g;
        if (i16 != -1) {
            return i16;
        }
        int iD = 0;
        for (int i17 = 0; i17 < this.f311940e.size(); i17++) {
            iD += uj5.j.d(1, (uj5.h0) this.f311940e.get(i17));
        }
        int size = iD + this.f311939d.size();
        this.f311942g = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f311941f;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f311940e.size(); i16++) {
            if (!((a1) this.f311940e.get(i16)).isInitialized()) {
                this.f311941f = (byte) 0;
                return false;
            }
        }
        this.f311941f = (byte) 1;
        return true;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new w0();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        w0 w0Var = new w0();
        w0Var.d(this);
        return w0Var;
    }

    public b1(boolean z16) {
        this.f311941f = (byte) -1;
        this.f311942g = -1;
        this.f311939d = uj5.g.f373453d;
    }

    public b1(uj5.h hVar, uj5.l lVar, a aVar) {
        this.f311941f = (byte) -1;
        this.f311942g = -1;
        this.f311940e = Collections.emptyList();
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
                                this.f311940e = new ArrayList();
                                z17 |= true;
                            }
                            this.f311940e.add(hVar.g(a1.f311920o, lVar));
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
                    this.f311940e = Collections.unmodifiableList(this.f311940e);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f311939d = fVarM.c();
                    throw th7;
                }
                this.f311939d = fVarM.c();
                throw th6;
            }
        }
        if (z17 & true) {
            this.f311940e = Collections.unmodifiableList(this.f311940e);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f311939d = fVarM.c();
            throw th8;
        }
        this.f311939d = fVarM.c();
    }
}
