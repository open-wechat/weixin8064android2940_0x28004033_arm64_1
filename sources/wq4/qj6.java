package wq4;

/* loaded from: classes2.dex */
public class qj6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408332d;

    /* renamed from: e, reason: collision with root package name */
    public String f408333e;

    /* renamed from: f, reason: collision with root package name */
    public String f408334f;

    /* renamed from: g, reason: collision with root package name */
    public String f408335g;

    /* renamed from: h, reason: collision with root package name */
    public String f408336h;

    /* renamed from: i, reason: collision with root package name */
    public String f408337i;

    /* renamed from: m, reason: collision with root package name */
    public String f408338m;

    /* renamed from: n, reason: collision with root package name */
    public long f408339n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qj6)) {
            return false;
        }
        qj6 qj6Var = (qj6) fVar;
        return oy0.f.a(this.f408332d, qj6Var.f408332d) && oy0.f.a(this.f408333e, qj6Var.f408333e) && oy0.f.a(this.f408334f, qj6Var.f408334f) && oy0.f.a(this.f408335g, qj6Var.f408335g) && oy0.f.a(this.f408336h, qj6Var.f408336h) && oy0.f.a(this.f408337i, qj6Var.f408337i) && oy0.f.a(this.f408338m, qj6Var.f408338m) && oy0.f.a(Long.valueOf(this.f408339n), Long.valueOf(qj6Var.f408339n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408332d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408333e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f408334f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f408335g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f408336h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f408337i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f408338m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            aVar.h(8, this.f408339n);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f408332d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f408333e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f408334f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f408335g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f408336h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f408337i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            String str14 = this.f408338m;
            if (str14 != null) {
                iJ += gl5.a.j(7, str14);
            }
            return iJ + gl5.a.h(8, this.f408339n);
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
        qj6 qj6Var = (qj6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qj6Var.f408332d = aVar3.k(iIntValue);
                return 0;
            case 2:
                qj6Var.f408333e = aVar3.k(iIntValue);
                return 0;
            case 3:
                qj6Var.f408334f = aVar3.k(iIntValue);
                return 0;
            case 4:
                qj6Var.f408335g = aVar3.k(iIntValue);
                return 0;
            case 5:
                qj6Var.f408336h = aVar3.k(iIntValue);
                return 0;
            case 6:
                qj6Var.f408337i = aVar3.k(iIntValue);
                return 0;
            case 7:
                qj6Var.f408338m = aVar3.k(iIntValue);
                return 0;
            case 8:
                qj6Var.f408339n = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
