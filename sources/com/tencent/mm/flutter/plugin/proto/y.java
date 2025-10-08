package com.tencent.mm.flutter.plugin.proto;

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

    /* renamed from: h */
    public static final y f64110h = new y();

    /* renamed from: i */
    public static final e9 f64111i = new w();

    /* renamed from: d */
    public int f64112d;

    /* renamed from: e */
    public volatile Object f64113e;

    /* renamed from: f */
    public v f64114f;

    /* renamed from: g */
    public byte f64115g;

    public y(q5 q5Var, g gVar) {
        super(q5Var);
        this.f64115g = (byte) -1;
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
        if (k() != yVar.k()) {
            return false;
        }
        if ((!k() || i().equals(yVar.i())) && j() == yVar.j()) {
            return (!j() || h().equals(yVar.h())) && this.unknownFields.equals(yVar.unknownFields);
        }
        return false;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f64110h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f64112d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f64113e) : 0;
        if ((this.f64112d & 2) != 0) {
            iComputeStringSize += com.google.protobuf.k0.n(2, h());
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public v h() {
        v vVar = this.f64114f;
        return vVar == null ? v.f64098m : vVar;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = i1.CTRL_INDEX + l0.f64040q.hashCode();
        if (k()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + i().hashCode();
        }
        if (j()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + h().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public String i() {
        Object obj = this.f64113e;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f64113e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64041r;
        j6Var.c(y.class, x.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f64115g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!k()) {
            this.f64115g = (byte) 0;
            return false;
        }
        if (!j()) {
            this.f64115g = (byte) 0;
            return false;
        }
        if (h().isInitialized()) {
            this.f64115g = (byte) 1;
            return true;
        }
        this.f64115g = (byte) 0;
        return false;
    }

    public boolean j() {
        return (this.f64112d & 2) != 0;
    }

    public boolean k() {
        return (this.f64112d & 1) != 0;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: l */
    public x toBuilder() {
        if (this == f64110h) {
            return new x(null);
        }
        x xVar = new x(null);
        xVar.e(this);
        return xVar;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f64110h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new y();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f64112d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f64113e);
        }
        if ((this.f64112d & 2) != 0) {
            k0Var.J(2, h());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f64110h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f64110h.toBuilder();
    }

    public y() {
        this.f64115g = (byte) -1;
        this.f64113e = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new x(r5Var, null);
    }

    public y(com.google.protobuf.d0 d0Var, t4 t4Var, g gVar) {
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
                                com.google.protobuf.y yVarM = d0Var.m();
                                this.f64112d = 1 | this.f64112d;
                                this.f64113e = yVarM;
                            } else if (iF != 18) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                u builder = (this.f64112d & 2) != 0 ? this.f64114f.toBuilder() : null;
                                v vVar = (v) d0Var.v(v.f64099n, t4Var);
                                this.f64114f = vVar;
                                if (builder != null) {
                                    builder.e(vVar);
                                    this.f64114f = builder.buildPartial();
                                }
                                this.f64112d |= 2;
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
