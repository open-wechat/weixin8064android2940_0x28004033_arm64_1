package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class w2 extends u5 {

    /* renamed from: g, reason: collision with root package name */
    public static final w2 f27258g = new w2();

    /* renamed from: h, reason: collision with root package name */
    public static final e9 f27259h = new u2();

    /* renamed from: e, reason: collision with root package name */
    public List f27260e;

    /* renamed from: f, reason: collision with root package name */
    public byte f27261f;

    public w2(s5 s5Var, o0 o0Var) {
        super(s5Var);
        this.f27261f = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w2)) {
            return super.equals(obj);
        }
        w2 w2Var = (w2) obj;
        return this.f27260e.equals(w2Var.f27260e) && this.unknownFields.equals(w2Var.unknownFields) && h().equals(w2Var.h());
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f27258g;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iN = 0;
        for (int i17 = 0; i17 < this.f27260e.size(); i17++) {
            iN += k0.n(999, (o8) this.f27260e.get(i17));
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
        int iHashCode = p3.E.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if (this.f27260e.size() > 0) {
            iHashCode = (((iHashCode * 37) + 999) * 53) + this.f27260e.hashCode();
        }
        int iHashFields = (c.hashFields(iHashCode, h()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashFields;
        return iHashFields;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.F;
        j6Var.c(w2.class, v2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f27261f;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f27260e.size(); i16++) {
            if (!((o3) this.f27260e.get(i16)).isInitialized()) {
                this.f27261f = (byte) 0;
                return false;
            }
        }
        if (f()) {
            this.f27261f = (byte) 1;
            return true;
        }
        this.f27261f = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public v2 toBuilder() {
        if (this == f27258g) {
            return new v2(null);
        }
        v2 v2Var = new v2(null);
        v2Var.l(this);
        return v2Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f27258g.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new w2();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        t5 t5VarI = i();
        for (int i16 = 0; i16 < this.f27260e.size(); i16++) {
            k0Var.J(999, (o8) this.f27260e.get(i16));
        }
        t5VarI.a(536870912, k0Var);
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f27258g;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f27258g.toBuilder();
    }

    public w2() {
        this.f27261f = (byte) -1;
        this.f27260e = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new v2(r5Var, null);
    }
}
