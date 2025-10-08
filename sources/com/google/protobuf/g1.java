package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class g1 extends u5 {

    /* renamed from: m, reason: collision with root package name */
    public static final g1 f26711m = new g1();

    /* renamed from: n, reason: collision with root package name */
    public static final e9 f26712n = new e1();

    /* renamed from: e, reason: collision with root package name */
    public int f26713e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f26714f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f26715g;

    /* renamed from: h, reason: collision with root package name */
    public List f26716h;

    /* renamed from: i, reason: collision with root package name */
    public byte f26717i;

    public g1(s5 s5Var, o0 o0Var) {
        super(s5Var);
        this.f26717i = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return super.equals(obj);
        }
        g1 g1Var = (g1) obj;
        int i16 = this.f26713e;
        boolean z16 = (i16 & 1) != 0;
        int i17 = g1Var.f26713e;
        if (z16 != ((i17 & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && this.f26714f != g1Var.f26714f) {
            return false;
        }
        if (((i16 & 2) != 0) != ((i17 & 2) != 0)) {
            return false;
        }
        return (!((i16 & 2) != 0) || this.f26715g == g1Var.f26715g) && this.f26716h.equals(g1Var.f26716h) && this.unknownFields.equals(g1Var.unknownFields) && h().equals(g1Var.h());
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26711m;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f26713e & 1) != 0 ? k0.b(2, this.f26714f) + 0 : 0;
        if ((2 & this.f26713e) != 0) {
            iB += k0.b(3, this.f26715g);
        }
        for (int i17 = 0; i17 < this.f26716h.size(); i17++) {
            iB += k0.n(999, (o8) this.f26716h.get(i17));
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
        int iHashCode = p3.G.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f26713e & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + w6.a(this.f26714f);
        }
        if ((this.f26713e & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + w6.a(this.f26715g);
        }
        if (this.f26716h.size() > 0) {
            iHashCode = (((iHashCode * 37) + 999) * 53) + this.f26716h.hashCode();
        }
        int iHashFields = (c.hashFields(iHashCode, h()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashFields;
        return iHashFields;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.H;
        j6Var.c(g1.class, f1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26717i;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f26716h.size(); i16++) {
            if (!((o3) this.f26716h.get(i16)).isInitialized()) {
                this.f26717i = (byte) 0;
                return false;
            }
        }
        if (f()) {
            this.f26717i = (byte) 1;
            return true;
        }
        this.f26717i = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public f1 toBuilder() {
        if (this == f26711m) {
            return new f1(null);
        }
        f1 f1Var = new f1(null);
        f1Var.l(this);
        return f1Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26711m.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new g1();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        t5 t5VarI = i();
        if ((this.f26713e & 1) != 0) {
            k0Var.x(2, this.f26714f);
        }
        if ((this.f26713e & 2) != 0) {
            k0Var.x(3, this.f26715g);
        }
        for (int i16 = 0; i16 < this.f26716h.size(); i16++) {
            k0Var.J(999, (o8) this.f26716h.get(i16));
        }
        t5VarI.a(536870912, k0Var);
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26711m;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26711m.toBuilder();
    }

    public g1() {
        this.f26717i = (byte) -1;
        this.f26716h = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new f1(r5Var, null);
    }
}
