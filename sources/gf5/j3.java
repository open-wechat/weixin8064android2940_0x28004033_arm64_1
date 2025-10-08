package gf5;

/* loaded from: classes2.dex */
public class j3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241188d;

    /* renamed from: e, reason: collision with root package name */
    public int f241189e;

    /* renamed from: f, reason: collision with root package name */
    public String f241190f;

    /* renamed from: g, reason: collision with root package name */
    public String f241191g;

    /* renamed from: h, reason: collision with root package name */
    public String f241192h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f241193i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f241194m = new boolean[7];

    static {
        new j3();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j3)) {
            return false;
        }
        j3 j3Var = (j3) fVar;
        return oy0.f.a(Integer.valueOf(this.f241188d), Integer.valueOf(j3Var.f241188d)) && oy0.f.a(Integer.valueOf(this.f241189e), Integer.valueOf(j3Var.f241189e)) && oy0.f.a(this.f241190f, j3Var.f241190f) && oy0.f.a(this.f241191g, j3Var.f241191g) && oy0.f.a(this.f241192h, j3Var.f241192h) && oy0.f.a(this.f241193i, j3Var.f241193i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241194m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241188d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241189e);
            }
            String str = this.f241190f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f241191g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f241192h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f241193i;
            if (gVar != null && zArr[6]) {
                aVar.b(6, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241188d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241189e);
            }
            String str4 = this.f241190f;
            if (str4 != null && zArr[3]) {
                iE += gl5.a.j(3, str4);
            }
            String str5 = this.f241191g;
            if (str5 != null && zArr[4]) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f241192h;
            if (str6 != null && zArr[5]) {
                iE += gl5.a.j(5, str6);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f241193i;
            return (gVar2 == null || !zArr[6]) ? iE : iE + gl5.a.b(6, gVar2);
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
        switch (iIntValue) {
            case 1:
                this.f241188d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241189e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241190f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241191g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241192h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241193i = aVar3.d(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (j3) super.parseFrom(bArr);
    }
}
