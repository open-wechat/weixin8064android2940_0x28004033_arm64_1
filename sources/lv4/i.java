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
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class i extends l6 implements r8 {

    /* renamed from: s, reason: collision with root package name */
    public static final i f300951s = new i();

    /* renamed from: t, reason: collision with root package name */
    public static final e9 f300952t = new g();

    /* renamed from: d, reason: collision with root package name */
    public List f300953d;

    /* renamed from: e, reason: collision with root package name */
    public long f300954e;

    /* renamed from: f, reason: collision with root package name */
    public long f300955f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f300956g;

    /* renamed from: h, reason: collision with root package name */
    public f f300957h;

    /* renamed from: i, reason: collision with root package name */
    public List f300958i;

    /* renamed from: m, reason: collision with root package name */
    public u0 f300959m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f300960n;

    /* renamed from: o, reason: collision with root package name */
    public List f300961o;

    /* renamed from: p, reason: collision with root package name */
    public y f300962p;

    /* renamed from: q, reason: collision with root package name */
    public y f300963q;

    /* renamed from: r, reason: collision with root package name */
    public byte f300964r;

    public i(q5 q5Var, g gVar) {
        super(q5Var);
        this.f300964r = (byte) -1;
    }

    public static i n(byte[] bArr) {
        return (i) f300952t.parseFrom(bArr);
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return super.equals(obj);
        }
        i iVar = (i) obj;
        if (!this.f300953d.equals(iVar.f300953d) || this.f300954e != iVar.f300954e || this.f300955f != iVar.f300955f || this.f300956g != iVar.f300956g) {
            return false;
        }
        f fVar = this.f300957h;
        if ((fVar != null) != (iVar.f300957h != null)) {
            return false;
        }
        if (((fVar != null) && !k().equals(iVar.k())) || !this.f300958i.equals(iVar.f300958i)) {
            return false;
        }
        u0 u0Var = this.f300959m;
        if ((u0Var != null) != (iVar.f300959m != null)) {
            return false;
        }
        if (((u0Var != null) && !m().equals(iVar.m())) || this.f300960n != iVar.f300960n || !this.f300961o.equals(iVar.f300961o)) {
            return false;
        }
        y yVar = this.f300962p;
        if ((yVar != null) != (iVar.f300962p != null)) {
            return false;
        }
        if ((yVar != null) && !j().equals(iVar.j())) {
            return false;
        }
        y yVar2 = this.f300963q;
        if ((yVar2 != null) != (iVar.f300963q != null)) {
            return false;
        }
        return (!(yVar2 != null) || l().equals(iVar.l())) && this.unknownFields.equals(iVar.unknownFields);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f300951s;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iN = 0;
        for (int i17 = 0; i17 < this.f300953d.size(); i17++) {
            iN += com.google.protobuf.k0.n(1, (o8) this.f300953d.get(i17));
        }
        long j16 = this.f300954e;
        if (j16 != 0) {
            iN += com.google.protobuf.k0.m(2, j16);
        }
        long j17 = this.f300955f;
        if (j17 != 0) {
            iN += com.google.protobuf.k0.m(3, j17);
        }
        boolean z16 = this.f300956g;
        if (z16) {
            iN += com.google.protobuf.k0.b(4, z16);
        }
        if (this.f300957h != null) {
            iN += com.google.protobuf.k0.n(5, k());
        }
        for (int i18 = 0; i18 < this.f300958i.size(); i18++) {
            iN += com.google.protobuf.k0.n(6, (o8) this.f300958i.get(i18));
        }
        if (this.f300959m != null) {
            iN += com.google.protobuf.k0.n(7, m());
        }
        boolean z17 = this.f300960n;
        if (z17) {
            iN += com.google.protobuf.k0.b(8, z17);
        }
        for (int i19 = 0; i19 < this.f300961o.size(); i19++) {
            iN += com.google.protobuf.k0.n(9, (o8) this.f300961o.get(i19));
        }
        if (this.f300962p != null) {
            iN += com.google.protobuf.k0.n(10, j());
        }
        if (this.f300963q != null) {
            iN += com.google.protobuf.k0.n(11, l());
        }
        int serializedSize = iN + this.unknownFields.getSerializedSize();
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
        int iHashCode = r0.f301065w.hashCode() + i1.CTRL_INDEX;
        if (this.f300953d.size() > 0) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + this.f300953d.hashCode();
        }
        int iB = (((((((((((iHashCode * 37) + 2) * 53) + w6.b(this.f300954e)) * 37) + 3) * 53) + w6.b(this.f300955f)) * 37) + 4) * 53) + w6.a(this.f300956g);
        if (this.f300957h != null) {
            iB = (((iB * 37) + 5) * 53) + k().hashCode();
        }
        if (this.f300958i.size() > 0) {
            iB = (((iB * 37) + 6) * 53) + this.f300958i.hashCode();
        }
        if (this.f300959m != null) {
            iB = (((iB * 37) + 7) * 53) + m().hashCode();
        }
        int iA = (((iB * 37) + 8) * 53) + w6.a(this.f300960n);
        if (this.f300961o.size() > 0) {
            iA = (((iA * 37) + 9) * 53) + this.f300961o.hashCode();
        }
        if (this.f300962p != null) {
            iA = (((iA * 37) + 10) * 53) + j().hashCode();
        }
        if (this.f300963q != null) {
            iA = (((iA * 37) + 11) * 53) + l().hashCode();
        }
        int iHashCode2 = (iA * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301066x;
        j6Var.c(i.class, h.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f300964r;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f300964r = (byte) 1;
        return true;
    }

    public y j() {
        y yVar = this.f300962p;
        return yVar == null ? y.f301107i : yVar;
    }

    public f k() {
        f fVar = this.f300957h;
        return fVar == null ? f.f300922i : fVar;
    }

    public y l() {
        y yVar = this.f300963q;
        return yVar == null ? y.f301107i : yVar;
    }

    public u0 m() {
        u0 u0Var = this.f300959m;
        return u0Var == null ? u0.f301090i : u0Var;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 newBuilderForType() {
        return f300951s.toBuilder();
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new i();
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public h toBuilder() {
        if (this == f300951s) {
            return new h(null);
        }
        h hVar = new h(null);
        hVar.h(this);
        return hVar;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        for (int i16 = 0; i16 < this.f300953d.size(); i16++) {
            k0Var.J(1, (o8) this.f300953d.get(i16));
        }
        long j16 = this.f300954e;
        if (j16 != 0) {
            k0Var.T(2, j16);
        }
        long j17 = this.f300955f;
        if (j17 != 0) {
            k0Var.T(3, j17);
        }
        boolean z16 = this.f300956g;
        if (z16) {
            k0Var.x(4, z16);
        }
        if (this.f300957h != null) {
            k0Var.J(5, k());
        }
        for (int i17 = 0; i17 < this.f300958i.size(); i17++) {
            k0Var.J(6, (o8) this.f300958i.get(i17));
        }
        if (this.f300959m != null) {
            k0Var.J(7, m());
        }
        boolean z17 = this.f300960n;
        if (z17) {
            k0Var.x(8, z17);
        }
        for (int i18 = 0; i18 < this.f300961o.size(); i18++) {
            k0Var.J(9, (o8) this.f300961o.get(i18));
        }
        if (this.f300962p != null) {
            k0Var.J(10, j());
        }
        if (this.f300963q != null) {
            k0Var.J(11, l());
        }
        this.unknownFields.writeTo(k0Var);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return f300951s;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 newBuilderForType() {
        return f300951s.toBuilder();
    }

    public i() {
        this.f300964r = (byte) -1;
        this.f300953d = Collections.emptyList();
        this.f300958i = Collections.emptyList();
        this.f300961o = Collections.emptyList();
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new h(r5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public i(com.google.protobuf.d0 d0Var, t4 t4Var, g gVar) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        char c16 = 0;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    switch (iF) {
                        case 0:
                            z16 = true;
                        case 10:
                            int i16 = (c16 == true ? 1 : 0) & 1;
                            c16 = c16;
                            if (i16 == 0) {
                                this.f300953d = new ArrayList();
                                c16 = (c16 == true ? 1 : 0) | 1;
                            }
                            this.f300953d.add(d0Var.v(n0.A, t4Var));
                        case 16:
                            this.f300954e = d0Var.u();
                        case 24:
                            this.f300955f = d0Var.u();
                        case 32:
                            this.f300956g = d0Var.l();
                        case 42:
                            f fVar = this.f300957h;
                            e builder = fVar != null ? fVar.toBuilder() : null;
                            f fVar2 = (f) d0Var.v(f.f300923m, t4Var);
                            this.f300957h = fVar2;
                            if (builder != null) {
                                builder.f(fVar2);
                                this.f300957h = builder.buildPartial();
                            }
                        case 50:
                            int i17 = (c16 == true ? 1 : 0) & 2;
                            c16 = c16;
                            if (i17 == 0) {
                                this.f300958i = new ArrayList();
                                c16 = (c16 == true ? 1 : 0) | 2;
                            }
                            this.f300958i.add(d0Var.v(s.f301070i, t4Var));
                        case 58:
                            u0 u0Var = this.f300959m;
                            t0 builder2 = u0Var != null ? u0Var.toBuilder() : null;
                            u0 u0Var2 = (u0) d0Var.v(u0.f301091m, t4Var);
                            this.f300959m = u0Var2;
                            if (builder2 != null) {
                                builder2.e(u0Var2);
                                this.f300959m = builder2.buildPartial();
                            }
                        case 64:
                            this.f300960n = d0Var.l();
                        case 74:
                            int i18 = (c16 == true ? 1 : 0) & 4;
                            c16 = c16;
                            if (i18 == 0) {
                                this.f300961o = new ArrayList();
                                c16 = (c16 == true ? 1 : 0) | 4;
                            }
                            this.f300961o.add(d0Var.v(l.f300976i, t4Var));
                        case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                            y yVar = this.f300962p;
                            x builder3 = yVar != null ? yVar.toBuilder() : null;
                            y yVar2 = (y) d0Var.v(y.f301108m, t4Var);
                            this.f300962p = yVar2;
                            if (builder3 != null) {
                                builder3.e(yVar2);
                                this.f300962p = builder3.buildPartial();
                            }
                        case 90:
                            y yVar3 = this.f300963q;
                            x builder4 = yVar3 != null ? yVar3.toBuilder() : null;
                            y yVar4 = (y) d0Var.v(y.f301108m, t4Var);
                            this.f300963q = yVar4;
                            if (builder4 != null) {
                                builder4.e(yVar4);
                                this.f300963q = builder4.buildPartial();
                            }
                        default:
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                z16 = true;
                            }
                    }
                } catch (y6 e16) {
                    e16.f27355d = this;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = this;
                    throw y6Var;
                }
            } finally {
                if (((c16 == true ? 1 : 0) & 1) != 0) {
                    this.f300953d = Collections.unmodifiableList(this.f300953d);
                }
                if (((c16 == true ? 1 : 0) & 2) != 0) {
                    this.f300958i = Collections.unmodifiableList(this.f300958i);
                }
                if (((c16 == true ? 1 : 0) & 4) != 0) {
                    this.f300961o = Collections.unmodifiableList(this.f300961o);
                }
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }
}
