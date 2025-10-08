package wq4;

/* loaded from: classes10.dex */
public class a0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f394327d;

    /* renamed from: e */
    public long f394328e;

    /* renamed from: f */
    public long f394329f;

    /* renamed from: g */
    public int f394330g;

    /* renamed from: h */
    public String f394331h;

    /* renamed from: i */
    public String f394332i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) fVar;
        return oy0.f.a(this.f394327d, a0Var.f394327d) && oy0.f.a(Long.valueOf(this.f394328e), Long.valueOf(a0Var.f394328e)) && oy0.f.a(Long.valueOf(this.f394329f), Long.valueOf(a0Var.f394329f)) && oy0.f.a(Integer.valueOf(this.f394330g), Integer.valueOf(a0Var.f394330g)) && oy0.f.a(this.f394331h, a0Var.f394331h) && oy0.f.a(this.f394332i, a0Var.f394332i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394327d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f394328e);
            aVar.h(3, this.f394329f);
            aVar.e(4, this.f394330g);
            String str2 = this.f394331h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f394332i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f394327d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.h(2, this.f394328e) + gl5.a.h(3, this.f394329f) + gl5.a.e(4, this.f394330g);
            String str5 = this.f394331h;
            if (str5 != null) {
                iJ += gl5.a.j(5, str5);
            }
            String str6 = this.f394332i;
            return str6 != null ? iJ + gl5.a.j(6, str6) : iJ;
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
        a0 a0Var = (a0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                a0Var.f394327d = aVar3.k(iIntValue);
                return 0;
            case 2:
                a0Var.f394328e = aVar3.i(iIntValue);
                return 0;
            case 3:
                a0Var.f394329f = aVar3.i(iIntValue);
                return 0;
            case 4:
                a0Var.f394330g = aVar3.g(iIntValue);
                return 0;
            case 5:
                a0Var.f394331h = aVar3.k(iIntValue);
                return 0;
            case 6:
                a0Var.f394332i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
