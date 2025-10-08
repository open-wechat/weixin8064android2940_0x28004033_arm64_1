package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class d1 extends l6 implements r8 {

    /* renamed from: n */
    public static final d1 f26611n = new d1();

    /* renamed from: o */
    public static final e9 f26612o = new y0();

    /* renamed from: d */
    public int f26613d;

    /* renamed from: e */
    public volatile Object f26614e;

    /* renamed from: f */
    public List f26615f;

    /* renamed from: g */
    public g1 f26616g;

    /* renamed from: h */
    public List f26617h;

    /* renamed from: i */
    public g7 f26618i;

    /* renamed from: m */
    public byte f26619m;

    public d1(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f26619m = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return super.equals(obj);
        }
        d1 d1Var = (d1) obj;
        int i16 = this.f26613d;
        if (((i16 & 1) != 0) != ((d1Var.f26613d & 1) != 0)) {
            return false;
        }
        if ((!((i16 & 1) != 0) || getName().equals(d1Var.getName())) && this.f26615f.equals(d1Var.f26615f) && g() == d1Var.g()) {
            return (!g() || f().equals(d1Var.f())) && this.f26617h.equals(d1Var.f26617h) && this.f26618i.equals(d1Var.f26618i) && this.unknownFields.equals(d1Var.unknownFields);
        }
        return false;
    }

    public g1 f() {
        g1 g1Var = this.f26616g;
        return g1Var == null ? g1.f26711m : g1Var;
    }

    public boolean g() {
        return (this.f26613d & 2) != 0;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26611n;
    }

    public String getName() {
        Object obj = this.f26614e;
        if (obj instanceof String) {
            return (String) obj;
        }
        y yVar = (y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f26614e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f26613d & 1) != 0 ? l6.computeStringSize(1, this.f26614e) + 0 : 0;
        for (int i17 = 0; i17 < this.f26615f.size(); i17++) {
            iComputeStringSize += k0.n(2, (o8) this.f26615f.get(i17));
        }
        if ((this.f26613d & 2) != 0) {
            iComputeStringSize += k0.n(3, f());
        }
        for (int i18 = 0; i18 < this.f26617h.size(); i18++) {
            iComputeStringSize += k0.n(4, (o8) this.f26617h.get(i18));
        }
        int iComputeStringSizeNoTag = 0;
        for (int i19 = 0; i19 < this.f26618i.size(); i19++) {
            iComputeStringSizeNoTag += l6.computeStringSizeNoTag(this.f26618i.getRaw(i19));
        }
        int size = iComputeStringSize + iComputeStringSizeNoTag + (this.f26618i.size() * 1) + this.unknownFields.getSerializedSize();
        this.memoizedSize = size;
        return size;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: h */
    public z0 toBuilder() {
        if (this == f26611n) {
            return new z0(null);
        }
        z0 z0Var = new z0(null);
        z0Var.g(this);
        return z0Var;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = p3.f27012o.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f26613d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
        }
        if (this.f26615f.size() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f26615f.hashCode();
        }
        if (g()) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + f().hashCode();
        }
        if (this.f26617h.size() > 0) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + this.f26617h.hashCode();
        }
        if (this.f26618i.size() > 0) {
            iHashCode = (((iHashCode * 37) + 5) * 53) + this.f26618i.hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27013p;
        j6Var.c(d1.class, z0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26619m;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f26615f.size(); i16++) {
            if (!((j1) this.f26615f.get(i16)).isInitialized()) {
                this.f26619m = (byte) 0;
                return false;
            }
        }
        if (!g() || f().isInitialized()) {
            this.f26619m = (byte) 1;
            return true;
        }
        this.f26619m = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26611n.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new d1();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        if ((this.f26613d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f26614e);
        }
        for (int i16 = 0; i16 < this.f26615f.size(); i16++) {
            k0Var.J(2, (o8) this.f26615f.get(i16));
        }
        if ((this.f26613d & 2) != 0) {
            k0Var.J(3, f());
        }
        for (int i17 = 0; i17 < this.f26617h.size(); i17++) {
            k0Var.J(4, (o8) this.f26617h.get(i17));
        }
        for (int i18 = 0; i18 < this.f26618i.size(); i18++) {
            l6.writeString(k0Var, 5, this.f26618i.getRaw(i18));
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26611n;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26611n.toBuilder();
    }

    public d1() {
        this.f26619m = (byte) -1;
        this.f26614e = "";
        this.f26615f = Collections.emptyList();
        this.f26617h = Collections.emptyList();
        this.f26618i = f7.f26702f;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new z0(r5Var, null);
    }
}
