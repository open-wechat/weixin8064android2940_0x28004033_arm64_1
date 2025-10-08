package com.google.protobuf;

/* loaded from: classes14.dex */
public final class w0 extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final w0 f27243h = new w0();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f27244i = new u0();

    /* renamed from: d, reason: collision with root package name */
    public int f27245d;

    /* renamed from: e, reason: collision with root package name */
    public int f27246e;

    /* renamed from: f, reason: collision with root package name */
    public int f27247f;

    /* renamed from: g, reason: collision with root package name */
    public byte f27248g;

    public w0(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f27248g = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return super.equals(obj);
        }
        w0 w0Var = (w0) obj;
        int i16 = this.f27245d;
        boolean z16 = (i16 & 1) != 0;
        int i17 = w0Var.f27245d;
        if (z16 != ((i17 & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && this.f27246e != w0Var.f27246e) {
            return false;
        }
        if (((i16 & 2) != 0) != ((i17 & 2) != 0)) {
            return false;
        }
        return (!((i16 & 2) != 0) || this.f27247f == w0Var.f27247f) && this.unknownFields.equals(w0Var.unknownFields);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public v0 toBuilder() {
        if (this == f27243h) {
            return new v0(null);
        }
        v0 v0Var = new v0(null);
        v0Var.e(this);
        return v0Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f27243h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iK = (this.f27245d & 1) != 0 ? 0 + k0.k(1, this.f27246e) : 0;
        if ((this.f27245d & 2) != 0) {
            iK += k0.k(2, this.f27247f);
        }
        int serializedSize = iK + this.unknownFields.getSerializedSize();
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
        int iHashCode = p3.f27004g.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        int i17 = this.f27245d;
        if ((i17 & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f27246e;
        }
        if ((i17 & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f27247f;
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27005h;
        j6Var.c(w0.class, v0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f27248g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f27248g = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f27243h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new w0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        if ((this.f27245d & 1) != 0) {
            k0Var.H(1, this.f27246e);
        }
        if ((this.f27245d & 2) != 0) {
            k0Var.H(2, this.f27247f);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f27243h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f27243h.toBuilder();
    }

    public w0() {
        this.f27248g = (byte) -1;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new v0(r5Var, null);
    }
}
