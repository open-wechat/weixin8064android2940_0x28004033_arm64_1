package wq4;

/* loaded from: classes8.dex */
public class gu4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400301d;

    /* renamed from: e, reason: collision with root package name */
    public String f400302e;

    /* renamed from: f, reason: collision with root package name */
    public double f400303f;

    /* renamed from: g, reason: collision with root package name */
    public double f400304g;

    /* renamed from: h, reason: collision with root package name */
    public long f400305h;

    /* renamed from: i, reason: collision with root package name */
    public String f400306i;

    /* renamed from: m, reason: collision with root package name */
    public String f400307m;

    /* renamed from: n, reason: collision with root package name */
    public String f400308n;

    /* renamed from: o, reason: collision with root package name */
    public String f400309o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gu4)) {
            return false;
        }
        gu4 gu4Var = (gu4) fVar;
        return oy0.f.a(this.f400301d, gu4Var.f400301d) && oy0.f.a(this.f400302e, gu4Var.f400302e) && oy0.f.a(Double.valueOf(this.f400303f), Double.valueOf(gu4Var.f400303f)) && oy0.f.a(Double.valueOf(this.f400304g), Double.valueOf(gu4Var.f400304g)) && oy0.f.a(Long.valueOf(this.f400305h), Long.valueOf(gu4Var.f400305h)) && oy0.f.a(this.f400306i, gu4Var.f400306i) && oy0.f.a(this.f400307m, gu4Var.f400307m) && oy0.f.a(this.f400308n, gu4Var.f400308n) && oy0.f.a(this.f400309o, gu4Var.f400309o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400301d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400302e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.c(3, this.f400303f);
            aVar.c(4, this.f400304g);
            aVar.h(5, this.f400305h);
            String str3 = this.f400306i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f400307m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f400308n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f400309o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f400301d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f400302e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            int iC = iJ + gl5.a.c(3, this.f400303f) + gl5.a.c(4, this.f400304g) + gl5.a.h(5, this.f400305h);
            String str9 = this.f400306i;
            if (str9 != null) {
                iC += gl5.a.j(6, str9);
            }
            String str10 = this.f400307m;
            if (str10 != null) {
                iC += gl5.a.j(7, str10);
            }
            String str11 = this.f400308n;
            if (str11 != null) {
                iC += gl5.a.j(8, str11);
            }
            String str12 = this.f400309o;
            return str12 != null ? iC + gl5.a.j(9, str12) : iC;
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
        gu4 gu4Var = (gu4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gu4Var.f400301d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gu4Var.f400302e = aVar3.k(iIntValue);
                return 0;
            case 3:
                gu4Var.f400303f = aVar3.e(iIntValue);
                return 0;
            case 4:
                gu4Var.f400304g = aVar3.e(iIntValue);
                return 0;
            case 5:
                gu4Var.f400305h = aVar3.i(iIntValue);
                return 0;
            case 6:
                gu4Var.f400306i = aVar3.k(iIntValue);
                return 0;
            case 7:
                gu4Var.f400307m = aVar3.k(iIntValue);
                return 0;
            case 8:
                gu4Var.f400308n = aVar3.k(iIntValue);
                return 0;
            case 9:
                gu4Var.f400309o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
