package wq4;

/* loaded from: classes8.dex */
public class n65 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405437d;

    /* renamed from: e, reason: collision with root package name */
    public int f405438e;

    /* renamed from: f, reason: collision with root package name */
    public String f405439f;

    /* renamed from: g, reason: collision with root package name */
    public String f405440g;

    /* renamed from: h, reason: collision with root package name */
    public String f405441h;

    /* renamed from: i, reason: collision with root package name */
    public String f405442i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n65)) {
            return false;
        }
        n65 n65Var = (n65) fVar;
        return oy0.f.a(this.f405437d, n65Var.f405437d) && oy0.f.a(Integer.valueOf(this.f405438e), Integer.valueOf(n65Var.f405438e)) && oy0.f.a(this.f405439f, n65Var.f405439f) && oy0.f.a(this.f405440g, n65Var.f405440g) && oy0.f.a(this.f405441h, n65Var.f405441h) && oy0.f.a(this.f405442i, n65Var.f405442i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405437d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f405438e);
            String str2 = this.f405439f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f405440g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f405441h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f405442i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f405437d;
            int iJ = (str6 != null ? 0 + gl5.a.j(1, str6) : 0) + gl5.a.e(2, this.f405438e);
            String str7 = this.f405439f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f405440g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            String str9 = this.f405441h;
            if (str9 != null) {
                iJ += gl5.a.j(5, str9);
            }
            String str10 = this.f405442i;
            return str10 != null ? iJ + gl5.a.j(6, str10) : iJ;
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
        n65 n65Var = (n65) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                n65Var.f405437d = aVar3.k(iIntValue);
                return 0;
            case 2:
                n65Var.f405438e = aVar3.g(iIntValue);
                return 0;
            case 3:
                n65Var.f405439f = aVar3.k(iIntValue);
                return 0;
            case 4:
                n65Var.f405440g = aVar3.k(iIntValue);
                return 0;
            case 5:
                n65Var.f405441h = aVar3.k(iIntValue);
                return 0;
            case 6:
                n65Var.f405442i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
