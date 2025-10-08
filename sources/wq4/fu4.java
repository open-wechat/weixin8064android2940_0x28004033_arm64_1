package wq4;

/* loaded from: classes4.dex */
public class fu4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399384d;

    /* renamed from: e, reason: collision with root package name */
    public int f399385e;

    /* renamed from: f, reason: collision with root package name */
    public String f399386f;

    /* renamed from: g, reason: collision with root package name */
    public String f399387g;

    /* renamed from: h, reason: collision with root package name */
    public String f399388h;

    /* renamed from: i, reason: collision with root package name */
    public int f399389i;

    /* renamed from: m, reason: collision with root package name */
    public String f399390m;

    /* renamed from: n, reason: collision with root package name */
    public String f399391n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fu4)) {
            return false;
        }
        fu4 fu4Var = (fu4) fVar;
        return oy0.f.a(this.f399384d, fu4Var.f399384d) && oy0.f.a(Integer.valueOf(this.f399385e), Integer.valueOf(fu4Var.f399385e)) && oy0.f.a(this.f399386f, fu4Var.f399386f) && oy0.f.a(this.f399387g, fu4Var.f399387g) && oy0.f.a(this.f399388h, fu4Var.f399388h) && oy0.f.a(Integer.valueOf(this.f399389i), Integer.valueOf(fu4Var.f399389i)) && oy0.f.a(this.f399390m, fu4Var.f399390m) && oy0.f.a(this.f399391n, fu4Var.f399391n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399384d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f399385e);
            String str2 = this.f399386f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f399387g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f399388h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f399389i);
            String str5 = this.f399390m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f399391n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f399384d;
            int iJ = (str7 != null ? 0 + gl5.a.j(1, str7) : 0) + gl5.a.e(2, this.f399385e);
            String str8 = this.f399386f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f399387g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f399388h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            int iE = iJ + gl5.a.e(6, this.f399389i);
            String str11 = this.f399390m;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f399391n;
            return str12 != null ? iE + gl5.a.j(8, str12) : iE;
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
        fu4 fu4Var = (fu4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fu4Var.f399384d = aVar3.k(iIntValue);
                return 0;
            case 2:
                fu4Var.f399385e = aVar3.g(iIntValue);
                return 0;
            case 3:
                fu4Var.f399386f = aVar3.k(iIntValue);
                return 0;
            case 4:
                fu4Var.f399387g = aVar3.k(iIntValue);
                return 0;
            case 5:
                fu4Var.f399388h = aVar3.k(iIntValue);
                return 0;
            case 6:
                fu4Var.f399389i = aVar3.g(iIntValue);
                return 0;
            case 7:
                fu4Var.f399390m = aVar3.k(iIntValue);
                return 0;
            case 8:
                fu4Var.f399391n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
