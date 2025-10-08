package com.google.protobuf;

/* loaded from: classes14.dex */
public final class c1 extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final c1 f26561h = new c1();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f26562i = new a1();

    /* renamed from: d, reason: collision with root package name */
    public int f26563d;

    /* renamed from: e, reason: collision with root package name */
    public int f26564e;

    /* renamed from: f, reason: collision with root package name */
    public int f26565f;

    /* renamed from: g, reason: collision with root package name */
    public byte f26566g;

    public c1(q5 q5Var, o0 o0Var) {
        super(q5Var);
        this.f26566g = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return super.equals(obj);
        }
        c1 c1Var = (c1) obj;
        int i16 = this.f26563d;
        boolean z16 = (i16 & 1) != 0;
        int i17 = c1Var.f26563d;
        if (z16 != ((i17 & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && this.f26564e != c1Var.f26564e) {
            return false;
        }
        if (((i16 & 2) != 0) != ((i17 & 2) != 0)) {
            return false;
        }
        return (!((i16 & 2) != 0) || this.f26565f == c1Var.f26565f) && this.unknownFields.equals(c1Var.unknownFields);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public b1 toBuilder() {
        if (this == f26561h) {
            return new b1(null);
        }
        b1 b1Var = new b1(null);
        b1Var.e(this);
        return b1Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26561h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iK = (this.f26563d & 1) != 0 ? 0 + k0.k(1, this.f26564e) : 0;
        if ((this.f26563d & 2) != 0) {
            iK += k0.k(2, this.f26565f);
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
        int iHashCode = p3.f27014q.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        int i17 = this.f26563d;
        if ((i17 & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f26564e;
        }
        if ((i17 & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f26565f;
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27015r;
        j6Var.c(c1.class, b1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26566g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f26566g = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26561h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new c1();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        if ((this.f26563d & 1) != 0) {
            k0Var.H(1, this.f26564e);
        }
        if ((this.f26563d & 2) != 0) {
            k0Var.H(2, this.f26565f);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26561h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26561h.toBuilder();
    }

    public c1() {
        this.f26566g = (byte) -1;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new b1(r5Var, null);
    }
}
