package wq4;

/* loaded from: classes10.dex */
public class lv2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f404422d;

    /* renamed from: e, reason: collision with root package name */
    public String f404423e;

    /* renamed from: f, reason: collision with root package name */
    public String f404424f;

    /* renamed from: g, reason: collision with root package name */
    public int f404425g;

    /* renamed from: h, reason: collision with root package name */
    public String f404426h;

    /* renamed from: i, reason: collision with root package name */
    public String f404427i;

    /* renamed from: m, reason: collision with root package name */
    public String f404428m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lv2)) {
            return false;
        }
        lv2 lv2Var = (lv2) fVar;
        return oy0.f.a(Long.valueOf(this.f404422d), Long.valueOf(lv2Var.f404422d)) && oy0.f.a(this.f404423e, lv2Var.f404423e) && oy0.f.a(this.f404424f, lv2Var.f404424f) && oy0.f.a(Integer.valueOf(this.f404425g), Integer.valueOf(lv2Var.f404425g)) && oy0.f.a(this.f404426h, lv2Var.f404426h) && oy0.f.a(this.f404427i, lv2Var.f404427i) && oy0.f.a(this.f404428m, lv2Var.f404428m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f404422d);
            String str = this.f404423e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f404424f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f404425g);
            String str3 = this.f404426h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f404427i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f404428m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f404422d) + 0;
            String str6 = this.f404423e;
            if (str6 != null) {
                iH += gl5.a.j(2, str6);
            }
            String str7 = this.f404424f;
            if (str7 != null) {
                iH += gl5.a.j(3, str7);
            }
            int iE = iH + gl5.a.e(4, this.f404425g);
            String str8 = this.f404426h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            String str9 = this.f404427i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f404428m;
            return str10 != null ? iE + gl5.a.j(7, str10) : iE;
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
        lv2 lv2Var = (lv2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lv2Var.f404422d = aVar3.i(iIntValue);
                return 0;
            case 2:
                lv2Var.f404423e = aVar3.k(iIntValue);
                return 0;
            case 3:
                lv2Var.f404424f = aVar3.k(iIntValue);
                return 0;
            case 4:
                lv2Var.f404425g = aVar3.g(iIntValue);
                return 0;
            case 5:
                lv2Var.f404426h = aVar3.k(iIntValue);
                return 0;
            case 6:
                lv2Var.f404427i = aVar3.k(iIntValue);
                return 0;
            case 7:
                lv2Var.f404428m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
