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
public final class q0 extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final q0 f301034h = new q0();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f301035i = new o0();

    /* renamed from: d, reason: collision with root package name */
    public volatile Object f301036d;

    /* renamed from: e, reason: collision with root package name */
    public long f301037e;

    /* renamed from: f, reason: collision with root package name */
    public long f301038f;

    /* renamed from: g, reason: collision with root package name */
    public byte f301039g;

    public q0(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f301039g = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return super.equals(obj);
        }
        q0 q0Var = (q0) obj;
        return g().equals(q0Var.g()) && this.f301037e == q0Var.f301037e && this.f301038f == q0Var.f301038f && this.unknownFields.equals(q0Var.unknownFields);
    }

    public String g() {
        Object obj = this.f301036d;
        if (obj instanceof String) {
            return (String) obj;
        }
        String strS = ((com.google.protobuf.y) obj).s();
        this.f301036d = strS;
        return strS;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f301034h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        com.google.protobuf.y yVarJ;
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        Object obj = this.f301036d;
        if (obj instanceof String) {
            yVarJ = com.google.protobuf.y.j((String) obj);
            this.f301036d = yVarJ;
        } else {
            yVarJ = (com.google.protobuf.y) obj;
        }
        int iComputeStringSize = yVarJ.isEmpty() ? 0 : 0 + l6.computeStringSize(1, this.f301036d);
        long j16 = this.f301037e;
        if (j16 != 0) {
            iComputeStringSize += com.google.protobuf.k0.m(2, j16);
        }
        long j17 = this.f301038f;
        if (j17 != 0) {
            iComputeStringSize += com.google.protobuf.k0.m(3, j17);
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public p0 toBuilder() {
        if (this == f301034h) {
            return new p0(null);
        }
        p0 p0Var = new p0(null);
        p0Var.e(this);
        return p0Var;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((((((((((((i1.CTRL_INDEX + r0.f301047e.hashCode()) * 37) + 1) * 53) + g().hashCode()) * 37) + 2) * 53) + w6.b(this.f301037e)) * 37) + 3) * 53) + w6.b(this.f301038f)) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301048f;
        j6Var.c(q0.class, p0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f301039g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f301039g = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f301034h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new q0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        com.google.protobuf.y yVarJ;
        Object obj = this.f301036d;
        if (obj instanceof String) {
            yVarJ = com.google.protobuf.y.j((String) obj);
            this.f301036d = yVarJ;
        } else {
            yVarJ = (com.google.protobuf.y) obj;
        }
        if (!yVarJ.isEmpty()) {
            l6.writeString(k0Var, 1, this.f301036d);
        }
        long j16 = this.f301037e;
        if (j16 != 0) {
            k0Var.T(2, j16);
        }
        long j17 = this.f301038f;
        if (j17 != 0) {
            k0Var.T(3, j17);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f301034h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f301034h.toBuilder();
    }

    public q0() {
        this.f301039g = (byte) -1;
        this.f301036d = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new p0(r5Var, null);
    }

    public q0(com.google.protobuf.d0 d0Var, t4 t4Var, o0 o0Var) {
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
                            this.f301036d = d0Var.E();
                        } else if (iF == 16) {
                            this.f301037e = d0Var.u();
                        } else if (iF != 24) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f301038f = d0Var.u();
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
