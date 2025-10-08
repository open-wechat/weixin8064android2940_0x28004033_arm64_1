package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class q2 extends u5 {

    /* renamed from: m, reason: collision with root package name */
    public static final q2 f27055m = new q2();

    /* renamed from: n, reason: collision with root package name */
    public static final e9 f27056n = new n2();

    /* renamed from: e, reason: collision with root package name */
    public int f27057e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f27058f;

    /* renamed from: g, reason: collision with root package name */
    public int f27059g;

    /* renamed from: h, reason: collision with root package name */
    public List f27060h;

    /* renamed from: i, reason: collision with root package name */
    public byte f27061i;

    public q2(s5 s5Var, o0 o0Var) {
        super(s5Var);
        this.f27061i = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q2)) {
            return super.equals(obj);
        }
        q2 q2Var = (q2) obj;
        int i16 = this.f27057e;
        boolean z16 = (i16 & 1) != 0;
        int i17 = q2Var.f27057e;
        if (z16 != ((i17 & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && this.f27058f != q2Var.f27058f) {
            return false;
        }
        if (((i16 & 2) != 0) != ((i17 & 2) != 0)) {
            return false;
        }
        return (!((i16 & 2) != 0) || this.f27059g == q2Var.f27059g) && this.f27060h.equals(q2Var.f27060h) && this.unknownFields.equals(q2Var.unknownFields) && h().equals(q2Var.h());
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f27055m;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f27057e & 1) != 0 ? k0.b(33, this.f27058f) + 0 : 0;
        if ((this.f27057e & 2) != 0) {
            iB += k0.f(34, this.f27059g);
        }
        for (int i17 = 0; i17 < this.f27060h.size(); i17++) {
            iB += k0.n(999, (o8) this.f27060h.get(i17));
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
        int iHashCode = p3.M.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f27057e & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 33) * 53) + w6.a(this.f27058f);
        }
        if ((this.f27057e & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 34) * 53) + this.f27059g;
        }
        if (this.f27060h.size() > 0) {
            iHashCode = (((iHashCode * 37) + 999) * 53) + this.f27060h.hashCode();
        }
        int iHashFields = (c.hashFields(iHashCode, h()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashFields;
        return iHashFields;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.N;
        j6Var.c(q2.class, o2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f27061i;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f27060h.size(); i16++) {
            if (!((o3) this.f27060h.get(i16)).isInitialized()) {
                this.f27061i = (byte) 0;
                return false;
            }
        }
        if (f()) {
            this.f27061i = (byte) 1;
            return true;
        }
        this.f27061i = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public o2 toBuilder() {
        if (this == f27055m) {
            return new o2(null);
        }
        o2 o2Var = new o2(null);
        o2Var.l(this);
        return o2Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f27055m.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new q2();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        t5 t5VarI = i();
        if ((this.f27057e & 1) != 0) {
            k0Var.x(33, this.f27058f);
        }
        if ((this.f27057e & 2) != 0) {
            k0Var.H(34, this.f27059g);
        }
        for (int i16 = 0; i16 < this.f27060h.size(); i16++) {
            k0Var.J(999, (o8) this.f27060h.get(i16));
        }
        t5VarI.a(536870912, k0Var);
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f27055m;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f27055m.toBuilder();
    }

    public q2() {
        this.f27061i = (byte) -1;
        this.f27059g = 0;
        this.f27060h = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new o2(r5Var, null);
    }
}
