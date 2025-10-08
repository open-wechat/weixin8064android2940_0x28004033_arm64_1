package wq4;

/* loaded from: classes2.dex */
public class k66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402937d;

    /* renamed from: e, reason: collision with root package name */
    public String f402938e;

    /* renamed from: f, reason: collision with root package name */
    public int f402939f;

    /* renamed from: g, reason: collision with root package name */
    public String f402940g;

    /* renamed from: h, reason: collision with root package name */
    public String f402941h;

    /* renamed from: i, reason: collision with root package name */
    public String f402942i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k66)) {
            return false;
        }
        k66 k66Var = (k66) fVar;
        return oy0.f.a(this.f402937d, k66Var.f402937d) && oy0.f.a(this.f402938e, k66Var.f402938e) && oy0.f.a(Integer.valueOf(this.f402939f), Integer.valueOf(k66Var.f402939f)) && oy0.f.a(this.f402940g, k66Var.f402940g) && oy0.f.a(this.f402941h, k66Var.f402941h) && oy0.f.a(this.f402942i, k66Var.f402942i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402937d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402938e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f402939f);
            String str3 = this.f402940g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f402941h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f402942i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f402937d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f402938e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            int iE = iJ + gl5.a.e(3, this.f402939f);
            String str8 = this.f402940g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f402941h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f402942i;
            return str10 != null ? iE + gl5.a.j(6, str10) : iE;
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
        k66 k66Var = (k66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                k66Var.f402937d = aVar3.k(iIntValue);
                return 0;
            case 2:
                k66Var.f402938e = aVar3.k(iIntValue);
                return 0;
            case 3:
                k66Var.f402939f = aVar3.g(iIntValue);
                return 0;
            case 4:
                k66Var.f402940g = aVar3.k(iIntValue);
                return 0;
            case 5:
                k66Var.f402941h = aVar3.k(iIntValue);
                return 0;
            case 6:
                k66Var.f402942i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
