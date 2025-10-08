package wq4;

/* loaded from: classes2.dex */
public class ne6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405616d;

    /* renamed from: e, reason: collision with root package name */
    public String f405617e;

    /* renamed from: f, reason: collision with root package name */
    public String f405618f;

    /* renamed from: g, reason: collision with root package name */
    public String f405619g;

    /* renamed from: h, reason: collision with root package name */
    public String f405620h;

    /* renamed from: i, reason: collision with root package name */
    public String f405621i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ne6)) {
            return false;
        }
        ne6 ne6Var = (ne6) fVar;
        return oy0.f.a(this.f405616d, ne6Var.f405616d) && oy0.f.a(this.f405617e, ne6Var.f405617e) && oy0.f.a(this.f405618f, ne6Var.f405618f) && oy0.f.a(this.f405619g, ne6Var.f405619g) && oy0.f.a(this.f405620h, ne6Var.f405620h) && oy0.f.a(this.f405621i, ne6Var.f405621i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405616d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405617e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f405618f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f405619g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f405620h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f405621i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f405616d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f405617e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f405618f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f405619g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f405620h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f405621i;
            return str12 != null ? iJ + gl5.a.j(6, str12) : iJ;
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
        ne6 ne6Var = (ne6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ne6Var.f405616d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ne6Var.f405617e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ne6Var.f405618f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ne6Var.f405619g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ne6Var.f405620h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ne6Var.f405621i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
