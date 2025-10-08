package wq4;

/* loaded from: classes2.dex */
public class bd5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395464d;

    /* renamed from: e, reason: collision with root package name */
    public String f395465e;

    /* renamed from: f, reason: collision with root package name */
    public int f395466f;

    /* renamed from: g, reason: collision with root package name */
    public int f395467g;

    /* renamed from: h, reason: collision with root package name */
    public int f395468h;

    /* renamed from: i, reason: collision with root package name */
    public int f395469i;

    /* renamed from: m, reason: collision with root package name */
    public int f395470m;

    /* renamed from: n, reason: collision with root package name */
    public int f395471n;

    /* renamed from: o, reason: collision with root package name */
    public String f395472o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bd5)) {
            return false;
        }
        bd5 bd5Var = (bd5) fVar;
        return oy0.f.a(this.f395464d, bd5Var.f395464d) && oy0.f.a(this.f395465e, bd5Var.f395465e) && oy0.f.a(Integer.valueOf(this.f395466f), Integer.valueOf(bd5Var.f395466f)) && oy0.f.a(Integer.valueOf(this.f395467g), Integer.valueOf(bd5Var.f395467g)) && oy0.f.a(Integer.valueOf(this.f395468h), Integer.valueOf(bd5Var.f395468h)) && oy0.f.a(Integer.valueOf(this.f395469i), Integer.valueOf(bd5Var.f395469i)) && oy0.f.a(Integer.valueOf(this.f395470m), Integer.valueOf(bd5Var.f395470m)) && oy0.f.a(Integer.valueOf(this.f395471n), Integer.valueOf(bd5Var.f395471n)) && oy0.f.a(this.f395472o, bd5Var.f395472o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395464d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395465e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f395466f);
            aVar.e(4, this.f395467g);
            aVar.e(5, this.f395468h);
            aVar.e(6, this.f395469i);
            aVar.e(7, this.f395470m);
            aVar.e(8, this.f395471n);
            String str3 = this.f395472o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f395464d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f395465e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f395466f) + gl5.a.e(4, this.f395467g) + gl5.a.e(5, this.f395468h) + gl5.a.e(6, this.f395469i) + gl5.a.e(7, this.f395470m) + gl5.a.e(8, this.f395471n);
            String str6 = this.f395472o;
            return str6 != null ? iE + gl5.a.j(9, str6) : iE;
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
        bd5 bd5Var = (bd5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bd5Var.f395464d = aVar3.k(iIntValue);
                return 0;
            case 2:
                bd5Var.f395465e = aVar3.k(iIntValue);
                return 0;
            case 3:
                bd5Var.f395466f = aVar3.g(iIntValue);
                return 0;
            case 4:
                bd5Var.f395467g = aVar3.g(iIntValue);
                return 0;
            case 5:
                bd5Var.f395468h = aVar3.g(iIntValue);
                return 0;
            case 6:
                bd5Var.f395469i = aVar3.g(iIntValue);
                return 0;
            case 7:
                bd5Var.f395470m = aVar3.g(iIntValue);
                return 0;
            case 8:
                bd5Var.f395471n = aVar3.g(iIntValue);
                return 0;
            case 9:
                bd5Var.f395472o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
