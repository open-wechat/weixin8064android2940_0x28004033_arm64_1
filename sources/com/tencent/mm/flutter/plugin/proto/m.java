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
import com.google.protobuf.wa;
import com.google.protobuf.y6;
import com.tencent.mm.plugin.appbrand.jsapi.share.i1;
import java.io.IOException;

/* loaded from: classes14.dex */
public final class m extends l6 implements r8 {

    /* renamed from: g, reason: collision with root package name */
    public static final m f64044g = new m();

    /* renamed from: h, reason: collision with root package name */
    public static final e9 f64045h = new k();

    /* renamed from: d, reason: collision with root package name */
    public int f64046d;

    /* renamed from: e, reason: collision with root package name */
    public int f64047e;

    /* renamed from: f, reason: collision with root package name */
    public byte f64048f;

    public m(q5 q5Var, g gVar) {
        super(q5Var);
        this.f64048f = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return super.equals(obj);
        }
        m mVar = (m) obj;
        int i16 = this.f64046d;
        if (((i16 & 1) != 0) != ((mVar.f64046d & 1) != 0)) {
            return false;
        }
        return (!((i16 & 1) != 0) || this.f64047e == mVar.f64047e) && this.unknownFields.equals(mVar.unknownFields);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public l toBuilder() {
        if (this == f64044g) {
            return new l(null);
        }
        l lVar = new l(null);
        lVar.f(this);
        return lVar;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f64044g;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iK = ((this.f64046d & 1) != 0 ? 0 + com.google.protobuf.k0.k(1, this.f64047e) : 0) + this.unknownFields.getSerializedSize();
        this.memoizedSize = iK;
        return iK;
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
        int iHashCode = l0.f64034k.hashCode() + i1.CTRL_INDEX;
        if ((this.f64046d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f64047e;
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64035l;
        j6Var.c(m.class, l.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f64048f;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f64048f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f64044g.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new m();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f64046d & 1) != 0) {
            k0Var.H(1, this.f64047e);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f64044g;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f64044g.toBuilder();
    }

    public m() {
        this.f64048f = (byte) -1;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new l(r5Var, null);
    }

    public m(com.google.protobuf.d0 d0Var, t4 t4Var, g gVar) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF != 8) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f64046d |= 1;
                            this.f64047e = d0Var.t();
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = this;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = this;
                    throw y6Var;
                }
            } finally {
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }
}
