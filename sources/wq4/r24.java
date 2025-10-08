package wq4;

/* loaded from: classes10.dex */
public class r24 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408657d;

    /* renamed from: e, reason: collision with root package name */
    public int f408658e;

    /* renamed from: f, reason: collision with root package name */
    public String f408659f;

    /* renamed from: g, reason: collision with root package name */
    public String f408660g;

    /* renamed from: h, reason: collision with root package name */
    public String f408661h;

    /* renamed from: i, reason: collision with root package name */
    public int f408662i;

    /* renamed from: m, reason: collision with root package name */
    public String f408663m;

    /* renamed from: n, reason: collision with root package name */
    public int f408664n;

    /* renamed from: o, reason: collision with root package name */
    public String f408665o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r24)) {
            return false;
        }
        r24 r24Var = (r24) fVar;
        return oy0.f.a(this.f408657d, r24Var.f408657d) && oy0.f.a(Integer.valueOf(this.f408658e), Integer.valueOf(r24Var.f408658e)) && oy0.f.a(this.f408659f, r24Var.f408659f) && oy0.f.a(this.f408660g, r24Var.f408660g) && oy0.f.a(this.f408661h, r24Var.f408661h) && oy0.f.a(Integer.valueOf(this.f408662i), Integer.valueOf(r24Var.f408662i)) && oy0.f.a(this.f408663m, r24Var.f408663m) && oy0.f.a(Integer.valueOf(this.f408664n), Integer.valueOf(r24Var.f408664n)) && oy0.f.a(this.f408665o, r24Var.f408665o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408657d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f408658e);
            String str2 = this.f408659f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f408660g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f408661h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f408662i);
            String str5 = this.f408663m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f408664n);
            String str6 = this.f408665o;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f408657d;
            int iJ = (str7 != null ? 0 + gl5.a.j(1, str7) : 0) + gl5.a.e(2, this.f408658e);
            String str8 = this.f408659f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f408660g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f408661h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            int iE = iJ + gl5.a.e(6, this.f408662i);
            String str11 = this.f408663m;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            int iE2 = iE + gl5.a.e(8, this.f408664n);
            String str12 = this.f408665o;
            return str12 != null ? iE2 + gl5.a.j(15, str12) : iE2;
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
        r24 r24Var = (r24) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 15) {
            r24Var.f408665o = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                r24Var.f408657d = aVar3.k(iIntValue);
                return 0;
            case 2:
                r24Var.f408658e = aVar3.g(iIntValue);
                return 0;
            case 3:
                r24Var.f408659f = aVar3.k(iIntValue);
                return 0;
            case 4:
                r24Var.f408660g = aVar3.k(iIntValue);
                return 0;
            case 5:
                r24Var.f408661h = aVar3.k(iIntValue);
                return 0;
            case 6:
                r24Var.f408662i = aVar3.g(iIntValue);
                return 0;
            case 7:
                r24Var.f408663m = aVar3.k(iIntValue);
                return 0;
            case 8:
                r24Var.f408664n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
