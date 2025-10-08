package lv4;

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
public final class h0 extends l6 implements r8 {

    /* renamed from: g */
    public static final h0 f300946g = new h0();

    /* renamed from: h */
    public static final e9 f300947h = new f0();

    /* renamed from: d */
    public long f300948d;

    /* renamed from: e */
    public n0 f300949e;

    /* renamed from: f */
    public byte f300950f;

    public h0(q5 q5Var, f0 f0Var) {
        super(q5Var);
        this.f300950f = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return super.equals(obj);
        }
        h0 h0Var = (h0) obj;
        if (this.f300948d == h0Var.f300948d && h() == h0Var.h()) {
            return (!h() || g().equals(h0Var.g())) && this.unknownFields.equals(h0Var.unknownFields);
        }
        return false;
    }

    public n0 g() {
        n0 n0Var = this.f300949e;
        return n0Var == null ? n0.f301001z : n0Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f300946g;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        long j16 = this.f300948d;
        int iS = j16 != 0 ? 0 + com.google.protobuf.k0.s(1, j16) : 0;
        if (this.f300949e != null) {
            iS += com.google.protobuf.k0.n(2, g());
        }
        int serializedSize = iS + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean h() {
        return this.f300949e != null;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((i1.CTRL_INDEX + r0.A.hashCode()) * 37) + 1) * 53) + w6.b(this.f300948d);
        if (h()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + g().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: i */
    public g0 toBuilder() {
        if (this == f300946g) {
            return new g0(null);
        }
        g0 g0Var = new g0(null);
        g0Var.e(this);
        return g0Var;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.B;
        j6Var.c(h0.class, g0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f300950f;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f300950f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f300946g.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new h0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        long j16 = this.f300948d;
        if (j16 != 0) {
            k0Var.T(1, j16);
        }
        if (this.f300949e != null) {
            k0Var.J(2, g());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f300946g;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f300946g.toBuilder();
    }

    public h0() {
        this.f300950f = (byte) -1;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new g0(r5Var, null);
    }

    public h0(com.google.protobuf.d0 d0Var, t4 t4Var, f0 f0Var) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    try {
                        int iF = d0Var.F();
                        if (iF != 0) {
                            if (iF == 8) {
                                this.f300948d = d0Var.H();
                            } else if (iF != 18) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                n0 n0Var = this.f300949e;
                                m0 builder = n0Var != null ? n0Var.toBuilder() : null;
                                n0 n0Var2 = (n0) d0Var.v(n0.A, t4Var);
                                this.f300949e = n0Var2;
                                if (builder != null) {
                                    builder.e(n0Var2);
                                    this.f300949e = builder.buildPartial();
                                }
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        y6 y6Var = new y6(e16);
                        y6Var.f27355d = this;
                        throw y6Var;
                    }
                } catch (y6 e17) {
                    e17.f27355d = this;
                    throw e17;
                }
            } finally {
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }
}
