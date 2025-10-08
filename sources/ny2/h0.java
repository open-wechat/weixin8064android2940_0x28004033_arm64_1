package ny2;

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
public final class h0 extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final h0 f315379h = new h0();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f315380i = new f0();

    /* renamed from: d, reason: collision with root package name */
    public int f315381d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f315382e;

    /* renamed from: f, reason: collision with root package name */
    public int f315383f;

    /* renamed from: g, reason: collision with root package name */
    public byte f315384g;

    public h0(q5 q5Var, a aVar) {
        super(q5Var);
        this.f315384g = (byte) -1;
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
        int i16 = this.f315381d;
        if (((i16 & 1) != 0) != ((h0Var.f315381d & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !g().equals(h0Var.g())) {
            return false;
        }
        int i17 = this.f315381d;
        if (((i17 & 2) != 0) != ((h0Var.f315381d & 2) != 0)) {
            return false;
        }
        return (!((i17 & 2) != 0) || this.f315383f == h0Var.f315383f) && this.unknownFields.equals(h0Var.unknownFields);
    }

    public String g() {
        Object obj = this.f315382e;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315382e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f315379h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f315381d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f315382e) : 0;
        if ((this.f315381d & 2) != 0) {
            iComputeStringSize += com.google.protobuf.k0.q(2, this.f315383f);
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public g0 toBuilder() {
        if (this == f315379h) {
            return new g0(null);
        }
        g0 g0Var = new g0(null);
        g0Var.e(this);
        return g0Var;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = o0.f315454w.hashCode() + i1.CTRL_INDEX;
        if ((this.f315381d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + g().hashCode();
        }
        if ((this.f315381d & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + this.f315383f;
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315455x;
        j6Var.c(h0.class, g0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f315384g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f315384g = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f315379h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new h0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f315381d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f315382e);
        }
        if ((this.f315381d & 2) != 0) {
            k0Var.R(2, this.f315383f);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f315379h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f315379h.toBuilder();
    }

    public h0() {
        this.f315384g = (byte) -1;
        this.f315382e = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new g0(r5Var, null);
    }

    public h0(com.google.protobuf.d0 d0Var, t4 t4Var, a aVar) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 10) {
                            com.google.protobuf.y yVarM = d0Var.m();
                            this.f315381d = 1 | this.f315381d;
                            this.f315382e = yVarM;
                        } else if (iF != 16) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f315381d |= 2;
                            this.f315383f = d0Var.G();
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
