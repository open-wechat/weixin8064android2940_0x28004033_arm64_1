package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class i3 extends l6 implements r8 {

    /* renamed from: f */
    public static final i3 f26803f = new i3();

    /* renamed from: g */
    public static final e9 f26804g = new d3();

    /* renamed from: d */
    public List f26805d;

    /* renamed from: e */
    public byte f26806e;

    public i3(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f26806e = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i3)) {
            return super.equals(obj);
        }
        i3 i3Var = (i3) obj;
        return this.f26805d.equals(i3Var.f26805d) && this.unknownFields.equals(i3Var.unknownFields);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: f */
    public e3 toBuilder() {
        if (this == f26803f) {
            return new e3(null);
        }
        e3 e3Var = new e3(null);
        e3Var.f(this);
        return e3Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26803f;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iN = 0;
        for (int i17 = 0; i17 < this.f26805d.size(); i17++) {
            iN += k0.n(1, (o8) this.f26805d.get(i17));
        }
        int serializedSize = iN + this.unknownFields.getSerializedSize();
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
        int iHashCode = com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX + p3.S.hashCode();
        if (this.f26805d.size() > 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f26805d.hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.T;
        j6Var.c(i3.class, e3.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26806e;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f26806e = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26803f.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new i3();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        for (int i16 = 0; i16 < this.f26805d.size(); i16++) {
            k0Var.J(1, (o8) this.f26805d.get(i16));
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26803f;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26803f.toBuilder();
    }

    public i3() {
        this.f26806e = (byte) -1;
        this.f26805d = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new e3(r5Var, null);
    }
}
