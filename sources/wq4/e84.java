package wq4;

/* loaded from: classes7.dex */
public class e84 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398025d;

    /* renamed from: e, reason: collision with root package name */
    public String f398026e;

    /* renamed from: f, reason: collision with root package name */
    public String f398027f;

    /* renamed from: g, reason: collision with root package name */
    public String f398028g;

    /* renamed from: h, reason: collision with root package name */
    public int f398029h;

    /* renamed from: i, reason: collision with root package name */
    public String f398030i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e84)) {
            return false;
        }
        e84 e84Var = (e84) fVar;
        return oy0.f.a(this.f398025d, e84Var.f398025d) && oy0.f.a(this.f398026e, e84Var.f398026e) && oy0.f.a(this.f398027f, e84Var.f398027f) && oy0.f.a(this.f398028g, e84Var.f398028g) && oy0.f.a(Integer.valueOf(this.f398029h), Integer.valueOf(e84Var.f398029h)) && oy0.f.a(this.f398030i, e84Var.f398030i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398025d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398026e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398027f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f398028g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f398029h);
            String str5 = this.f398030i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f398025d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f398026e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f398027f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f398028g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f398029h);
            String str10 = this.f398030i;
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
        e84 e84Var = (e84) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                e84Var.f398025d = aVar3.k(iIntValue);
                return 0;
            case 2:
                e84Var.f398026e = aVar3.k(iIntValue);
                return 0;
            case 3:
                e84Var.f398027f = aVar3.k(iIntValue);
                return 0;
            case 4:
                e84Var.f398028g = aVar3.k(iIntValue);
                return 0;
            case 5:
                e84Var.f398029h = aVar3.g(iIntValue);
                return 0;
            case 6:
                e84Var.f398030i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
