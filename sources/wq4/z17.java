package wq4;

/* loaded from: classes2.dex */
public class z17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415689d;

    /* renamed from: e, reason: collision with root package name */
    public int f415690e;

    /* renamed from: f, reason: collision with root package name */
    public String f415691f;

    /* renamed from: g, reason: collision with root package name */
    public String f415692g;

    /* renamed from: h, reason: collision with root package name */
    public String f415693h;

    /* renamed from: i, reason: collision with root package name */
    public String f415694i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z17)) {
            return false;
        }
        z17 z17Var = (z17) fVar;
        return oy0.f.a(this.f415689d, z17Var.f415689d) && oy0.f.a(Integer.valueOf(this.f415690e), Integer.valueOf(z17Var.f415690e)) && oy0.f.a(this.f415691f, z17Var.f415691f) && oy0.f.a(this.f415692g, z17Var.f415692g) && oy0.f.a(this.f415693h, z17Var.f415693h) && oy0.f.a(this.f415694i, z17Var.f415694i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415689d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f415690e);
            String str2 = this.f415691f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f415692g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f415693h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f415694i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f415689d;
            int iJ = (str6 != null ? 0 + gl5.a.j(1, str6) : 0) + gl5.a.e(2, this.f415690e);
            String str7 = this.f415691f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f415692g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            String str9 = this.f415693h;
            if (str9 != null) {
                iJ += gl5.a.j(5, str9);
            }
            String str10 = this.f415694i;
            return str10 != null ? iJ + gl5.a.j(6, str10) : iJ;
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
        z17 z17Var = (z17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                z17Var.f415689d = aVar3.k(iIntValue);
                return 0;
            case 2:
                z17Var.f415690e = aVar3.g(iIntValue);
                return 0;
            case 3:
                z17Var.f415691f = aVar3.k(iIntValue);
                return 0;
            case 4:
                z17Var.f415692g = aVar3.k(iIntValue);
                return 0;
            case 5:
                z17Var.f415693h = aVar3.k(iIntValue);
                return 0;
            case 6:
                z17Var.f415694i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
