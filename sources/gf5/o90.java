package gf5;

/* loaded from: classes4.dex */
public class o90 extends com.tencent.mm.protobuf.f {

    /* renamed from: m, reason: collision with root package name */
    public static final o90 f242964m = new o90();

    /* renamed from: d, reason: collision with root package name */
    public boolean f242965d;

    /* renamed from: e, reason: collision with root package name */
    public int f242966e;

    /* renamed from: f, reason: collision with root package name */
    public String f242967f;

    /* renamed from: g, reason: collision with root package name */
    public id0 f242968g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f242969h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f242970i = new boolean[6];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o90)) {
            return false;
        }
        o90 o90Var = (o90) fVar;
        return oy0.f.a(Boolean.valueOf(this.f242965d), Boolean.valueOf(o90Var.f242965d)) && oy0.f.a(Integer.valueOf(this.f242966e), Integer.valueOf(o90Var.f242966e)) && oy0.f.a(this.f242967f, o90Var.f242967f) && oy0.f.a(this.f242968g, o90Var.f242968g) && oy0.f.a(Boolean.valueOf(this.f242969h), Boolean.valueOf(o90Var.f242969h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242970i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f242965d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242966e);
            }
            String str = this.f242967f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            id0 id0Var = this.f242968g;
            if (id0Var != null && zArr[4]) {
                aVar.e(4, id0Var.f240986d);
            }
            if (zArr[5]) {
                aVar.a(5, this.f242969h);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f242965d) : 0;
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f242966e);
            }
            String str2 = this.f242967f;
            if (str2 != null && zArr[3]) {
                iA += gl5.a.j(3, str2);
            }
            id0 id0Var2 = this.f242968g;
            if (id0Var2 != null && zArr[4]) {
                iA += gl5.a.e(4, id0Var2.f240986d);
            }
            return zArr[5] ? iA + gl5.a.a(5, this.f242969h) : iA;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f242965d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242966e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f242967f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            int iG = aVar3.g(iIntValue);
            this.f242968g = iG != 0 ? iG != 1 ? iG != 2 ? null : id0.StatusXml_InteractionDelete : id0.StatusXml_InteractionUpdate : id0.StatusXml_InteractionNone;
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f242969h = aVar3.c(iIntValue);
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (o90) super.parseFrom(bArr);
    }
}
