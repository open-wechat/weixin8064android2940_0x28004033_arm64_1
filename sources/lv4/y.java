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
public final class y extends l6 implements r8 {

    /* renamed from: i */
    public static final y f301107i = new y();

    /* renamed from: m */
    public static final e9 f301108m = new w();

    /* renamed from: d */
    public int f301109d;

    /* renamed from: e */
    public int f301110e;

    /* renamed from: f */
    public int f301111f;

    /* renamed from: g */
    public int f301112g;

    /* renamed from: h */
    public byte f301113h;

    public y(q5 q5Var, w wVar) {
        super(q5Var);
        this.f301113h = (byte) -1;
    }

    public static x g(y yVar) {
        x builder = f301107i.toBuilder();
        builder.e(yVar);
        return builder;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return super.equals(obj);
        }
        y yVar = (y) obj;
        return this.f301109d == yVar.f301109d && this.f301110e == yVar.f301110e && this.f301111f == yVar.f301111f && this.f301112g == yVar.f301112g && this.unknownFields.equals(yVar.unknownFields);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f301107i;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int i17 = this.f301109d;
        int iK = i17 != 0 ? 0 + com.google.protobuf.k0.k(1, i17) : 0;
        int i18 = this.f301110e;
        if (i18 != 0) {
            iK += com.google.protobuf.k0.k(2, i18);
        }
        int i19 = this.f301111f;
        if (i19 != 0) {
            iK += com.google.protobuf.k0.k(3, i19);
        }
        int i26 = this.f301112g;
        if (i26 != 0) {
            iK += com.google.protobuf.k0.k(4, i26);
        }
        int serializedSize = iK + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: h */
    public x toBuilder() {
        if (this == f301107i) {
            return new x(null);
        }
        x xVar = new x(null);
        xVar.e(this);
        return xVar;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((((((((((((((((i1.CTRL_INDEX + r0.f301043a.hashCode()) * 37) + 1) * 53) + this.f301109d) * 37) + 2) * 53) + this.f301110e) * 37) + 3) * 53) + this.f301111f) * 37) + 4) * 53) + this.f301112g) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301044b;
        j6Var.c(y.class, x.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f301113h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f301113h = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f301107i.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new y();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        int i16 = this.f301109d;
        if (i16 != 0) {
            k0Var.H(1, i16);
        }
        int i17 = this.f301110e;
        if (i17 != 0) {
            k0Var.H(2, i17);
        }
        int i18 = this.f301111f;
        if (i18 != 0) {
            k0Var.H(3, i18);
        }
        int i19 = this.f301112g;
        if (i19 != 0) {
            k0Var.H(4, i19);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f301107i;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f301107i.toBuilder();
    }

    public y() {
        this.f301113h = (byte) -1;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new x(r5Var, null);
    }

    public y(com.google.protobuf.d0 d0Var, t4 t4Var, w wVar) {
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
                            this.f301109d = d0Var.t();
                        } else if (iF == 16) {
                            this.f301110e = d0Var.t();
                        } else if (iF == 24) {
                            this.f301111f = d0Var.t();
                        } else if (iF != 32) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f301112g = d0Var.t();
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
