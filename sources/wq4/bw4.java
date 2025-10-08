package wq4;

/* loaded from: classes8.dex */
public class bw4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395950d;

    /* renamed from: e, reason: collision with root package name */
    public String f395951e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f395952f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f395953g;

    /* renamed from: h, reason: collision with root package name */
    public String f395954h;

    /* renamed from: i, reason: collision with root package name */
    public String f395955i;

    /* renamed from: m, reason: collision with root package name */
    public String f395956m;

    /* renamed from: n, reason: collision with root package name */
    public String f395957n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bw4)) {
            return false;
        }
        bw4 bw4Var = (bw4) fVar;
        return oy0.f.a(this.f395950d, bw4Var.f395950d) && oy0.f.a(this.f395951e, bw4Var.f395951e) && oy0.f.a(Boolean.valueOf(this.f395952f), Boolean.valueOf(bw4Var.f395952f)) && oy0.f.a(Boolean.valueOf(this.f395953g), Boolean.valueOf(bw4Var.f395953g)) && oy0.f.a(this.f395954h, bw4Var.f395954h) && oy0.f.a(this.f395955i, bw4Var.f395955i) && oy0.f.a(this.f395956m, bw4Var.f395956m) && oy0.f.a(this.f395957n, bw4Var.f395957n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395950d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395951e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.a(3, this.f395952f);
            aVar.a(4, this.f395953g);
            String str3 = this.f395954h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f395955i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f395956m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f395957n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f395950d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f395951e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            int iA = iJ + gl5.a.a(3, this.f395952f) + gl5.a.a(4, this.f395953g);
            String str9 = this.f395954h;
            if (str9 != null) {
                iA += gl5.a.j(5, str9);
            }
            String str10 = this.f395955i;
            if (str10 != null) {
                iA += gl5.a.j(6, str10);
            }
            String str11 = this.f395956m;
            if (str11 != null) {
                iA += gl5.a.j(7, str11);
            }
            String str12 = this.f395957n;
            return str12 != null ? iA + gl5.a.j(8, str12) : iA;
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
        bw4 bw4Var = (bw4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bw4Var.f395950d = aVar3.k(iIntValue);
                return 0;
            case 2:
                bw4Var.f395951e = aVar3.k(iIntValue);
                return 0;
            case 3:
                bw4Var.f395952f = aVar3.c(iIntValue);
                return 0;
            case 4:
                bw4Var.f395953g = aVar3.c(iIntValue);
                return 0;
            case 5:
                bw4Var.f395954h = aVar3.k(iIntValue);
                return 0;
            case 6:
                bw4Var.f395955i = aVar3.k(iIntValue);
                return 0;
            case 7:
                bw4Var.f395956m = aVar3.k(iIntValue);
                return 0;
            case 8:
                bw4Var.f395957n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
