package lv4;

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
public final class k0 extends l6 implements r8 {

    /* renamed from: g, reason: collision with root package name */
    public static final k0 f300970g = new k0();

    /* renamed from: h, reason: collision with root package name */
    public static final e9 f300971h = new i0();

    /* renamed from: d, reason: collision with root package name */
    public int f300972d;

    /* renamed from: e, reason: collision with root package name */
    public float f300973e;

    /* renamed from: f, reason: collision with root package name */
    public byte f300974f;

    public k0(q5 q5Var, i0 i0Var) {
        super(q5Var);
        this.f300974f = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return super.equals(obj);
        }
        k0 k0Var = (k0) obj;
        return this.f300972d == k0Var.f300972d && Float.floatToIntBits(this.f300973e) == Float.floatToIntBits(k0Var.f300973e) && this.unknownFields.equals(k0Var.unknownFields);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public j0 toBuilder() {
        if (this == f300970g) {
            return new j0(null);
        }
        j0 j0Var = new j0(null);
        j0Var.e(this);
        return j0Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f300970g;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iF = this.f300972d != t.NoneAnimation.getNumber() ? 0 + com.google.protobuf.k0.f(1, this.f300972d) : 0;
        float f16 = this.f300973e;
        if (f16 != 0.0f) {
            iF += com.google.protobuf.k0.i(2, f16);
        }
        int serializedSize = iF + this.unknownFields.getSerializedSize();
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
        int iHashCode = ((((((((((i1.CTRL_INDEX + r0.f301049g.hashCode()) * 37) + 1) * 53) + this.f300972d) * 37) + 2) * 53) + Float.floatToIntBits(this.f300973e)) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301050h;
        j6Var.c(k0.class, j0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f300974f;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f300974f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f300970g.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new k0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if (this.f300972d != t.NoneAnimation.getNumber()) {
            k0Var.H(1, this.f300972d);
        }
        float f16 = this.f300973e;
        if (f16 != 0.0f) {
            k0Var.G(2, f16);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f300970g;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f300970g.toBuilder();
    }

    public k0() {
        this.f300974f = (byte) -1;
        this.f300972d = 0;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new j0(r5Var, null);
    }

    public k0(com.google.protobuf.d0 d0Var, t4 t4Var, i0 i0Var) {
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
                                this.f300972d = d0Var.o();
                            } else if (iF != 21) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                this.f300973e = d0Var.r();
                            }
                        }
                        z16 = true;
                    } catch (y6 e16) {
                        e16.f27355d = this;
                        throw e16;
                    }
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
