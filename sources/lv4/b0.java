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
import com.google.protobuf.wa;
import com.google.protobuf.y6;
import com.tencent.mm.plugin.appbrand.jsapi.share.i1;
import java.io.IOException;

/* loaded from: classes14.dex */
public final class b0 extends l6 implements r8 {

    /* renamed from: g, reason: collision with root package name */
    public static final b0 f300881g = new b0();

    /* renamed from: h, reason: collision with root package name */
    public static final e9 f300882h = new z();

    /* renamed from: d, reason: collision with root package name */
    public int f300883d;

    /* renamed from: e, reason: collision with root package name */
    public com.google.protobuf.y f300884e;

    /* renamed from: f, reason: collision with root package name */
    public byte f300885f;

    public b0(q5 q5Var, z zVar) {
        super(q5Var);
        this.f300885f = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return super.equals(obj);
        }
        b0 b0Var = (b0) obj;
        return this.f300883d == b0Var.f300883d && this.f300884e.equals(b0Var.f300884e) && this.unknownFields.equals(b0Var.unknownFields);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public a0 toBuilder() {
        if (this == f300881g) {
            return new a0(null);
        }
        a0 a0Var = new a0(null);
        a0Var.e(this);
        return a0Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f300881g;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int i17 = this.f300883d;
        int iQ = i17 != 0 ? 0 + com.google.protobuf.k0.q(1, i17) : 0;
        if (!this.f300884e.isEmpty()) {
            iQ += com.google.protobuf.k0.c(2, this.f300884e);
        }
        int serializedSize = iQ + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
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
        int iHashCode = ((((((((((i1.CTRL_INDEX + r0.f301053k.hashCode()) * 37) + 1) * 53) + this.f300883d) * 37) + 2) * 53) + this.f300884e.hashCode()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301054l;
        j6Var.c(b0.class, a0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f300885f;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f300885f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f300881g.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new b0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        int i16 = this.f300883d;
        if (i16 != 0) {
            k0Var.R(1, i16);
        }
        if (!this.f300884e.isEmpty()) {
            k0Var.z(2, this.f300884e);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f300881g;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f300881g.toBuilder();
    }

    public b0() {
        this.f300885f = (byte) -1;
        this.f300884e = com.google.protobuf.y.f27328e;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new a0(r5Var, null);
    }

    public b0(com.google.protobuf.d0 d0Var, t4 t4Var, z zVar) {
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
                                this.f300883d = d0Var.G();
                            } else if (iF != 18) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                this.f300884e = d0Var.m();
                            }
                        }
                        z16 = true;
                    } catch (y6 e16) {
                        e16.f27355d = this;
                        throw e16;
                    }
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
