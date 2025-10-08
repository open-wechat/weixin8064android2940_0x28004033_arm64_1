package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class p1 extends u5 {

    /* renamed from: g, reason: collision with root package name */
    public static final p1 f26988g = new p1();

    /* renamed from: h, reason: collision with root package name */
    public static final e9 f26989h = new n1();

    /* renamed from: e, reason: collision with root package name */
    public List f26990e;

    /* renamed from: f, reason: collision with root package name */
    public byte f26991f;

    public p1(s5 s5Var, o0 o0Var) {
        super(s5Var);
        this.f26991f = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return super.equals(obj);
        }
        p1 p1Var = (p1) obj;
        return this.f26990e.equals(p1Var.f26990e) && this.unknownFields.equals(p1Var.unknownFields) && h().equals(p1Var.h());
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26988g;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iN = 0;
        for (int i17 = 0; i17 < this.f26990e.size(); i17++) {
            iN += k0.n(999, (o8) this.f26990e.get(i17));
        }
        int iG = iN + g() + this.unknownFields.getSerializedSize();
        this.memoizedSize = iG;
        return iG;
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
        int iHashCode = p3.f27006i.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if (this.f26990e.size() > 0) {
            iHashCode = (((iHashCode * 37) + 999) * 53) + this.f26990e.hashCode();
        }
        int iHashFields = (c.hashFields(iHashCode, h()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashFields;
        return iHashFields;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27007j;
        j6Var.c(p1.class, o1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26991f;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f26990e.size(); i16++) {
            if (!((o3) this.f26990e.get(i16)).isInitialized()) {
                this.f26991f = (byte) 0;
                return false;
            }
        }
        if (f()) {
            this.f26991f = (byte) 1;
            return true;
        }
        this.f26991f = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public o1 toBuilder() {
        if (this == f26988g) {
            return new o1(null);
        }
        o1 o1Var = new o1(null);
        o1Var.l(this);
        return o1Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26988g.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new p1();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        t5 t5VarI = i();
        for (int i16 = 0; i16 < this.f26990e.size(); i16++) {
            k0Var.J(999, (o8) this.f26990e.get(i16));
        }
        t5VarI.a(536870912, k0Var);
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26988g;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26988g.toBuilder();
    }

    public p1() {
        this.f26991f = (byte) -1;
        this.f26990e = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new o1(r5Var, null);
    }
}
