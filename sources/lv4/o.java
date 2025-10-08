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
public final class o extends l6 implements r8 {

    /* renamed from: g */
    public static final o f301021g = new o();

    /* renamed from: h */
    public static final e9 f301022h = new m();

    /* renamed from: d */
    public y f301023d;

    /* renamed from: e */
    public y f301024e;

    /* renamed from: f */
    public byte f301025f;

    public o(q5 q5Var, m mVar) {
        super(q5Var);
        this.f301025f = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return super.equals(obj);
        }
        o oVar = (o) obj;
        y yVar = this.f301023d;
        if ((yVar != null) != (oVar.f301023d != null)) {
            return false;
        }
        if ((yVar != null) && !g().equals(oVar.g())) {
            return false;
        }
        y yVar2 = this.f301024e;
        if ((yVar2 != null) != (oVar.f301024e != null)) {
            return false;
        }
        return (!(yVar2 != null) || h().equals(oVar.h())) && this.unknownFields.equals(oVar.unknownFields);
    }

    public y g() {
        y yVar = this.f301023d;
        return yVar == null ? y.f301107i : yVar;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f301021g;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iN = this.f301023d != null ? 0 + com.google.protobuf.k0.n(1, g()) : 0;
        if (this.f301024e != null) {
            iN += com.google.protobuf.k0.n(2, h());
        }
        int serializedSize = iN + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public y h() {
        y yVar = this.f301024e;
        return yVar == null ? y.f301107i : yVar;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = r0.f301045c.hashCode() + i1.CTRL_INDEX;
        if (this.f301023d != null) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + g().hashCode();
        }
        if (this.f301024e != null) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + h().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: i */
    public n toBuilder() {
        if (this == f301021g) {
            return new n(null);
        }
        n nVar = new n(null);
        nVar.f(this);
        return nVar;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301046d;
        j6Var.c(o.class, n.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f301025f;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f301025f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f301021g.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new o();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if (this.f301023d != null) {
            k0Var.J(1, g());
        }
        if (this.f301024e != null) {
            k0Var.J(2, h());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f301021g;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f301021g.toBuilder();
    }

    public o() {
        this.f301025f = (byte) -1;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new n(r5Var, null);
    }

    public o(com.google.protobuf.d0 d0Var, t4 t4Var, m mVar) {
        x builder;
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
                            if (iF == 10) {
                                y yVar = this.f301023d;
                                builder = yVar != null ? yVar.toBuilder() : null;
                                y yVar2 = (y) d0Var.v(y.f301108m, t4Var);
                                this.f301023d = yVar2;
                                if (builder != null) {
                                    builder.e(yVar2);
                                    this.f301023d = builder.buildPartial();
                                }
                            } else if (iF != 18) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                y yVar3 = this.f301024e;
                                builder = yVar3 != null ? yVar3.toBuilder() : null;
                                y yVar4 = (y) d0Var.v(y.f301108m, t4Var);
                                this.f301024e = yVar4;
                                if (builder != null) {
                                    builder.e(yVar4);
                                    this.f301024e = builder.buildPartial();
                                }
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
