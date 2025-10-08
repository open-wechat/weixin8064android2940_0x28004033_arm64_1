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
import com.google.protobuf.w6;
import com.google.protobuf.wa;
import com.google.protobuf.y6;
import com.tencent.mm.plugin.appbrand.jsapi.share.i1;
import java.io.IOException;

/* loaded from: classes14.dex */
public final class v extends l6 implements r8 {

    /* renamed from: m, reason: collision with root package name */
    public static final v f64098m = new v();

    /* renamed from: n, reason: collision with root package name */
    public static final e9 f64099n = new t();

    /* renamed from: d, reason: collision with root package name */
    public int f64100d;

    /* renamed from: e, reason: collision with root package name */
    public double f64101e;

    /* renamed from: f, reason: collision with root package name */
    public double f64102f;

    /* renamed from: g, reason: collision with root package name */
    public double f64103g;

    /* renamed from: h, reason: collision with root package name */
    public double f64104h;

    /* renamed from: i, reason: collision with root package name */
    public byte f64105i;

    public v(q5 q5Var, g gVar) {
        super(q5Var);
        this.f64105i = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v)) {
            return super.equals(obj);
        }
        v vVar = (v) obj;
        if (i() != vVar.i()) {
            return false;
        }
        if ((i() && Double.doubleToLongBits(this.f64101e) != Double.doubleToLongBits(vVar.f64101e)) || j() != vVar.j()) {
            return false;
        }
        if ((j() && Double.doubleToLongBits(this.f64102f) != Double.doubleToLongBits(vVar.f64102f)) || h() != vVar.h()) {
            return false;
        }
        if ((!h() || Double.doubleToLongBits(this.f64103g) == Double.doubleToLongBits(vVar.f64103g)) && g() == vVar.g()) {
            return (!g() || Double.doubleToLongBits(this.f64104h) == Double.doubleToLongBits(vVar.f64104h)) && this.unknownFields.equals(vVar.unknownFields);
        }
        return false;
    }

    public boolean g() {
        return (this.f64100d & 8) != 0;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f64098m;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iE = (this.f64100d & 1) != 0 ? 0 + com.google.protobuf.k0.e(1, this.f64101e) : 0;
        if ((this.f64100d & 2) != 0) {
            iE += com.google.protobuf.k0.e(2, this.f64102f);
        }
        if ((this.f64100d & 4) != 0) {
            iE += com.google.protobuf.k0.e(3, this.f64103g);
        }
        if ((this.f64100d & 8) != 0) {
            iE += com.google.protobuf.k0.e(4, this.f64104h);
        }
        int serializedSize = iE + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean h() {
        return (this.f64100d & 4) != 0;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = i1.CTRL_INDEX + l0.f64038o.hashCode();
        if (i()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + w6.b(Double.doubleToLongBits(this.f64101e));
        }
        if (j()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + w6.b(Double.doubleToLongBits(this.f64102f));
        }
        if (h()) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + w6.b(Double.doubleToLongBits(this.f64103g));
        }
        if (g()) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + w6.b(Double.doubleToLongBits(this.f64104h));
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public boolean i() {
        return (this.f64100d & 1) != 0;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64039p;
        j6Var.c(v.class, u.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f64105i;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!i()) {
            this.f64105i = (byte) 0;
            return false;
        }
        if (!j()) {
            this.f64105i = (byte) 0;
            return false;
        }
        if (!h()) {
            this.f64105i = (byte) 0;
            return false;
        }
        if (g()) {
            this.f64105i = (byte) 1;
            return true;
        }
        this.f64105i = (byte) 0;
        return false;
    }

    public boolean j() {
        return (this.f64100d & 2) != 0;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public u toBuilder() {
        if (this == f64098m) {
            return new u(null);
        }
        u uVar = new u(null);
        uVar.e(this);
        return uVar;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f64098m.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new v();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f64100d & 1) != 0) {
            k0Var.B(1, this.f64101e);
        }
        if ((this.f64100d & 2) != 0) {
            k0Var.B(2, this.f64102f);
        }
        if ((this.f64100d & 4) != 0) {
            k0Var.B(3, this.f64103g);
        }
        if ((this.f64100d & 8) != 0) {
            k0Var.B(4, this.f64104h);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f64098m;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f64098m.toBuilder();
    }

    public v() {
        this.f64105i = (byte) -1;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new u(r5Var, null);
    }

    public v(com.google.protobuf.d0 d0Var, t4 t4Var, g gVar) {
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
                            if (iF == 9) {
                                this.f64100d |= 1;
                                this.f64101e = d0Var.n();
                            } else if (iF == 17) {
                                this.f64100d |= 2;
                                this.f64102f = d0Var.n();
                            } else if (iF == 25) {
                                this.f64100d |= 4;
                                this.f64103g = d0Var.n();
                            } else if (iF != 33) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                this.f64100d |= 8;
                                this.f64104h = d0Var.n();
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
