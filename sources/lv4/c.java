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
public final class c extends l6 implements r8 {

    /* renamed from: g, reason: collision with root package name */
    public static final c f300886g = new c();

    /* renamed from: h, reason: collision with root package name */
    public static final e9 f300887h = new a();

    /* renamed from: d, reason: collision with root package name */
    public int f300888d;

    /* renamed from: e, reason: collision with root package name */
    public b0 f300889e;

    /* renamed from: f, reason: collision with root package name */
    public byte f300890f;

    public c(q5 q5Var, a aVar) {
        super(q5Var);
        this.f300890f = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return super.equals(obj);
        }
        c cVar = (c) obj;
        if (this.f300888d != cVar.f300888d) {
            return false;
        }
        b0 b0Var = this.f300889e;
        if ((b0Var != null) != (cVar.f300889e != null)) {
            return false;
        }
        return (!(b0Var != null) || g().equals(cVar.g())) && this.unknownFields.equals(cVar.unknownFields);
    }

    public b0 g() {
        b0 b0Var = this.f300889e;
        return b0Var == null ? b0.f300881g : b0Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f300886g;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int i17 = this.f300888d;
        int iQ = i17 != 0 ? 0 + com.google.protobuf.k0.q(1, i17) : 0;
        if (this.f300889e != null) {
            iQ += com.google.protobuf.k0.n(2, g());
        }
        int serializedSize = iQ + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        if (this == f300886g) {
            return new b(null);
        }
        b bVar = new b(null);
        bVar.e(this);
        return bVar;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((r0.f301055m.hashCode() + i1.CTRL_INDEX) * 37) + 1) * 53) + this.f300888d;
        if (this.f300889e != null) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + g().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301056n;
        j6Var.c(c.class, b.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f300890f;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f300890f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f300886g.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new c();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        int i16 = this.f300888d;
        if (i16 != 0) {
            k0Var.R(1, i16);
        }
        if (this.f300889e != null) {
            k0Var.J(2, g());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f300886g;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f300886g.toBuilder();
    }

    public c() {
        this.f300890f = (byte) -1;
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new b(r5Var, null);
    }

    public c(com.google.protobuf.d0 d0Var, t4 t4Var, a aVar) {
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
                                this.f300888d = d0Var.G();
                            } else if (iF != 18) {
                                if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                }
                            } else {
                                b0 b0Var = this.f300889e;
                                a0 builder = b0Var != null ? b0Var.toBuilder() : null;
                                b0 b0Var2 = (b0) d0Var.v(b0.f300882h, t4Var);
                                this.f300889e = b0Var2;
                                if (builder != null) {
                                    builder.e(b0Var2);
                                    this.f300889e = builder.buildPartial();
                                }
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
