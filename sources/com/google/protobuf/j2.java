package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class j2 extends u5 {

    /* renamed from: o, reason: collision with root package name */
    public static final j2 f26839o = new j2();

    /* renamed from: p, reason: collision with root package name */
    public static final e9 f26840p = new h2();

    /* renamed from: e, reason: collision with root package name */
    public int f26841e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f26842f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f26843g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f26844h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f26845i;

    /* renamed from: m, reason: collision with root package name */
    public List f26846m;

    /* renamed from: n, reason: collision with root package name */
    public byte f26847n;

    public j2(s5 s5Var, o0 o0Var) {
        super(s5Var);
        this.f26847n = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j2)) {
            return super.equals(obj);
        }
        j2 j2Var = (j2) obj;
        int i16 = this.f26841e;
        boolean z16 = (i16 & 1) != 0;
        int i17 = j2Var.f26841e;
        if (z16 != ((i17 & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && this.f26842f != j2Var.f26842f) {
            return false;
        }
        if (((i16 & 2) != 0) != ((i17 & 2) != 0)) {
            return false;
        }
        if (((i16 & 2) != 0) && this.f26843g != j2Var.f26843g) {
            return false;
        }
        if (((i16 & 4) != 0) != ((i17 & 4) != 0)) {
            return false;
        }
        if (((i16 & 4) != 0) && this.f26844h != j2Var.f26844h) {
            return false;
        }
        if (((i16 & 8) != 0) != ((i17 & 8) != 0)) {
            return false;
        }
        return (!((i16 & 8) != 0) || this.f26845i == j2Var.f26845i) && this.f26846m.equals(j2Var.f26846m) && this.unknownFields.equals(j2Var.unknownFields) && h().equals(j2Var.h());
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26839o;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f26841e & 1) != 0 ? k0.b(1, this.f26842f) + 0 : 0;
        if ((this.f26841e & 2) != 0) {
            iB += k0.b(2, this.f26843g);
        }
        if ((this.f26841e & 4) != 0) {
            iB += k0.b(3, this.f26844h);
        }
        if ((this.f26841e & 8) != 0) {
            iB += k0.b(7, this.f26845i);
        }
        for (int i17 = 0; i17 < this.f26846m.size(); i17++) {
            iB += k0.n(999, (o8) this.f26846m.get(i17));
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
        int iHashCode = p3.A.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f26841e & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + w6.a(this.f26842f);
        }
        if ((this.f26841e & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + w6.a(this.f26843g);
        }
        if ((this.f26841e & 4) != 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + w6.a(this.f26844h);
        }
        if ((this.f26841e & 8) != 0) {
            iHashCode = (((iHashCode * 37) + 7) * 53) + w6.a(this.f26845i);
        }
        if (this.f26846m.size() > 0) {
            iHashCode = (((iHashCode * 37) + 999) * 53) + this.f26846m.hashCode();
        }
        int iHashFields = (c.hashFields(iHashCode, h()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashFields;
        return iHashFields;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.B;
        j6Var.c(j2.class, i2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26847n;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f26846m.size(); i16++) {
            if (!((o3) this.f26846m.get(i16)).isInitialized()) {
                this.f26847n = (byte) 0;
                return false;
            }
        }
        if (f()) {
            this.f26847n = (byte) 1;
            return true;
        }
        this.f26847n = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public i2 toBuilder() {
        if (this == f26839o) {
            return new i2(null);
        }
        i2 i2Var = new i2(null);
        i2Var.l(this);
        return i2Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26839o.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new j2();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        t5 t5VarI = i();
        if ((this.f26841e & 1) != 0) {
            k0Var.x(1, this.f26842f);
        }
        if ((this.f26841e & 2) != 0) {
            k0Var.x(2, this.f26843g);
        }
        if ((this.f26841e & 4) != 0) {
            k0Var.x(3, this.f26844h);
        }
        if ((this.f26841e & 8) != 0) {
            k0Var.x(7, this.f26845i);
        }
        for (int i16 = 0; i16 < this.f26846m.size(); i16++) {
            k0Var.J(999, (o8) this.f26846m.get(i16));
        }
        t5VarI.a(536870912, k0Var);
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26839o;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26839o.toBuilder();
    }

    public j2() {
        this.f26847n = (byte) -1;
        this.f26846m = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new i2(r5Var, null);
    }
}
