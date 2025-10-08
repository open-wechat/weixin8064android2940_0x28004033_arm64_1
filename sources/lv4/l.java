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
import com.google.protobuf.w6;
import com.google.protobuf.wa;
import com.google.protobuf.y6;
import com.tencent.mm.plugin.appbrand.jsapi.share.i1;
import java.io.IOException;

/* loaded from: classes14.dex */
public final class l extends l6 implements r8 {

    /* renamed from: h, reason: collision with root package name */
    public static final l f300975h = new l();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f300976i = new j();

    /* renamed from: d, reason: collision with root package name */
    public volatile Object f300977d;

    /* renamed from: e, reason: collision with root package name */
    public int f300978e;

    /* renamed from: f, reason: collision with root package name */
    public long f300979f;

    /* renamed from: g, reason: collision with root package name */
    public byte f300980g;

    public l(q5 q5Var, j jVar) {
        super(q5Var);
        this.f300980g = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return super.equals(obj);
        }
        l lVar = (l) obj;
        return g().equals(lVar.g()) && this.f300978e == lVar.f300978e && this.f300979f == lVar.f300979f && this.unknownFields.equals(lVar.unknownFields);
    }

    public String g() {
        Object obj = this.f300977d;
        if (obj instanceof String) {
            return (String) obj;
        }
        String strS = ((com.google.protobuf.y) obj).s();
        this.f300977d = strS;
        return strS;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f300975h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        com.google.protobuf.y yVarJ;
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        Object obj = this.f300977d;
        if (obj instanceof String) {
            yVarJ = com.google.protobuf.y.j((String) obj);
            this.f300977d = yVarJ;
        } else {
            yVarJ = (com.google.protobuf.y) obj;
        }
        int iComputeStringSize = yVarJ.isEmpty() ? 0 : 0 + l6.computeStringSize(1, this.f300977d);
        int i17 = this.f300978e;
        if (i17 != 0) {
            iComputeStringSize += com.google.protobuf.k0.k(2, i17);
        }
        long j16 = this.f300979f;
        if (j16 != 0) {
            iComputeStringSize += com.google.protobuf.k0.m(3, j16);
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
    public k toBuilder() {
        if (this == f300975h) {
            return new k(null);
        }
        k kVar = new k(null);
        kVar.e(this);
        return kVar;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((((((((((((i1.CTRL_INDEX + r0.f301063u.hashCode()) * 37) + 1) * 53) + g().hashCode()) * 37) + 2) * 53) + this.f300978e) * 37) + 3) * 53) + w6.b(this.f300979f)) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301064v;
        j6Var.c(l.class, k.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f300980g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f300980g = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f300975h.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new l();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        com.google.protobuf.y yVarJ;
        Object obj = this.f300977d;
        if (obj instanceof String) {
            yVarJ = com.google.protobuf.y.j((String) obj);
            this.f300977d = yVarJ;
        } else {
            yVarJ = (com.google.protobuf.y) obj;
        }
        if (!yVarJ.isEmpty()) {
            l6.writeString(k0Var, 1, this.f300977d);
        }
        int i16 = this.f300978e;
        if (i16 != 0) {
            k0Var.H(2, i16);
        }
        long j16 = this.f300979f;
        if (j16 != 0) {
            k0Var.T(3, j16);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f300975h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f300975h.toBuilder();
    }

    public l() {
        this.f300980g = (byte) -1;
        this.f300977d = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new k(r5Var, null);
    }

    public l(com.google.protobuf.d0 d0Var, t4 t4Var, j jVar) {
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
                            this.f300977d = d0Var.E();
                        } else if (iF == 16) {
                            this.f300978e = d0Var.t();
                        } else if (iF != 24) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f300979f = d0Var.u();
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
