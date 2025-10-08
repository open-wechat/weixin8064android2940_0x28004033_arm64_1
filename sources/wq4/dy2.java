package wq4;

/* loaded from: classes4.dex */
public class dy2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397751d;

    /* renamed from: e, reason: collision with root package name */
    public int f397752e;

    /* renamed from: f, reason: collision with root package name */
    public int f397753f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397754g;

    /* renamed from: h, reason: collision with root package name */
    public String f397755h;

    /* renamed from: i, reason: collision with root package name */
    public String f397756i;

    /* renamed from: m, reason: collision with root package name */
    public String f397757m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dy2)) {
            return false;
        }
        dy2 dy2Var = (dy2) fVar;
        return oy0.f.a(this.f397751d, dy2Var.f397751d) && oy0.f.a(Integer.valueOf(this.f397752e), Integer.valueOf(dy2Var.f397752e)) && oy0.f.a(Integer.valueOf(this.f397753f), Integer.valueOf(dy2Var.f397753f)) && oy0.f.a(this.f397754g, dy2Var.f397754g) && oy0.f.a(this.f397755h, dy2Var.f397755h) && oy0.f.a(this.f397756i, dy2Var.f397756i) && oy0.f.a(this.f397757m, dy2Var.f397757m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397751d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f397752e);
            aVar.e(3, this.f397753f);
            com.tencent.mm.protobuf.g gVar = this.f397754g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            String str2 = this.f397755h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f397756i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f397757m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f397751d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.e(2, this.f397752e) + gl5.a.e(3, this.f397753f);
            com.tencent.mm.protobuf.g gVar2 = this.f397754g;
            if (gVar2 != null) {
                iJ += gl5.a.b(4, gVar2);
            }
            String str6 = this.f397755h;
            if (str6 != null) {
                iJ += gl5.a.j(5, str6);
            }
            String str7 = this.f397756i;
            if (str7 != null) {
                iJ += gl5.a.j(6, str7);
            }
            String str8 = this.f397757m;
            return str8 != null ? iJ + gl5.a.j(8, str8) : iJ;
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
        dy2 dy2Var = (dy2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                dy2Var.f397751d = aVar3.k(iIntValue);
                return 0;
            case 2:
                dy2Var.f397752e = aVar3.g(iIntValue);
                return 0;
            case 3:
                dy2Var.f397753f = aVar3.g(iIntValue);
                return 0;
            case 4:
                dy2Var.f397754g = aVar3.d(iIntValue);
                return 0;
            case 5:
                dy2Var.f397755h = aVar3.k(iIntValue);
                return 0;
            case 6:
                dy2Var.f397756i = aVar3.k(iIntValue);
                return 0;
            case 7:
            default:
                return -1;
            case 8:
                dy2Var.f397757m = aVar3.k(iIntValue);
                return 0;
        }
    }
}
