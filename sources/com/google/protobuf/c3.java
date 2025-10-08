package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class c3 extends u5 {

    /* renamed from: i, reason: collision with root package name */
    public static final c3 f26583i = new c3();

    /* renamed from: m, reason: collision with root package name */
    public static final e9 f26584m = new a3();

    /* renamed from: e, reason: collision with root package name */
    public int f26585e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f26586f;

    /* renamed from: g, reason: collision with root package name */
    public List f26587g;

    /* renamed from: h, reason: collision with root package name */
    public byte f26588h;

    public c3(s5 s5Var, o0 o0Var) {
        super(s5Var);
        this.f26588h = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c3)) {
            return super.equals(obj);
        }
        c3 c3Var = (c3) obj;
        int i16 = this.f26585e;
        if (((i16 & 1) != 0) != ((c3Var.f26585e & 1) != 0)) {
            return false;
        }
        return (!((i16 & 1) != 0) || this.f26586f == c3Var.f26586f) && this.f26587g.equals(c3Var.f26587g) && this.unknownFields.equals(c3Var.unknownFields) && h().equals(c3Var.h());
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26583i;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f26585e & 1) != 0 ? k0.b(33, this.f26586f) + 0 : 0;
        for (int i17 = 0; i17 < this.f26587g.size(); i17++) {
            iB += k0.n(999, (o8) this.f26587g.get(i17));
        }
        int iG = iB + g() + this.unknownFields.getSerializedSize();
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
        int iHashCode = p3.K.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f26585e & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 33) * 53) + w6.a(this.f26586f);
        }
        if (this.f26587g.size() > 0) {
            iHashCode = (((iHashCode * 37) + 999) * 53) + this.f26587g.hashCode();
        }
        int iHashFields = (c.hashFields(iHashCode, h()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashFields;
        return iHashFields;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.L;
        j6Var.c(c3.class, b3.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26588h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f26587g.size(); i16++) {
            if (!((o3) this.f26587g.get(i16)).isInitialized()) {
                this.f26588h = (byte) 0;
                return false;
            }
        }
        if (f()) {
            this.f26588h = (byte) 1;
            return true;
        }
        this.f26588h = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public b3 toBuilder() {
        if (this == f26583i) {
            return new b3(null);
        }
        b3 b3Var = new b3(null);
        b3Var.l(this);
        return b3Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26583i.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new c3();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        t5 t5VarI = i();
        if ((this.f26585e & 1) != 0) {
            k0Var.x(33, this.f26586f);
        }
        for (int i16 = 0; i16 < this.f26587g.size(); i16++) {
            k0Var.J(999, (o8) this.f26587g.get(i16));
        }
        t5VarI.a(536870912, k0Var);
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26583i;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26583i.toBuilder();
    }

    public c3() {
        this.f26588h = (byte) -1;
        this.f26587g = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new b3(r5Var, null);
    }
}
