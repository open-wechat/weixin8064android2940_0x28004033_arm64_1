package gf5;

/* loaded from: classes8.dex */
public class k4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241516d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f241517e;

    /* renamed from: f, reason: collision with root package name */
    public int f241518f;

    /* renamed from: g, reason: collision with root package name */
    public String f241519g;

    /* renamed from: h, reason: collision with root package name */
    public String f241520h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f241521i = new boolean[6];

    static {
        new k4();
    }

    public com.tencent.mm.protobuf.g b() {
        return this.f241521i[2] ? this.f241517e : com.tencent.mm.protobuf.g.f181695b;
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public k4 parseFrom(byte[] bArr) {
        return (k4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k4)) {
            return false;
        }
        k4 k4Var = (k4) fVar;
        return oy0.f.a(Integer.valueOf(this.f241516d), Integer.valueOf(k4Var.f241516d)) && oy0.f.a(this.f241517e, k4Var.f241517e) && oy0.f.a(Integer.valueOf(this.f241518f), Integer.valueOf(k4Var.f241518f)) && oy0.f.a(this.f241519g, k4Var.f241519g) && oy0.f.a(this.f241520h, k4Var.f241520h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241521i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241516d);
            }
            com.tencent.mm.protobuf.g gVar = this.f241517e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241518f);
            }
            String str = this.f241519g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            String str2 = this.f241520h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241516d) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f241517e;
            if (gVar2 != null && zArr[2]) {
                iE += gl5.a.b(2, gVar2);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f241518f);
            }
            String str3 = this.f241519g;
            if (str3 != null && zArr[4]) {
                iE += gl5.a.j(4, str3);
            }
            String str4 = this.f241520h;
            return (str4 == null || !zArr[5]) ? iE : iE + gl5.a.j(5, str4);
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
            this.f241516d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241517e = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241518f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f241519g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f241520h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
