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
public final class u0 extends l6 implements r8 {

    /* renamed from: i, reason: collision with root package name */
    public static final u0 f301090i = new u0();

    /* renamed from: m, reason: collision with root package name */
    public static final e9 f301091m = new s0();

    /* renamed from: d, reason: collision with root package name */
    public volatile Object f301092d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f301093e;

    /* renamed from: f, reason: collision with root package name */
    public long f301094f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f301095g;

    /* renamed from: h, reason: collision with root package name */
    public byte f301096h;

    public u0(q5 q5Var, s0 s0Var) {
        super(q5Var);
        this.f301096h = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return super.equals(obj);
        }
        u0 u0Var = (u0) obj;
        return h().equals(u0Var.h()) && g().equals(u0Var.g()) && this.f301094f == u0Var.f301094f && this.f301095g == u0Var.f301095g && this.unknownFields.equals(u0Var.unknownFields);
    }

    public String g() {
        Object obj = this.f301093e;
        if (obj instanceof String) {
            return (String) obj;
        }
        String strS = ((com.google.protobuf.y) obj).s();
        this.f301093e = strS;
        return strS;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f301090i;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        com.google.protobuf.y yVarJ;
        com.google.protobuf.y yVarJ2;
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        Object obj = this.f301092d;
        if (obj instanceof String) {
            yVarJ = com.google.protobuf.y.j((String) obj);
            this.f301092d = yVarJ;
        } else {
            yVarJ = (com.google.protobuf.y) obj;
        }
        int iComputeStringSize = yVarJ.isEmpty() ? 0 : 0 + l6.computeStringSize(1, this.f301092d);
        Object obj2 = this.f301093e;
        if (obj2 instanceof String) {
            yVarJ2 = com.google.protobuf.y.j((String) obj2);
            this.f301093e = yVarJ2;
        } else {
            yVarJ2 = (com.google.protobuf.y) obj2;
        }
        if (!yVarJ2.isEmpty()) {
            iComputeStringSize += l6.computeStringSize(2, this.f301093e);
        }
        long j16 = this.f301094f;
        if (j16 != 0) {
            iComputeStringSize += com.google.protobuf.k0.m(3, j16);
        }
        boolean z16 = this.f301095g;
        if (z16) {
            iComputeStringSize += com.google.protobuf.k0.b(4, z16);
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public String h() {
        Object obj = this.f301092d;
        if (obj instanceof String) {
            return (String) obj;
        }
        String strS = ((com.google.protobuf.y) obj).s();
        this.f301092d = strS;
        return strS;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((((((((((((((((i1.CTRL_INDEX + r0.f301061s.hashCode()) * 37) + 1) * 53) + h().hashCode()) * 37) + 2) * 53) + g().hashCode()) * 37) + 3) * 53) + w6.b(this.f301094f)) * 37) + 4) * 53) + w6.a(this.f301095g)) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public t0 toBuilder() {
        if (this == f301090i) {
            return new t0(null);
        }
        t0 t0Var = new t0(null);
        t0Var.e(this);
        return t0Var;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301062t;
        j6Var.c(u0.class, t0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f301096h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f301096h = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f301090i.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new u0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        com.google.protobuf.y yVarJ;
        com.google.protobuf.y yVarJ2;
        Object obj = this.f301092d;
        if (obj instanceof String) {
            yVarJ = com.google.protobuf.y.j((String) obj);
            this.f301092d = yVarJ;
        } else {
            yVarJ = (com.google.protobuf.y) obj;
        }
        if (!yVarJ.isEmpty()) {
            l6.writeString(k0Var, 1, this.f301092d);
        }
        Object obj2 = this.f301093e;
        if (obj2 instanceof String) {
            yVarJ2 = com.google.protobuf.y.j((String) obj2);
            this.f301093e = yVarJ2;
        } else {
            yVarJ2 = (com.google.protobuf.y) obj2;
        }
        if (!yVarJ2.isEmpty()) {
            l6.writeString(k0Var, 2, this.f301093e);
        }
        long j16 = this.f301094f;
        if (j16 != 0) {
            k0Var.T(3, j16);
        }
        boolean z16 = this.f301095g;
        if (z16) {
            k0Var.x(4, z16);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f301090i;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f301090i.toBuilder();
    }

    public u0() {
        this.f301096h = (byte) -1;
        this.f301092d = "";
        this.f301093e = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new t0(r5Var, null);
    }

    public u0(com.google.protobuf.d0 d0Var, t4 t4Var, s0 s0Var) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 10) {
                            this.f301092d = d0Var.E();
                        } else if (iF == 18) {
                            this.f301093e = d0Var.E();
                        } else if (iF == 24) {
                            this.f301094f = d0Var.u();
                        } else if (iF != 32) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f301095g = d0Var.l();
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
