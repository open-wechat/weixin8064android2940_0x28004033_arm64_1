package wq4;

/* loaded from: classes4.dex */
public class yu5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415543d;

    /* renamed from: e, reason: collision with root package name */
    public int f415544e;

    /* renamed from: f, reason: collision with root package name */
    public String f415545f;

    /* renamed from: g, reason: collision with root package name */
    public String f415546g;

    /* renamed from: h, reason: collision with root package name */
    public int f415547h;

    /* renamed from: i, reason: collision with root package name */
    public int f415548i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yu5)) {
            return false;
        }
        yu5 yu5Var = (yu5) fVar;
        return oy0.f.a(this.f415543d, yu5Var.f415543d) && oy0.f.a(Integer.valueOf(this.f415544e), Integer.valueOf(yu5Var.f415544e)) && oy0.f.a(this.f415545f, yu5Var.f415545f) && oy0.f.a(this.f415546g, yu5Var.f415546g) && oy0.f.a(Integer.valueOf(this.f415547h), Integer.valueOf(yu5Var.f415547h)) && oy0.f.a(Integer.valueOf(this.f415548i), Integer.valueOf(yu5Var.f415548i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415543d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f415544e);
            String str2 = this.f415545f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f415546g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f415547h);
            aVar.e(6, this.f415548i);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f415543d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f415544e);
            String str5 = this.f415545f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f415546g;
            if (str6 != null) {
                iJ += gl5.a.j(4, str6);
            }
            return iJ + gl5.a.e(5, this.f415547h) + gl5.a.e(6, this.f415548i);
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
        yu5 yu5Var = (yu5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                yu5Var.f415543d = aVar3.k(iIntValue);
                return 0;
            case 2:
                yu5Var.f415544e = aVar3.g(iIntValue);
                return 0;
            case 3:
                yu5Var.f415545f = aVar3.k(iIntValue);
                return 0;
            case 4:
                yu5Var.f415546g = aVar3.k(iIntValue);
                return 0;
            case 5:
                yu5Var.f415547h = aVar3.g(iIntValue);
                return 0;
            case 6:
                yu5Var.f415548i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
