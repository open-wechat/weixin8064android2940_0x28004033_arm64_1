package wq4;

/* loaded from: classes4.dex */
public class ap3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394980d;

    /* renamed from: e, reason: collision with root package name */
    public String f394981e;

    /* renamed from: f, reason: collision with root package name */
    public String f394982f;

    /* renamed from: g, reason: collision with root package name */
    public long f394983g;

    /* renamed from: h, reason: collision with root package name */
    public int f394984h;

    /* renamed from: i, reason: collision with root package name */
    public int f394985i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ap3)) {
            return false;
        }
        ap3 ap3Var = (ap3) fVar;
        return oy0.f.a(this.f394980d, ap3Var.f394980d) && oy0.f.a(this.f394981e, ap3Var.f394981e) && oy0.f.a(this.f394982f, ap3Var.f394982f) && oy0.f.a(Long.valueOf(this.f394983g), Long.valueOf(ap3Var.f394983g)) && oy0.f.a(Integer.valueOf(this.f394984h), Integer.valueOf(ap3Var.f394984h)) && oy0.f.a(Integer.valueOf(this.f394985i), Integer.valueOf(ap3Var.f394985i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394980d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f394981e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f394982f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.h(4, this.f394983g);
            aVar.e(5, this.f394984h);
            aVar.e(6, this.f394985i);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f394980d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f394981e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f394982f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.h(4, this.f394983g) + gl5.a.e(5, this.f394984h) + gl5.a.e(6, this.f394985i);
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
        ap3 ap3Var = (ap3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ap3Var.f394980d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ap3Var.f394981e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ap3Var.f394982f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ap3Var.f394983g = aVar3.i(iIntValue);
                return 0;
            case 5:
                ap3Var.f394984h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ap3Var.f394985i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
