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
public final class k0 extends l6 implements r8 {

    /* renamed from: m, reason: collision with root package name */
    public static final k0 f64014m = new k0();

    /* renamed from: n, reason: collision with root package name */
    public static final e9 f64015n = new i0();

    /* renamed from: d, reason: collision with root package name */
    public int f64016d;

    /* renamed from: e, reason: collision with root package name */
    public int f64017e;

    /* renamed from: f, reason: collision with root package name */
    public int f64018f;

    /* renamed from: g, reason: collision with root package name */
    public int f64019g;

    /* renamed from: h, reason: collision with root package name */
    public int f64020h;

    /* renamed from: i, reason: collision with root package name */
    public byte f64021i;

    public k0(q5 q5Var, g gVar) {
        super(q5Var);
        this.f64021i = (byte) -1;
    }

    public static j0 i() {
        return f64014m.toBuilder();
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return super.equals(obj);
        }
        k0 k0Var = (k0) obj;
        if (g() != k0Var.g()) {
            return false;
        }
        if ((g() && this.f64017e != k0Var.f64017e) || h() != k0Var.h()) {
            return false;
        }
        if ((h() && this.f64018f != k0Var.f64018f) || hasWidth() != k0Var.hasWidth()) {
            return false;
        }
        if ((!hasWidth() || this.f64019g == k0Var.f64019g) && hasHeight() == k0Var.hasHeight()) {
            return (!hasHeight() || this.f64020h == k0Var.f64020h) && this.unknownFields.equals(k0Var.unknownFields);
        }
        return false;
    }

    public boolean g() {
        return (this.f64016d & 1) != 0;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f64014m;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iK = (this.f64016d & 1) != 0 ? 0 + com.google.protobuf.k0.k(1, this.f64017e) : 0;
        if ((this.f64016d & 2) != 0) {
            iK += com.google.protobuf.k0.k(2, this.f64018f);
        }
        if ((this.f64016d & 4) != 0) {
            iK += com.google.protobuf.k0.k(3, this.f64019g);
        }
        if ((this.f64016d & 8) != 0) {
            iK += com.google.protobuf.k0.k(4, this.f64020h);
        }
        int serializedSize = iK + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean h() {
        return (this.f64016d & 2) != 0;
    }

    public boolean hasHeight() {
        return (this.f64016d & 8) != 0;
    }

    public boolean hasWidth() {
        return (this.f64016d & 4) != 0;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = i1.CTRL_INDEX + l0.f64024a.hashCode();
        if (g()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f64017e;
        }
        if (h()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f64018f;
        }
        if (hasWidth()) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + this.f64019g;
        }
        if (hasHeight()) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + this.f64020h;
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64025b;
        j6Var.c(k0.class, j0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f64021i;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!g()) {
            this.f64021i = (byte) 0;
            return false;
        }
        if (!h()) {
            this.f64021i = (byte) 0;
            return false;
        }
        if (!hasWidth()) {
            this.f64021i = (byte) 0;
            return false;
        }
        if (hasHeight()) {
            this.f64021i = (byte) 1;
            return true;
        }
        this.f64021i = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public j0 toBuilder() {
        if (this == f64014m) {
            return new j0(null);
        }
        j0 j0Var = new j0(null);
        j0Var.f(this);
        return j0Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return i();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new k0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f64016d & 1) != 0) {
            k0Var.H(1, this.f64017e);
        }
        if ((this.f64016d & 2) != 0) {
            k0Var.H(2, this.f64018f);
        }
        if ((this.f64016d & 4) != 0) {
            k0Var.H(3, this.f64019g);
        }
        if ((this.f64016d & 8) != 0) {
            k0Var.H(4, this.f64020h);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f64014m;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return i();
    }

    public k0() {
        this.f64021i = (byte) -1;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new j0(r5Var, null);
    }

    public k0(com.google.protobuf.d0 d0Var, t4 t4Var, g gVar) {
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
                            this.f64016d |= 1;
                            this.f64017e = d0Var.t();
                        } else if (iF == 16) {
                            this.f64016d |= 2;
                            this.f64018f = d0Var.t();
                        } else if (iF == 24) {
                            this.f64016d |= 4;
                            this.f64019g = d0Var.t();
                        } else if (iF != 32) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f64016d |= 8;
                            this.f64020h = d0Var.t();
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
