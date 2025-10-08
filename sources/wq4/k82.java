package wq4;

/* loaded from: classes8.dex */
public class k82 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402963d;

    /* renamed from: e, reason: collision with root package name */
    public String f402964e;

    /* renamed from: f, reason: collision with root package name */
    public String f402965f;

    /* renamed from: g, reason: collision with root package name */
    public int f402966g;

    /* renamed from: h, reason: collision with root package name */
    public long f402967h;

    /* renamed from: i, reason: collision with root package name */
    public long f402968i;

    /* renamed from: m, reason: collision with root package name */
    public int f402969m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k82)) {
            return false;
        }
        k82 k82Var = (k82) fVar;
        return oy0.f.a(this.f402963d, k82Var.f402963d) && oy0.f.a(this.f402964e, k82Var.f402964e) && oy0.f.a(this.f402965f, k82Var.f402965f) && oy0.f.a(Integer.valueOf(this.f402966g), Integer.valueOf(k82Var.f402966g)) && oy0.f.a(Long.valueOf(this.f402967h), Long.valueOf(k82Var.f402967h)) && oy0.f.a(Long.valueOf(this.f402968i), Long.valueOf(k82Var.f402968i)) && oy0.f.a(Integer.valueOf(this.f402969m), Integer.valueOf(k82Var.f402969m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402963d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402964e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f402965f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f402966g);
            aVar.h(5, this.f402967h);
            aVar.h(6, this.f402968i);
            aVar.e(7, this.f402969m);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f402963d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f402964e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f402965f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.e(4, this.f402966g) + gl5.a.h(5, this.f402967h) + gl5.a.h(6, this.f402968i) + gl5.a.e(7, this.f402969m);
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
        k82 k82Var = (k82) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                k82Var.f402963d = aVar3.k(iIntValue);
                return 0;
            case 2:
                k82Var.f402964e = aVar3.k(iIntValue);
                return 0;
            case 3:
                k82Var.f402965f = aVar3.k(iIntValue);
                return 0;
            case 4:
                k82Var.f402966g = aVar3.g(iIntValue);
                return 0;
            case 5:
                k82Var.f402967h = aVar3.i(iIntValue);
                return 0;
            case 6:
                k82Var.f402968i = aVar3.i(iIntValue);
                return 0;
            case 7:
                k82Var.f402969m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
