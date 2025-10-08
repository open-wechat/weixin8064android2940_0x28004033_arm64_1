package wq4;

/* loaded from: classes8.dex */
public class p96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f407207d;

    /* renamed from: e */
    public String f407208e;

    /* renamed from: f */
    public String f407209f;

    /* renamed from: g */
    public int f407210g;

    /* renamed from: h */
    public String f407211h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p96)) {
            return false;
        }
        p96 p96Var = (p96) fVar;
        return oy0.f.a(this.f407207d, p96Var.f407207d) && oy0.f.a(this.f407208e, p96Var.f407208e) && oy0.f.a(this.f407209f, p96Var.f407209f) && oy0.f.a(Integer.valueOf(this.f407210g), Integer.valueOf(p96Var.f407210g)) && oy0.f.a(this.f407211h, p96Var.f407211h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407207d;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f407208e;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f407209f;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f407210g);
            String str4 = this.f407211h;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f407207d;
            int iJ = str5 != null ? 0 + gl5.a.j(4, str5) : 0;
            String str6 = this.f407208e;
            if (str6 != null) {
                iJ += gl5.a.j(5, str6);
            }
            String str7 = this.f407209f;
            if (str7 != null) {
                iJ += gl5.a.j(6, str7);
            }
            int iE = iJ + gl5.a.e(7, this.f407210g);
            String str8 = this.f407211h;
            return str8 != null ? iE + gl5.a.j(8, str8) : iE;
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
        p96 p96Var = (p96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 4:
                p96Var.f407207d = aVar3.k(iIntValue);
                return 0;
            case 5:
                p96Var.f407208e = aVar3.k(iIntValue);
                return 0;
            case 6:
                p96Var.f407209f = aVar3.k(iIntValue);
                return 0;
            case 7:
                p96Var.f407210g = aVar3.g(iIntValue);
                return 0;
            case 8:
                p96Var.f407211h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
