package wq4;

/* loaded from: classes7.dex */
public class lx6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404499d;

    /* renamed from: e, reason: collision with root package name */
    public int f404500e;

    /* renamed from: f, reason: collision with root package name */
    public int f404501f;

    /* renamed from: g, reason: collision with root package name */
    public int f404502g;

    /* renamed from: h, reason: collision with root package name */
    public int f404503h;

    /* renamed from: i, reason: collision with root package name */
    public int f404504i;

    /* renamed from: m, reason: collision with root package name */
    public String f404505m;

    /* renamed from: n, reason: collision with root package name */
    public String f404506n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lx6)) {
            return false;
        }
        lx6 lx6Var = (lx6) fVar;
        return oy0.f.a(this.f404499d, lx6Var.f404499d) && oy0.f.a(Integer.valueOf(this.f404500e), Integer.valueOf(lx6Var.f404500e)) && oy0.f.a(Integer.valueOf(this.f404501f), Integer.valueOf(lx6Var.f404501f)) && oy0.f.a(Integer.valueOf(this.f404502g), Integer.valueOf(lx6Var.f404502g)) && oy0.f.a(Integer.valueOf(this.f404503h), Integer.valueOf(lx6Var.f404503h)) && oy0.f.a(Integer.valueOf(this.f404504i), Integer.valueOf(lx6Var.f404504i)) && oy0.f.a(this.f404505m, lx6Var.f404505m) && oy0.f.a(this.f404506n, lx6Var.f404506n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404499d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f404500e);
            aVar.e(3, this.f404501f);
            aVar.e(4, this.f404502g);
            aVar.e(5, this.f404503h);
            aVar.e(6, this.f404504i);
            String str2 = this.f404505m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f404506n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f404499d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f404500e) + gl5.a.e(3, this.f404501f) + gl5.a.e(4, this.f404502g) + gl5.a.e(5, this.f404503h) + gl5.a.e(6, this.f404504i);
            String str5 = this.f404505m;
            if (str5 != null) {
                iJ += gl5.a.j(7, str5);
            }
            String str6 = this.f404506n;
            return str6 != null ? iJ + gl5.a.j(8, str6) : iJ;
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
        lx6 lx6Var = (lx6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lx6Var.f404499d = aVar3.k(iIntValue);
                return 0;
            case 2:
                lx6Var.f404500e = aVar3.g(iIntValue);
                return 0;
            case 3:
                lx6Var.f404501f = aVar3.g(iIntValue);
                return 0;
            case 4:
                lx6Var.f404502g = aVar3.g(iIntValue);
                return 0;
            case 5:
                lx6Var.f404503h = aVar3.g(iIntValue);
                return 0;
            case 6:
                lx6Var.f404504i = aVar3.g(iIntValue);
                return 0;
            case 7:
                lx6Var.f404505m = aVar3.k(iIntValue);
                return 0;
            case 8:
                lx6Var.f404506n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
