package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class z1 extends u5 {

    /* renamed from: q, reason: collision with root package name */
    public static final z1 f27374q = new z1();

    /* renamed from: r, reason: collision with root package name */
    public static final e9 f27375r = new v1();

    /* renamed from: e, reason: collision with root package name */
    public int f27376e;

    /* renamed from: f, reason: collision with root package name */
    public int f27377f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f27378g;

    /* renamed from: h, reason: collision with root package name */
    public int f27379h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f27380i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f27381m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f27382n;

    /* renamed from: o, reason: collision with root package name */
    public List f27383o;

    /* renamed from: p, reason: collision with root package name */
    public byte f27384p;

    public z1(s5 s5Var, o0 o0Var) {
        super(s5Var);
        this.f27384p = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return super.equals(obj);
        }
        z1 z1Var = (z1) obj;
        int i16 = this.f27376e;
        if (((i16 & 1) != 0) != ((z1Var.f27376e & 1) != 0)) {
            return false;
        }
        if ((((i16 & 1) != 0) && this.f27377f != z1Var.f27377f) || k() != z1Var.k()) {
            return false;
        }
        if (k() && this.f27378g != z1Var.f27378g) {
            return false;
        }
        int i17 = this.f27376e;
        boolean z16 = (i17 & 4) != 0;
        int i18 = z1Var.f27376e;
        if (z16 != ((i18 & 4) != 0)) {
            return false;
        }
        if (((i17 & 4) != 0) && this.f27379h != z1Var.f27379h) {
            return false;
        }
        if (((i17 & 8) != 0) != ((i18 & 8) != 0)) {
            return false;
        }
        if (((i17 & 8) != 0) && this.f27380i != z1Var.f27380i) {
            return false;
        }
        if (((i17 & 16) != 0) != ((i18 & 16) != 0)) {
            return false;
        }
        if (((i17 & 16) != 0) && this.f27381m != z1Var.f27381m) {
            return false;
        }
        if (((i17 & 32) != 0) != ((i18 & 32) != 0)) {
            return false;
        }
        return (!((i17 & 32) != 0) || this.f27382n == z1Var.f27382n) && this.f27383o.equals(z1Var.f27383o) && this.unknownFields.equals(z1Var.unknownFields) && h().equals(z1Var.h());
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f27374q;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iF = (this.f27376e & 1) != 0 ? k0.f(1, this.f27377f) + 0 : 0;
        if ((this.f27376e & 2) != 0) {
            iF += k0.b(2, this.f27378g);
        }
        if ((this.f27376e & 16) != 0) {
            iF += k0.b(3, this.f27381m);
        }
        if ((this.f27376e & 8) != 0) {
            iF += k0.b(5, this.f27380i);
        }
        if ((this.f27376e & 4) != 0) {
            iF += k0.f(6, this.f27379h);
        }
        if ((this.f27376e & 32) != 0) {
            iF += k0.b(10, this.f27382n);
        }
        for (int i17 = 0; i17 < this.f27383o.size(); i17++) {
            iF += k0.n(999, (o8) this.f27383o.get(i17));
        }
        int iG = iF + g() + this.unknownFields.getSerializedSize();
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
        int iHashCode = p3.C.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f27376e & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f27377f;
        }
        if (k()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + w6.a(this.f27378g);
        }
        int i17 = this.f27376e;
        if ((i17 & 4) != 0) {
            iHashCode = (((iHashCode * 37) + 6) * 53) + this.f27379h;
        }
        if ((i17 & 8) != 0) {
            iHashCode = (((iHashCode * 37) + 5) * 53) + w6.a(this.f27380i);
        }
        if ((this.f27376e & 16) != 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + w6.a(this.f27381m);
        }
        if ((this.f27376e & 32) != 0) {
            iHashCode = (((iHashCode * 37) + 10) * 53) + w6.a(this.f27382n);
        }
        if (this.f27383o.size() > 0) {
            iHashCode = (((iHashCode * 37) + 999) * 53) + this.f27383o.hashCode();
        }
        int iHashFields = (c.hashFields(iHashCode, h()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashFields;
        return iHashFields;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.D;
        j6Var.c(z1.class, w1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f27384p;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f27383o.size(); i16++) {
            if (!((o3) this.f27383o.get(i16)).isInitialized()) {
                this.f27384p = (byte) 0;
                return false;
            }
        }
        if (f()) {
            this.f27384p = (byte) 1;
            return true;
        }
        this.f27384p = (byte) 0;
        return false;
    }

    public boolean k() {
        return (this.f27376e & 2) != 0;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public w1 toBuilder() {
        if (this == f27374q) {
            return new w1(null);
        }
        w1 w1Var = new w1(null);
        w1Var.l(this);
        return w1Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f27374q.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new z1();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        t5 t5VarI = i();
        if ((this.f27376e & 1) != 0) {
            k0Var.H(1, this.f27377f);
        }
        if ((this.f27376e & 2) != 0) {
            k0Var.x(2, this.f27378g);
        }
        if ((this.f27376e & 16) != 0) {
            k0Var.x(3, this.f27381m);
        }
        if ((this.f27376e & 8) != 0) {
            k0Var.x(5, this.f27380i);
        }
        if ((this.f27376e & 4) != 0) {
            k0Var.H(6, this.f27379h);
        }
        if ((this.f27376e & 32) != 0) {
            k0Var.x(10, this.f27382n);
        }
        for (int i16 = 0; i16 < this.f27383o.size(); i16++) {
            k0Var.J(999, (o8) this.f27383o.get(i16));
        }
        t5VarI.a(536870912, k0Var);
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f27374q;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f27374q.toBuilder();
    }

    public z1() {
        this.f27384p = (byte) -1;
        this.f27377f = 0;
        this.f27379h = 0;
        this.f27383o = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new w1(r5Var, null);
    }
}
