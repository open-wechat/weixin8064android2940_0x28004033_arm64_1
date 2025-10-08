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
public final class s extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final s f315467h = new s();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f315468i = new q();

    /* renamed from: d, reason: collision with root package name */
    public int f315469d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f315470e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f315471f;

    /* renamed from: g, reason: collision with root package name */
    public byte f315472g;

    public s(q5 q5Var, a aVar) {
        super(q5Var);
        this.f315472g = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return super.equals(obj);
        }
        s sVar = (s) obj;
        int i16 = this.f315469d;
        if (((i16 & 1) != 0) != ((sVar.f315469d & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !getContent().equals(sVar.getContent())) {
            return false;
        }
        int i17 = this.f315469d;
        if (((i17 & 2) != 0) != ((sVar.f315469d & 2) != 0)) {
            return false;
        }
        return (!((i17 & 2) != 0) || g().equals(sVar.g())) && this.unknownFields.equals(sVar.unknownFields);
    }

    public String g() {
        Object obj = this.f315471f;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315471f = strS;
        }
        return strS;
    }

    public String getContent() {
        Object obj = this.f315470e;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315470e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f315467h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f315469d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f315470e) : 0;
        if ((this.f315469d & 2) != 0) {
            iComputeStringSize += l6.computeStringSize(2, this.f315471f);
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
    public r toBuilder() {
        if (this == f315467h) {
            return new r(null);
        }
        r rVar = new r(null);
        rVar.e(this);
        return rVar;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = o0.f315452u.hashCode() + i1.CTRL_INDEX;
        if ((this.f315469d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getContent().hashCode();
        }
        if ((this.f315469d & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + g().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315453v;
        j6Var.c(s.class, r.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f315472g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f315472g = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f315467h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new s();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f315469d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f315470e);
        }
        if ((this.f315469d & 2) != 0) {
            l6.writeString(k0Var, 2, this.f315471f);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f315467h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f315467h.toBuilder();
    }

    public s() {
        this.f315472g = (byte) -1;
        this.f315470e = "";
        this.f315471f = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new r(r5Var, null);
    }

    public s(com.google.protobuf.d0 d0Var, t4 t4Var, a aVar) {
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
                            this.f315469d = 1 | this.f315469d;
                            this.f315470e = yVarM;
                        } else if (iF != 18) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            com.google.protobuf.y yVarM2 = d0Var.m();
                            this.f315469d |= 2;
                            this.f315471f = yVarM2;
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
