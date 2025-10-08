package wq4;

/* loaded from: classes10.dex */
public class qv2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408519d;

    /* renamed from: e, reason: collision with root package name */
    public int f408520e;

    /* renamed from: f, reason: collision with root package name */
    public String f408521f;

    /* renamed from: g, reason: collision with root package name */
    public int f408522g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f408523h;

    /* renamed from: i, reason: collision with root package name */
    public int f408524i;

    /* renamed from: m, reason: collision with root package name */
    public int f408525m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qv2)) {
            return false;
        }
        qv2 qv2Var = (qv2) fVar;
        return oy0.f.a(this.f408519d, qv2Var.f408519d) && oy0.f.a(Integer.valueOf(this.f408520e), Integer.valueOf(qv2Var.f408520e)) && oy0.f.a(this.f408521f, qv2Var.f408521f) && oy0.f.a(Integer.valueOf(this.f408522g), Integer.valueOf(qv2Var.f408522g)) && oy0.f.a(this.f408523h, qv2Var.f408523h) && oy0.f.a(Integer.valueOf(this.f408524i), Integer.valueOf(qv2Var.f408524i)) && oy0.f.a(Integer.valueOf(this.f408525m), Integer.valueOf(qv2Var.f408525m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408519d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f408520e);
            String str2 = this.f408521f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f408522g);
            String str3 = this.f408523h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f408524i);
            aVar.e(7, this.f408525m);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f408519d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f408520e);
            String str5 = this.f408521f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            int iE = iJ + gl5.a.e(4, this.f408522g);
            String str6 = this.f408523h;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            return iE + gl5.a.e(6, this.f408524i) + gl5.a.e(7, this.f408525m);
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
        qv2 qv2Var = (qv2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qv2Var.f408519d = aVar3.k(iIntValue);
                return 0;
            case 2:
                qv2Var.f408520e = aVar3.g(iIntValue);
                return 0;
            case 3:
                qv2Var.f408521f = aVar3.k(iIntValue);
                return 0;
            case 4:
                qv2Var.f408522g = aVar3.g(iIntValue);
                return 0;
            case 5:
                qv2Var.f408523h = aVar3.k(iIntValue);
                return 0;
            case 6:
                qv2Var.f408524i = aVar3.g(iIntValue);
                return 0;
            case 7:
                qv2Var.f408525m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
