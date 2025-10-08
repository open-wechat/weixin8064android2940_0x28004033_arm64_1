package wq4;

/* loaded from: classes8.dex */
public class g44 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399610d;

    /* renamed from: e, reason: collision with root package name */
    public String f399611e;

    /* renamed from: f, reason: collision with root package name */
    public int f399612f;

    /* renamed from: g, reason: collision with root package name */
    public int f399613g;

    /* renamed from: h, reason: collision with root package name */
    public int f399614h;

    /* renamed from: i, reason: collision with root package name */
    public int f399615i;

    /* renamed from: m, reason: collision with root package name */
    public int f399616m;

    /* renamed from: n, reason: collision with root package name */
    public String f399617n;

    /* renamed from: o, reason: collision with root package name */
    public int f399618o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g44)) {
            return false;
        }
        g44 g44Var = (g44) fVar;
        return oy0.f.a(this.f399610d, g44Var.f399610d) && oy0.f.a(this.f399611e, g44Var.f399611e) && oy0.f.a(Integer.valueOf(this.f399612f), Integer.valueOf(g44Var.f399612f)) && oy0.f.a(Integer.valueOf(this.f399613g), Integer.valueOf(g44Var.f399613g)) && oy0.f.a(Integer.valueOf(this.f399614h), Integer.valueOf(g44Var.f399614h)) && oy0.f.a(Integer.valueOf(this.f399615i), Integer.valueOf(g44Var.f399615i)) && oy0.f.a(Integer.valueOf(this.f399616m), Integer.valueOf(g44Var.f399616m)) && oy0.f.a(this.f399617n, g44Var.f399617n) && oy0.f.a(Integer.valueOf(this.f399618o), Integer.valueOf(g44Var.f399618o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399610d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f399611e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f399612f);
            aVar.e(4, this.f399613g);
            aVar.e(5, this.f399614h);
            aVar.e(6, this.f399615i);
            aVar.e(7, this.f399616m);
            String str3 = this.f399617n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.e(9, this.f399618o);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f399610d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f399611e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f399612f) + gl5.a.e(4, this.f399613g) + gl5.a.e(5, this.f399614h) + gl5.a.e(6, this.f399615i) + gl5.a.e(7, this.f399616m);
            String str6 = this.f399617n;
            if (str6 != null) {
                iE += gl5.a.j(8, str6);
            }
            return iE + gl5.a.e(9, this.f399618o);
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
        g44 g44Var = (g44) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                g44Var.f399610d = aVar3.k(iIntValue);
                return 0;
            case 2:
                g44Var.f399611e = aVar3.k(iIntValue);
                return 0;
            case 3:
                g44Var.f399612f = aVar3.g(iIntValue);
                return 0;
            case 4:
                g44Var.f399613g = aVar3.g(iIntValue);
                return 0;
            case 5:
                g44Var.f399614h = aVar3.g(iIntValue);
                return 0;
            case 6:
                g44Var.f399615i = aVar3.g(iIntValue);
                return 0;
            case 7:
                g44Var.f399616m = aVar3.g(iIntValue);
                return 0;
            case 8:
                g44Var.f399617n = aVar3.k(iIntValue);
                return 0;
            case 9:
                g44Var.f399618o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
