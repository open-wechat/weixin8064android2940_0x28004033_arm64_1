package nj5;

import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class h extends uj5.v implements uj5.i0 {

    /* renamed from: v, reason: collision with root package name */
    public static final h f312044v;

    /* renamed from: w, reason: collision with root package name */
    public static final uj5.j0 f312045w = new e();

    /* renamed from: d, reason: collision with root package name */
    public final uj5.g f312046d;

    /* renamed from: e, reason: collision with root package name */
    public int f312047e;

    /* renamed from: f, reason: collision with root package name */
    public g f312048f;

    /* renamed from: g, reason: collision with root package name */
    public long f312049g;

    /* renamed from: h, reason: collision with root package name */
    public float f312050h;

    /* renamed from: i, reason: collision with root package name */
    public double f312051i;

    /* renamed from: m, reason: collision with root package name */
    public int f312052m;

    /* renamed from: n, reason: collision with root package name */
    public int f312053n;

    /* renamed from: o, reason: collision with root package name */
    public int f312054o;

    /* renamed from: p, reason: collision with root package name */
    public k f312055p;

    /* renamed from: q, reason: collision with root package name */
    public List f312056q;

    /* renamed from: r, reason: collision with root package name */
    public int f312057r;

    /* renamed from: s, reason: collision with root package name */
    public int f312058s;

    /* renamed from: t, reason: collision with root package name */
    public byte f312059t;

    /* renamed from: u, reason: collision with root package name */
    public int f312060u;

    static {
        h hVar = new h(true);
        f312044v = hVar;
        hVar.d();
    }

    public h(uj5.p pVar, a aVar) {
        super(pVar);
        this.f312059t = (byte) -1;
        this.f312060u = -1;
        this.f312046d = pVar.f373507d;
    }

    @Override // uj5.h0
    public void a(uj5.j jVar) throws IOException {
        getSerializedSize();
        if ((this.f312047e & 1) == 1) {
            jVar.l(1, this.f312048f.f312024d);
        }
        if ((this.f312047e & 2) == 2) {
            long j16 = this.f312049g;
            jVar.x(2, 0);
            jVar.w((j16 >> 63) ^ (j16 << 1));
        }
        if ((this.f312047e & 4) == 4) {
            float f16 = this.f312050h;
            jVar.x(3, 5);
            jVar.t(Float.floatToRawIntBits(f16));
        }
        if ((this.f312047e & 8) == 8) {
            double d16 = this.f312051i;
            jVar.x(4, 1);
            jVar.u(Double.doubleToRawLongBits(d16));
        }
        if ((this.f312047e & 16) == 16) {
            jVar.m(5, this.f312052m);
        }
        if ((this.f312047e & 32) == 32) {
            jVar.m(6, this.f312053n);
        }
        if ((this.f312047e & 64) == 64) {
            jVar.m(7, this.f312054o);
        }
        if ((this.f312047e & 128) == 128) {
            jVar.o(8, this.f312055p);
        }
        for (int i16 = 0; i16 < this.f312056q.size(); i16++) {
            jVar.o(9, (uj5.h0) this.f312056q.get(i16));
        }
        if ((this.f312047e & 512) == 512) {
            jVar.m(10, this.f312058s);
        }
        if ((this.f312047e & 256) == 256) {
            jVar.m(11, this.f312057r);
        }
        jVar.r(this.f312046d);
    }

    public final void d() {
        this.f312048f = g.BYTE;
        this.f312049g = 0L;
        this.f312050h = 0.0f;
        this.f312051i = 0.0d;
        this.f312052m = 0;
        this.f312053n = 0;
        this.f312054o = 0;
        this.f312055p = k.f312127m;
        this.f312056q = Collections.emptyList();
        this.f312057r = 0;
        this.f312058s = 0;
    }

    @Override // uj5.h0
    public int getSerializedSize() {
        int i16 = this.f312060u;
        if (i16 != -1) {
            return i16;
        }
        int iA = (this.f312047e & 1) == 1 ? uj5.j.a(1, this.f312048f.f312024d) + 0 : 0;
        if ((this.f312047e & 2) == 2) {
            long j16 = this.f312049g;
            iA += uj5.j.h(2) + uj5.j.g((j16 >> 63) ^ (j16 << 1));
        }
        if ((this.f312047e & 4) == 4) {
            iA += uj5.j.h(3) + 4;
        }
        if ((this.f312047e & 8) == 8) {
            iA += uj5.j.h(4) + 8;
        }
        if ((this.f312047e & 16) == 16) {
            iA += uj5.j.b(5, this.f312052m);
        }
        if ((this.f312047e & 32) == 32) {
            iA += uj5.j.b(6, this.f312053n);
        }
        if ((this.f312047e & 64) == 64) {
            iA += uj5.j.b(7, this.f312054o);
        }
        if ((this.f312047e & 128) == 128) {
            iA += uj5.j.d(8, this.f312055p);
        }
        for (int i17 = 0; i17 < this.f312056q.size(); i17++) {
            iA += uj5.j.d(9, (uj5.h0) this.f312056q.get(i17));
        }
        if ((this.f312047e & 512) == 512) {
            iA += uj5.j.b(10, this.f312058s);
        }
        if ((this.f312047e & 256) == 256) {
            iA += uj5.j.b(11, this.f312057r);
        }
        int size = iA + this.f312046d.size();
        this.f312060u = size;
        return size;
    }

    @Override // uj5.i0
    public final boolean isInitialized() {
        byte b16 = this.f312059t;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (((this.f312047e & 128) == 128) && !this.f312055p.isInitialized()) {
            this.f312059t = (byte) 0;
            return false;
        }
        for (int i16 = 0; i16 < this.f312056q.size(); i16++) {
            if (!((h) this.f312056q.get(i16)).isInitialized()) {
                this.f312059t = (byte) 0;
                return false;
            }
        }
        this.f312059t = (byte) 1;
        return true;
    }

    @Override // uj5.h0
    public uj5.g0 newBuilderForType() {
        return new f();
    }

    @Override // uj5.h0
    public uj5.g0 toBuilder() {
        f fVar = new f();
        fVar.d(this);
        return fVar;
    }

    public h(boolean z16) {
        this.f312059t = (byte) -1;
        this.f312060u = -1;
        this.f312046d = uj5.g.f373453d;
    }

    public h(uj5.h hVar, uj5.l lVar, a aVar) {
        j jVar;
        this.f312059t = (byte) -1;
        this.f312060u = -1;
        d();
        uj5.f fVarM = uj5.g.m();
        uj5.j jVarJ = uj5.j.j(fVarM, 1);
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iN = hVar.n();
                    switch (iN) {
                        case 0:
                            z16 = true;
                        case 8:
                            int iK = hVar.k();
                            g gVarA = g.a(iK);
                            if (gVarA == null) {
                                jVarJ.v(iN);
                                jVarJ.v(iK);
                            } else {
                                this.f312047e |= 1;
                                this.f312048f = gVarA;
                            }
                        case 16:
                            this.f312047e |= 2;
                            long jL = hVar.l();
                            this.f312049g = (-(jL & 1)) ^ (jL >>> 1);
                        case 29:
                            this.f312047e |= 4;
                            this.f312050h = Float.intBitsToFloat(hVar.i());
                        case 33:
                            this.f312047e |= 8;
                            this.f312051i = Double.longBitsToDouble(hVar.j());
                        case 40:
                            this.f312047e |= 16;
                            this.f312052m = hVar.k();
                        case 48:
                            this.f312047e |= 32;
                            this.f312053n = hVar.k();
                        case 56:
                            this.f312047e |= 64;
                            this.f312054o = hVar.k();
                        case 66:
                            if ((this.f312047e & 128) == 128) {
                                k kVar = this.f312055p;
                                kVar.getClass();
                                jVar = new j();
                                jVar.d(kVar);
                            } else {
                                jVar = null;
                            }
                            k kVar2 = (k) hVar.g(k.f312128n, lVar);
                            this.f312055p = kVar2;
                            if (jVar != null) {
                                jVar.d(kVar2);
                                this.f312055p = jVar.c();
                            }
                            this.f312047e |= 128;
                        case 74:
                            if ((i16 & 256) != 256) {
                                this.f312056q = new ArrayList();
                                i16 |= 256;
                            }
                            this.f312056q.add(hVar.g(f312045w, lVar));
                        case 80:
                            this.f312047e |= 512;
                            this.f312058s = hVar.k();
                        case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                            this.f312047e |= 256;
                            this.f312057r = hVar.k();
                        default:
                            if (!hVar.q(iN, jVarJ)) {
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
                if ((i16 & 256) == 256) {
                    this.f312056q = Collections.unmodifiableList(this.f312056q);
                }
                try {
                    jVarJ.i();
                } catch (IOException unused) {
                } catch (Throwable th7) {
                    this.f312046d = fVarM.c();
                    throw th7;
                }
                this.f312046d = fVarM.c();
                throw th6;
            }
        }
        if ((i16 & 256) == 256) {
            this.f312056q = Collections.unmodifiableList(this.f312056q);
        }
        try {
            jVarJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th8) {
            this.f312046d = fVarM.c();
            throw th8;
        }
        this.f312046d = fVarM.c();
    }
}
