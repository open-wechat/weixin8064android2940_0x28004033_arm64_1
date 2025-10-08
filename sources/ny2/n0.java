package ny2;

import com.google.protobuf.e9;
import com.google.protobuf.j6;
import com.google.protobuf.j8;
import com.google.protobuf.k6;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.n8;
import com.google.protobuf.o8;
import com.google.protobuf.q5;
import com.google.protobuf.r5;
import com.google.protobuf.r8;
import com.google.protobuf.sa;
import com.google.protobuf.t4;
import com.google.protobuf.w6;
import com.google.protobuf.wa;
import com.google.protobuf.y6;
import com.tencent.mm.plugin.appbrand.jsapi.share.i1;
import java.io.IOException;

/* loaded from: classes14.dex */
public final class n0 extends l6 implements r8 {

    /* renamed from: m, reason: collision with root package name */
    public static final n0 f315421m = new n0();

    /* renamed from: n, reason: collision with root package name */
    public static final e9 f315422n = new l0();

    /* renamed from: d, reason: collision with root package name */
    public int f315423d;

    /* renamed from: e, reason: collision with root package name */
    public long f315424e;

    /* renamed from: f, reason: collision with root package name */
    public double f315425f;

    /* renamed from: g, reason: collision with root package name */
    public volatile Object f315426g;

    /* renamed from: h, reason: collision with root package name */
    public long f315427h;

    /* renamed from: i, reason: collision with root package name */
    public byte f315428i;

    public n0(q5 q5Var, a aVar) {
        super(q5Var);
        this.f315428i = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return super.equals(obj);
        }
        n0 n0Var = (n0) obj;
        int i16 = this.f315423d;
        boolean z16 = (i16 & 1) != 0;
        int i17 = n0Var.f315423d;
        if (z16 != ((i17 & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && this.f315424e != n0Var.f315424e) {
            return false;
        }
        if (((i16 & 2) != 0) != ((i17 & 2) != 0)) {
            return false;
        }
        if (((i16 & 2) != 0) && Double.doubleToLongBits(this.f315425f) != Double.doubleToLongBits(n0Var.f315425f)) {
            return false;
        }
        int i18 = this.f315423d;
        if (((i18 & 4) != 0) != ((n0Var.f315423d & 4) != 0)) {
            return false;
        }
        if (((i18 & 4) != 0) && !getStringValue().equals(n0Var.getStringValue())) {
            return false;
        }
        int i19 = this.f315423d;
        if (((i19 & 8) != 0) != ((n0Var.f315423d & 8) != 0)) {
            return false;
        }
        return (!((i19 & 8) != 0) || this.f315427h == n0Var.f315427h) && this.unknownFields.equals(n0Var.unknownFields);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public m0 toBuilder() {
        if (this == f315421m) {
            return new m0(null);
        }
        m0 m0Var = new m0(null);
        m0Var.f(this);
        return m0Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f315421m;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iM = (this.f315423d & 1) != 0 ? 0 + com.google.protobuf.k0.m(1, this.f315424e) : 0;
        if ((this.f315423d & 2) != 0) {
            iM += com.google.protobuf.k0.e(2, this.f315425f);
        }
        if ((this.f315423d & 4) != 0) {
            iM += l6.computeStringSize(3, this.f315426g);
        }
        if ((this.f315423d & 8) != 0) {
            iM += com.google.protobuf.k0.s(5, this.f315427h);
        }
        int serializedSize = iM + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public String getStringValue() {
        Object obj = this.f315426g;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315426g = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = o0.f315436e.hashCode() + i1.CTRL_INDEX;
        if ((this.f315423d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + w6.b(this.f315424e);
        }
        if ((this.f315423d & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + w6.b(Double.doubleToLongBits(this.f315425f));
        }
        if ((this.f315423d & 4) != 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getStringValue().hashCode();
        }
        if ((this.f315423d & 8) != 0) {
            iHashCode = (((iHashCode * 37) + 5) * 53) + w6.b(this.f315427h);
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315437f;
        j6Var.c(n0.class, m0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f315428i;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f315428i = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f315421m.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new n0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f315423d & 1) != 0) {
            k0Var.T(1, this.f315424e);
        }
        if ((this.f315423d & 2) != 0) {
            k0Var.B(2, this.f315425f);
        }
        if ((this.f315423d & 4) != 0) {
            l6.writeString(k0Var, 3, this.f315426g);
        }
        if ((this.f315423d & 8) != 0) {
            k0Var.T(5, this.f315427h);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f315421m;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f315421m.toBuilder();
    }

    public n0() {
        this.f315428i = (byte) -1;
        this.f315426g = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new m0(r5Var, null);
    }

    public n0(com.google.protobuf.d0 d0Var, t4 t4Var, a aVar) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 8) {
                            this.f315423d |= 1;
                            this.f315424e = d0Var.u();
                        } else if (iF == 17) {
                            this.f315423d |= 2;
                            this.f315425f = d0Var.n();
                        } else if (iF == 26) {
                            com.google.protobuf.y yVarM = d0Var.m();
                            this.f315423d |= 4;
                            this.f315426g = yVarM;
                        } else if (iF != 40) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f315423d |= 8;
                            this.f315427h = d0Var.H();
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = this;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = this;
                    throw y6Var;
                }
            } finally {
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }
}
