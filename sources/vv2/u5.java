package vv2;

/* loaded from: classes8.dex */
public class u5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386824d;

    /* renamed from: e, reason: collision with root package name */
    public String f386825e;

    /* renamed from: f, reason: collision with root package name */
    public int f386826f;

    /* renamed from: g, reason: collision with root package name */
    public String f386827g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u5)) {
            return false;
        }
        u5 u5Var = (u5) fVar;
        return oy0.f.a(this.f386824d, u5Var.f386824d) && oy0.f.a(this.f386825e, u5Var.f386825e) && oy0.f.a(Integer.valueOf(this.f386826f), Integer.valueOf(u5Var.f386826f)) && oy0.f.a(this.f386827g, u5Var.f386827g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386824d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386825e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f386826f);
            String str3 = this.f386827g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f386824d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f386825e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f386826f);
            String str6 = this.f386827g;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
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
        u5 u5Var = (u5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            u5Var.f386824d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            u5Var.f386825e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            u5Var.f386826f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        u5Var.f386827g = aVar3.k(iIntValue);
        return 0;
    }
}
