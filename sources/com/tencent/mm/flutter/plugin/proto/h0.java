package com.tencent.mm.flutter.plugin.proto;

import com.google.protobuf.e9;
import com.google.protobuf.j6;
import com.google.protobuf.j8;
import com.google.protobuf.k6;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.n8;
import com.google.protobuf.o8;
import com.google.protobuf.q5;
import com.google.protobuf.r5;
import com.google.protobuf.r8;
import com.google.protobuf.sa;
import com.google.protobuf.t4;
import com.google.protobuf.w6;
import com.google.protobuf.wa;
import com.google.protobuf.y6;
import com.tencent.mm.plugin.appbrand.jsapi.share.i1;
import java.io.IOException;

/* loaded from: classes14.dex */
public final class h0 extends l6 implements r8 {

    /* renamed from: i, reason: collision with root package name */
    public static final h0 f63984i = new h0();

    /* renamed from: m, reason: collision with root package name */
    public static final e9 f63985m = new f0();

    /* renamed from: d, reason: collision with root package name */
    public int f63986d;

    /* renamed from: e, reason: collision with root package name */
    public int f63987e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f63988f;

    /* renamed from: g, reason: collision with root package name */
    public k0 f63989g;

    /* renamed from: h, reason: collision with root package name */
    public byte f63990h;

    public h0(q5 q5Var, g gVar) {
        super(q5Var);
        this.f63990h = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return super.equals(obj);
        }
        h0 h0Var = (h0) obj;
        if (h() != h0Var.h()) {
            return false;
        }
        if (h() && this.f63987e != h0Var.f63987e) {
            return false;
        }
        int i16 = this.f63986d;
        if (((i16 & 2) != 0) != ((h0Var.f63986d & 2) != 0)) {
            return false;
        }
        if ((!((i16 & 2) != 0) || this.f63988f == h0Var.f63988f) && hasPosition() == h0Var.hasPosition()) {
            return (!hasPosition() || g().equals(h0Var.g())) && this.unknownFields.equals(h0Var.unknownFields);
        }
        return false;
    }

    public k0 g() {
        k0 k0Var = this.f63989g;
        return k0Var == null ? k0.f64014m : k0Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f63984i;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iK = (this.f63986d & 1) != 0 ? 0 + com.google.protobuf.k0.k(1, this.f63987e) : 0;
        if ((this.f63986d & 2) != 0) {
            iK += com.google.protobuf.k0.b(2, this.f63988f);
        }
        if ((this.f63986d & 4) != 0) {
            iK += com.google.protobuf.k0.n(3, g());
        }
        int serializedSize = iK + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public boolean h() {
        return (this.f63986d & 1) != 0;
    }

    public boolean hasPosition() {
        return (this.f63986d & 4) != 0;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = l0.f64028e.hashCode() + i1.CTRL_INDEX;
        if (h()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f63987e;
        }
        if ((this.f63986d & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + w6.a(this.f63988f);
        }
        if (hasPosition()) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + g().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public g0 toBuilder() {
        if (this == f63984i) {
            return new g0(null);
        }
        g0 g0Var = new g0(null);
        g0Var.f(this);
        return g0Var;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64029f;
        j6Var.c(h0.class, g0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f63990h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        if (!h()) {
            this.f63990h = (byte) 0;
            return false;
        }
        if (!hasPosition()) {
            this.f63990h = (byte) 0;
            return false;
        }
        if (g().isInitialized()) {
            this.f63990h = (byte) 1;
            return true;
        }
        this.f63990h = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f63984i.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new h0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f63986d & 1) != 0) {
            k0Var.H(1, this.f63987e);
        }
        if ((this.f63986d & 2) != 0) {
            k0Var.x(2, this.f63988f);
        }
        if ((this.f63986d & 4) != 0) {
            k0Var.J(3, g());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f63984i;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f63984i.toBuilder();
    }

    public h0() {
        this.f63990h = (byte) -1;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new g0(r5Var, null);
    }

    public h0(com.google.protobuf.d0 d0Var, t4 t4Var, g gVar) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    try {
                        int iF = d0Var.F();
                        if (iF != 0) {
                            if (iF == 8) {
                                this.f63986d |= 1;
                                this.f63987e = d0Var.t();
                            } else if (iF == 16) {
                                this.f63986d |= 2;
                                this.f63988f = d0Var.l();
                            } else if (iF != 26) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                j0 builder = (this.f63986d & 4) != 0 ? this.f63989g.toBuilder() : null;
                                k0 k0Var = (k0) d0Var.v(k0.f64015n, t4Var);
                                this.f63989g = k0Var;
                                if (builder != null) {
                                    builder.f(k0Var);
                                    this.f63989g = builder.buildPartial();
                                }
                                this.f63986d |= 4;
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        y6 y6Var = new y6(e16);
                        y6Var.f27355d = this;
                        throw y6Var;
                    }
                } catch (y6 e17) {
                    e17.f27355d = this;
                    throw e17;
                }
            } finally {
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }
}
