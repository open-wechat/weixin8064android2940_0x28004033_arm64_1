package wq4;

/* loaded from: classes8.dex */
public class d17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f396969d;

    /* renamed from: e */
    public int f396970e;

    /* renamed from: f */
    public String f396971f;

    /* renamed from: g */
    public String f396972g;

    /* renamed from: h */
    public String f396973h;

    /* renamed from: i */
    public String f396974i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d17)) {
            return false;
        }
        d17 d17Var = (d17) fVar;
        return oy0.f.a(Integer.valueOf(this.f396969d), Integer.valueOf(d17Var.f396969d)) && oy0.f.a(Integer.valueOf(this.f396970e), Integer.valueOf(d17Var.f396970e)) && oy0.f.a(this.f396971f, d17Var.f396971f) && oy0.f.a(this.f396972g, d17Var.f396972g) && oy0.f.a(this.f396973h, d17Var.f396973h) && oy0.f.a(this.f396974i, d17Var.f396974i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396969d);
            aVar.e(2, this.f396970e);
            String str = this.f396971f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f396972g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f396973h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f396974i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f396969d) + 0 + gl5.a.e(2, this.f396970e);
            String str5 = this.f396971f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f396972g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            String str7 = this.f396973h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f396974i;
            return str8 != null ? iE + gl5.a.j(6, str8) : iE;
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
        d17 d17Var = (d17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                d17Var.f396969d = aVar3.g(iIntValue);
                return 0;
            case 2:
                d17Var.f396970e = aVar3.g(iIntValue);
                return 0;
            case 3:
                d17Var.f396971f = aVar3.k(iIntValue);
                return 0;
            case 4:
                d17Var.f396972g = aVar3.k(iIntValue);
                return 0;
            case 5:
                d17Var.f396973h = aVar3.k(iIntValue);
                return 0;
            case 6:
                d17Var.f396974i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
