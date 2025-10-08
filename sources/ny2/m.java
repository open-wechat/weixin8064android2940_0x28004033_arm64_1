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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class m extends l6 implements r8 {

    /* renamed from: m, reason: collision with root package name */
    public static final m f315408m = new m();

    /* renamed from: n, reason: collision with root package name */
    public static final e9 f315409n = new k();

    /* renamed from: d, reason: collision with root package name */
    public int f315410d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f315411e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f315412f;

    /* renamed from: g, reason: collision with root package name */
    public List f315413g;

    /* renamed from: h, reason: collision with root package name */
    public List f315414h;

    /* renamed from: i, reason: collision with root package name */
    public byte f315415i;

    public m(q5 q5Var, a aVar) {
        super(q5Var);
        this.f315415i = (byte) -1;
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
        int i16 = this.f315410d;
        if (((i16 & 1) != 0) != ((mVar.f315410d & 1) != 0)) {
            return false;
        }
        if (((i16 & 1) != 0) && !i().equals(mVar.i())) {
            return false;
        }
        int i17 = this.f315410d;
        if (((i17 & 2) != 0) != ((mVar.f315410d & 2) != 0)) {
            return false;
        }
        return (!((i17 & 2) != 0) || j().equals(mVar.j())) && this.f315413g.equals(mVar.f315413g) && this.f315414h.equals(mVar.f315414h) && this.unknownFields.equals(mVar.unknownFields);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f315408m;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = (this.f315410d & 1) != 0 ? l6.computeStringSize(1, this.f315411e) + 0 : 0;
        if ((this.f315410d & 2) != 0) {
            iComputeStringSize += l6.computeStringSize(2, this.f315412f);
        }
        for (int i17 = 0; i17 < this.f315413g.size(); i17++) {
            iComputeStringSize += com.google.protobuf.k0.n(3, (o8) this.f315413g.get(i17));
        }
        for (int i18 = 0; i18 < this.f315414h.size(); i18++) {
            iComputeStringSize += com.google.protobuf.k0.n(4, (o8) this.f315414h.get(i18));
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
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
        int iHashCode = o0.f315440i.hashCode() + i1.CTRL_INDEX;
        if ((this.f315410d & 1) != 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + i().hashCode();
        }
        if ((this.f315410d & 2) != 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + j().hashCode();
        }
        if (this.f315413g.size() > 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + this.f315413g.hashCode();
        }
        if (this.f315414h.size() > 0) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + this.f315414h.hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    public String i() {
        Object obj = this.f315411e;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315411e = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315441j;
        j6Var.c(m.class, l.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f315415i;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f315415i = (byte) 1;
        return true;
    }

    public String j() {
        Object obj = this.f315412f;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f315412f = strS;
        }
        return strS;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public l toBuilder() {
        if (this == f315408m) {
            return new l(null);
        }
        l lVar = new l(null);
        lVar.h(this);
        return lVar;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f315408m.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new m();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f315410d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f315411e);
        }
        if ((this.f315410d & 2) != 0) {
            l6.writeString(k0Var, 2, this.f315412f);
        }
        for (int i16 = 0; i16 < this.f315413g.size(); i16++) {
            k0Var.J(3, (o8) this.f315413g.get(i16));
        }
        for (int i17 = 0; i17 < this.f315414h.size(); i17++) {
            k0Var.J(4, (o8) this.f315414h.get(i17));
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f315408m;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f315408m.toBuilder();
    }

    public m() {
        this.f315415i = (byte) -1;
        this.f315411e = "";
        this.f315412f = "";
        this.f315413g = Collections.emptyList();
        this.f315414h = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new l(r5Var, null);
    }

    public m(com.google.protobuf.d0 d0Var, t4 t4Var, a aVar) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 10) {
                            com.google.protobuf.y yVarM = d0Var.m();
                            this.f315410d = 1 | this.f315410d;
                            this.f315411e = yVarM;
                        } else if (iF == 18) {
                            com.google.protobuf.y yVarM2 = d0Var.m();
                            this.f315410d |= 2;
                            this.f315412f = yVarM2;
                        } else if (iF == 26) {
                            if ((i16 & 4) == 0) {
                                this.f315413g = new ArrayList();
                                i16 |= 4;
                            }
                            this.f315413g.add((p) d0Var.v(p.f315459i, t4Var));
                        } else if (iF != 34) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            if ((i16 & 8) == 0) {
                                this.f315414h = new ArrayList();
                                i16 |= 8;
                            }
                            this.f315414h.add((v) d0Var.v(v.f315478i, t4Var));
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
                if ((i16 & 4) != 0) {
                    this.f315413g = Collections.unmodifiableList(this.f315413g);
                }
                if ((i16 & 8) != 0) {
                    this.f315414h = Collections.unmodifiableList(this.f315414h);
                }
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }
}
