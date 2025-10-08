package com.google.protobuf;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class m1 extends u5 {

    /* renamed from: i, reason: collision with root package name */
    public static final m1 f26924i = new m1();

    /* renamed from: m, reason: collision with root package name */
    public static final e9 f26925m = new k1();

    /* renamed from: e, reason: collision with root package name */
    public int f26926e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f26927f;

    /* renamed from: g, reason: collision with root package name */
    public List f26928g;

    /* renamed from: h, reason: collision with root package name */
    public byte f26929h;

    public m1(s5 s5Var, o0 o0Var) {
        super(s5Var);
        this.f26929h = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return super.equals(obj);
        }
        m1 m1Var = (m1) obj;
        int i16 = this.f26926e;
        if (((i16 & 1) != 0) != ((m1Var.f26926e & 1) != 0)) {
            return false;
        }
        return (!((i16 & 1) != 0) || this.f26927f == m1Var.f26927f) && this.f26928g.equals(m1Var.f26928g) && this.unknownFields.equals(m1Var.unknownFields) && h().equals(m1Var.h());
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f26924i;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f26926e & 1) != 0 ? k0.b(1, this.f26927f) + 0 : 0;
        for (int i17 = 0; i17 < this.f26928g.size(); i17++) {
            iB += k0.n(999, (o8) this.f26928g.get(i17));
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
        int iHashCode = p3.I.hashCode() + com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX;
        if ((this.f26926e & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + w6.a(this.f26927f);
        }
        if (this.f26928g.size() > 0) {
            iHashCode = (((iHashCode * 37) + 999) * 53) + this.f26928g.hashCode();
        }
        int iHashFields = (c.hashFields(iHashCode, h()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashFields;
        return iHashFields;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f26997J;
        j6Var.c(m1.class, l1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f26929h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        for (int i16 = 0; i16 < this.f26928g.size(); i16++) {
            if (!((o3) this.f26928g.get(i16)).isInitialized()) {
                this.f26929h = (byte) 0;
                return false;
            }
        }
        if (f()) {
            this.f26929h = (byte) 1;
            return true;
        }
        this.f26929h = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public l1 toBuilder() {
        if (this == f26924i) {
            return new l1(null);
        }
        l1 l1Var = new l1(null);
        l1Var.l(this);
        return l1Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f26924i.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new m1();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        t5 t5VarI = i();
        if ((this.f26926e & 1) != 0) {
            k0Var.x(1, this.f26927f);
        }
        for (int i16 = 0; i16 < this.f26928g.size(); i16++) {
            k0Var.J(999, (o8) this.f26928g.get(i16));
        }
        t5VarI.a(536870912, k0Var);
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f26924i;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f26924i.toBuilder();
    }

    public m1() {
        this.f26929h = (byte) -1;
        this.f26928g = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new l1(r5Var, null);
    }
}
