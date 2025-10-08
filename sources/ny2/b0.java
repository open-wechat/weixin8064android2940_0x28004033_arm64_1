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
public final class b0 extends l6 implements r8 {

    /* renamed from: q */
    public static final b0 f315338q = new b0();

    /* renamed from: r */
    public static final e9 f315339r = new z();

    /* renamed from: d */
    public int f315340d;

    /* renamed from: e */
    public volatile Object f315341e;

    /* renamed from: f */
    public volatile Object f315342f;

    /* renamed from: g */
    public int f315343g;

    /* renamed from: h */
    public int f315344h;

    /* renamed from: i */
    public volatile Object f315345i;

    /* renamed from: m */
    public volatile Object f315346m;

    /* renamed from: n */
    public int f315347n;

    /* renamed from: o */
    public j f315348o;

    /* renamed from: p */
    public byte f315349p;

    public b0(q5 q5Var, a aVar) {
        super(q5Var);
        this.f315349p = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return super.equals(obj);
        }
        b0 b0Var = (b0) obj;
        int i16 = this.f315340d;
        if (((i16 & 1) != 0) != ((b0Var.f315340d & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !j().equals(b0Var.j())) {
            return false;
        }
        int i17 = this.f315340d;
        if (((i17 & 2) != 0) != ((b0Var.f315340d & 2) != 0)) {
            return false;
        }
        if (((i17 & 2) != 0) && !k().equals(b0Var.k())) {
            return false;
        }
        int i18 = this.f315340d;
        boolean z16 = (i18 & 4) != 0;
        int i19 = b0Var.f315340d;
        if (z16 != ((i19 & 4) != 0)) {
            return false;
        }
        if (((i18 & 4) != 0) && this.f315343g != b0Var.f315343g) {
            return false;
        }
        if (((i18 & 8) != 0) != ((i19 & 8) != 0)) {
            return false;
        }
        if (((i18 & 8) != 0) && this.f315344h != b0Var.f315344h) {
            return false;
        }
        if (((i18 & 16) != 0) != ((i19 & 16) != 0)) {
            return false;
        }
        if (((i18 & 16) != 0) && !i().equals(b0Var.i())) {
            return false;
        }
        int i26 = this.f315340d;
        if (((i26 & 32) != 0) != ((b0Var.f315340d & 32) != 0)) {
            return false;
        }
        if (((i26 & 32) != 0) && !getUrl().equals(b0Var.getUrl())) {
            return false;
        }
        int i27 = this.f315340d;
        boolean z17 = (i27 & 64) != 0;
        int i28 = b0Var.f315340d;
        if (z17 != ((i28 & 64) != 0)) {
            return false;
        }
        if (((i27 & 64) != 0) && this.f315347n != b0Var.f315347n) {
            return false;
        }
        if (((i27 & 128) != 0) != ((i28 & 128) != 0)) {
            return false;
        }
        return (!((i27 & 128) != 0) || h().equals(b0Var.h())) && this.unknownFields.equals(b0Var.unknownFields);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f315338q;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f315340d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f315341e) : 0;
        if ((this.f315340d & 2) != 0) {
            iComputeStringSize += l6.computeStringSize(2, this.f315342f);
        }
        if ((this.f315340d & 4) != 0) {
            iComputeStringSize += com.google.protobuf.k0.q(3, this.f315343g);
        }
        if ((this.f315340d & 8) != 0) {
            iComputeStringSize += com.google.protobuf.k0.q(4, this.f315344h);
        }
        if ((this.f315340d & 16) != 0) {
            iComputeStringSize += l6.computeStringSize(5, this.f315345i);
        }
        if ((this.f315340d & 32) != 0) {
            iComputeStringSize += l6.computeStringSize(6, this.f315346m);
        }
        if ((this.f315340d & 64) != 0) {
            iComputeStringSize += com.google.protobuf.k0.q(7, this.f315347n);
        }
        if ((this.f315340d & 128) != 0) {
            iComputeStringSize += com.google.protobuf.k0.n(8, h());
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    public String getUrl() {
        Object obj = this.f315346m;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315346m = strS;
        }
        return strS;
    }

    public j h() {
        j jVar = this.f315348o;
        return jVar == null ? j.f315388f : jVar;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = o0.f315444m.hashCode() + i1.CTRL_INDEX;
        if ((this.f315340d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + j().hashCode();
        }
        if ((this.f315340d & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + k().hashCode();
        }
        int i17 = this.f315340d;
        if ((i17 & 4) != 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + this.f315343g;
        }
        if ((i17 & 8) != 0) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + this.f315344h;
        }
        if ((i17 & 16) != 0) {
            iHashCode = (((iHashCode * 37) + 5) * 53) + i().hashCode();
        }
        if ((this.f315340d & 32) != 0) {
            iHashCode = (((iHashCode * 37) + 6) * 53) + getUrl().hashCode();
        }
        int i18 = this.f315340d;
        if ((i18 & 64) != 0) {
            iHashCode = (((iHashCode * 37) + 7) * 53) + this.f315347n;
        }
        if ((i18 & 128) != 0) {
            iHashCode = (((iHashCode * 37) + 8) * 53) + h().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public String i() {
        Object obj = this.f315345i;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315345i = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315445n;
        j6Var.c(b0.class, a0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f315349p;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f315349p = (byte) 1;
        return true;
    }

    public String j() {
        Object obj = this.f315341e;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315341e = strS;
        }
        return strS;
    }

    public String k() {
        Object obj = this.f315342f;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315342f = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: l */
    public a0 toBuilder() {
        if (this == f315338q) {
            return new a0(null);
        }
        a0 a0Var = new a0(null);
        a0Var.e(this);
        return a0Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f315338q.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new b0();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f315340d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f315341e);
        }
        if ((this.f315340d & 2) != 0) {
            l6.writeString(k0Var, 2, this.f315342f);
        }
        if ((this.f315340d & 4) != 0) {
            k0Var.R(3, this.f315343g);
        }
        if ((this.f315340d & 8) != 0) {
            k0Var.R(4, this.f315344h);
        }
        if ((this.f315340d & 16) != 0) {
            l6.writeString(k0Var, 5, this.f315345i);
        }
        if ((this.f315340d & 32) != 0) {
            l6.writeString(k0Var, 6, this.f315346m);
        }
        if ((this.f315340d & 64) != 0) {
            k0Var.R(7, this.f315347n);
        }
        if ((this.f315340d & 128) != 0) {
            k0Var.J(8, h());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f315338q;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f315338q.toBuilder();
    }

    public b0() {
        this.f315349p = (byte) -1;
        this.f315341e = "";
        this.f315342f = "";
        this.f315345i = "";
        this.f315346m = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new a0(r5Var, null);
    }

    public b0(com.google.protobuf.d0 d0Var, t4 t4Var, a aVar) {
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
                            this.f315340d = 1 | this.f315340d;
                            this.f315341e = yVarM;
                        } else if (iF == 18) {
                            com.google.protobuf.y yVarM2 = d0Var.m();
                            this.f315340d |= 2;
                            this.f315342f = yVarM2;
                        } else if (iF == 24) {
                            this.f315340d |= 4;
                            this.f315343g = d0Var.G();
                        } else if (iF == 32) {
                            this.f315340d |= 8;
                            this.f315344h = d0Var.G();
                        } else if (iF == 42) {
                            com.google.protobuf.y yVarM3 = d0Var.m();
                            this.f315340d |= 16;
                            this.f315345i = yVarM3;
                        } else if (iF == 50) {
                            com.google.protobuf.y yVarM4 = d0Var.m();
                            this.f315340d |= 32;
                            this.f315346m = yVarM4;
                        } else if (iF == 56) {
                            this.f315340d |= 64;
                            this.f315347n = d0Var.G();
                        } else if (iF != 66) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            i builder = (this.f315340d & 128) != 0 ? this.f315348o.toBuilder() : null;
                            j jVar = (j) d0Var.v(j.f315389g, t4Var);
                            this.f315348o = jVar;
                            if (builder != null) {
                                builder.f(jVar);
                                this.f315348o = builder.buildPartial();
                            }
                            this.f315340d |= 128;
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
