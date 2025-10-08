package wq4;

/* loaded from: classes4.dex */
public class ky5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403604d;

    /* renamed from: e, reason: collision with root package name */
    public String f403605e;

    /* renamed from: f, reason: collision with root package name */
    public String f403606f;

    /* renamed from: g, reason: collision with root package name */
    public long f403607g;

    /* renamed from: h, reason: collision with root package name */
    public long f403608h;

    /* renamed from: i, reason: collision with root package name */
    public String f403609i;

    /* renamed from: m, reason: collision with root package name */
    public String f403610m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ky5)) {
            return false;
        }
        ky5 ky5Var = (ky5) fVar;
        return oy0.f.a(this.f403604d, ky5Var.f403604d) && oy0.f.a(this.f403605e, ky5Var.f403605e) && oy0.f.a(this.f403606f, ky5Var.f403606f) && oy0.f.a(Long.valueOf(this.f403607g), Long.valueOf(ky5Var.f403607g)) && oy0.f.a(Long.valueOf(this.f403608h), Long.valueOf(ky5Var.f403608h)) && oy0.f.a(this.f403609i, ky5Var.f403609i) && oy0.f.a(this.f403610m, ky5Var.f403610m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403604d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403605e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f403606f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.h(4, this.f403607g);
            aVar.h(5, this.f403608h);
            String str4 = this.f403609i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f403610m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f403604d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f403605e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f403606f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iH = iJ + gl5.a.h(4, this.f403607g) + gl5.a.h(5, this.f403608h);
            String str9 = this.f403609i;
            if (str9 != null) {
                iH += gl5.a.j(6, str9);
            }
            String str10 = this.f403610m;
            return str10 != null ? iH + gl5.a.j(7, str10) : iH;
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
        ky5 ky5Var = (ky5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ky5Var.f403604d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ky5Var.f403605e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ky5Var.f403606f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ky5Var.f403607g = aVar3.i(iIntValue);
                return 0;
            case 5:
                ky5Var.f403608h = aVar3.i(iIntValue);
                return 0;
            case 6:
                ky5Var.f403609i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ky5Var.f403610m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
