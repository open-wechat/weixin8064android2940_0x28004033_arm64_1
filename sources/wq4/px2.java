package wq4;

/* loaded from: classes7.dex */
public class px2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407736d;

    /* renamed from: e, reason: collision with root package name */
    public String f407737e;

    /* renamed from: f, reason: collision with root package name */
    public String f407738f;

    /* renamed from: g, reason: collision with root package name */
    public String f407739g;

    /* renamed from: h, reason: collision with root package name */
    public String f407740h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof px2)) {
            return false;
        }
        px2 px2Var = (px2) fVar;
        return oy0.f.a(this.f407736d, px2Var.f407736d) && oy0.f.a(this.f407737e, px2Var.f407737e) && oy0.f.a(this.f407738f, px2Var.f407738f) && oy0.f.a(this.f407739g, px2Var.f407739g) && oy0.f.a(this.f407740h, px2Var.f407740h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407736d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407737e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407738f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f407739g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f407740h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f407736d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f407737e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f407738f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f407739g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f407740h;
            return str10 != null ? iJ + gl5.a.j(5, str10) : iJ;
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
        px2 px2Var = (px2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            px2Var.f407736d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            px2Var.f407737e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            px2Var.f407738f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            px2Var.f407739g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        px2Var.f407740h = aVar3.k(iIntValue);
        return 0;
    }
}
