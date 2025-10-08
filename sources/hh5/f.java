package hh5;

import com.google.protobuf.b8;
import com.google.protobuf.c8;
import com.google.protobuf.d0;
import com.google.protobuf.d8;
import com.google.protobuf.e9;
import com.google.protobuf.j6;
import com.google.protobuf.j8;
import com.google.protobuf.k0;
import com.google.protobuf.k6;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.n8;
import com.google.protobuf.o8;
import com.google.protobuf.q5;
import com.google.protobuf.q7;
import com.google.protobuf.r5;
import com.google.protobuf.r8;
import com.google.protobuf.sa;
import com.google.protobuf.t4;
import com.google.protobuf.t7;
import com.google.protobuf.w6;
import com.google.protobuf.wa;
import com.google.protobuf.y;
import com.google.protobuf.y6;
import com.tencent.mm.plugin.appbrand.jsapi.share.i1;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public final class f extends l6 implements r8 {

    /* renamed from: n */
    public static final f f261732n = new f();

    /* renamed from: o */
    public static final e9 f261733o = new c();

    /* renamed from: d */
    public long f261734d;

    /* renamed from: e */
    public long f261735e;

    /* renamed from: f */
    public volatile Object f261736f;

    /* renamed from: g */
    public d8 f261737g;

    /* renamed from: h */
    public int f261738h;

    /* renamed from: i */
    public int f261739i;

    /* renamed from: m */
    public byte f261740m;

    public f(q5 q5Var, b bVar) {
        super(q5Var);
        this.f261740m = (byte) -1;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return super.equals(obj);
        }
        f fVar = (f) obj;
        return this.f261734d == fVar.f261734d && this.f261735e == fVar.f261735e && getName().equals(fVar.getName()) && g().equals(fVar.g()) && this.f261738h == fVar.f261738h && this.f261739i == fVar.f261739i && this.unknownFields.equals(fVar.unknownFields);
    }

    public final d8 g() {
        d8 d8Var = this.f261737g;
        return d8Var == null ? new d8(e.f261731a, c8.MAP, Collections.emptyMap()) : d8Var;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f261732n;
    }

    public String getName() {
        Object obj = this.f261736f;
        if (obj instanceof String) {
            return (String) obj;
        }
        String strS = ((y) obj).s();
        this.f261736f = strS;
        return strS;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        y yVarJ;
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        long j16 = this.f261734d;
        int iS = j16 != 0 ? 0 + k0.s(1, j16) : 0;
        long j17 = this.f261735e;
        if (j17 != 0) {
            iS += k0.s(2, j17);
        }
        Object obj = this.f261736f;
        if (obj instanceof String) {
            yVarJ = y.j((String) obj);
            this.f261736f = yVarJ;
        } else {
            yVarJ = (y) obj;
        }
        if (!yVarJ.isEmpty()) {
            iS += l6.computeStringSize(3, this.f261736f);
        }
        for (Map.Entry entry : g().e().entrySet()) {
            q7 q7VarNewBuilderForType = e.f261731a.newBuilderForType();
            q7VarNewBuilderForType.f27065e = entry.getKey();
            q7VarNewBuilderForType.f27067g = true;
            q7VarNewBuilderForType.f27066f = entry.getValue();
            q7VarNewBuilderForType.f27068h = true;
            iS += k0.n(4, q7VarNewBuilderForType.build());
        }
        int i17 = this.f261738h;
        if (i17 != 0) {
            iS += k0.k(5, i17);
        }
        int i18 = this.f261739i;
        if (i18 != 0) {
            iS += k0.k(6, i18);
        }
        int serializedSize = iS + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: h */
    public d toBuilder() {
        if (this == f261732n) {
            return new d(null);
        }
        d dVar = new d(null);
        dVar.f(this);
        return dVar;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = ((((((((((((i1.CTRL_INDEX + g.f261741a.hashCode()) * 37) + 1) * 53) + w6.b(this.f261734d)) * 37) + 2) * 53) + w6.b(this.f261735e)) * 37) + 3) * 53) + getName().hashCode();
        if (!g().e().isEmpty()) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + g().hashCode();
        }
        int iHashCode2 = (((((((((iHashCode * 37) + 5) * 53) + this.f261738h) * 37) + 6) * 53) + this.f261739i) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = g.f261742b;
        j6Var.c(f.class, d.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6
    public d8 internalGetMapField(int i16) {
        if (i16 == 4) {
            return g();
        }
        throw new RuntimeException("Invalid map field number: " + i16);
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f261740m;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f261740m = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f261732n.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new f();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        y yVarJ;
        long j16 = this.f261734d;
        if (j16 != 0) {
            k0Var.T(1, j16);
        }
        long j17 = this.f261735e;
        if (j17 != 0) {
            k0Var.T(2, j17);
        }
        Object obj = this.f261736f;
        if (obj instanceof String) {
            yVarJ = y.j((String) obj);
            this.f261736f = yVarJ;
        } else {
            yVarJ = (y) obj;
        }
        if (!yVarJ.isEmpty()) {
            l6.writeString(k0Var, 3, this.f261736f);
        }
        l6.serializeStringMapTo(k0Var, g(), e.f261731a, 4);
        int i16 = this.f261738h;
        if (i16 != 0) {
            k0Var.H(5, i16);
        }
        int i17 = this.f261739i;
        if (i17 != 0) {
            k0Var.H(6, i17);
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f261732n;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f261732n.toBuilder();
    }

    public f() {
        this.f261740m = (byte) -1;
        this.f261736f = "";
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new d(r5Var, null);
    }

    public f(d0 d0Var, t4 t4Var, b bVar) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        boolean z17 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 8) {
                            this.f261734d = d0Var.H();
                        } else if (iF == 16) {
                            this.f261735e = d0Var.H();
                        } else if (iF == 26) {
                            this.f261736f = d0Var.E();
                        } else if (iF == 34) {
                            if (!(z17 & true)) {
                                this.f261737g = new d8(e.f261731a, c8.MAP, new LinkedHashMap());
                                z17 |= true;
                            }
                            t7 t7Var = (t7) d0Var.v(e.f261731a.f27167f.f27112f, t4Var);
                            ((b8) this.f261737g.g()).put(t7Var.f27165d, t7Var.f27166e);
                        } else if (iF == 40) {
                            this.f261738h = d0Var.t();
                        } else if (iF != 48) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f261739i = d0Var.t();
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
            } catch (Throwable th6) {
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
                throw th6;
            }
        }
        this.unknownFields = saVarB.build();
        makeExtensionsImmutable();
    }
}
