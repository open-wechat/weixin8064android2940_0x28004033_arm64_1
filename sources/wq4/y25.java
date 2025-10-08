package wq4;

/* loaded from: classes8.dex */
public class y25 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414857d;

    /* renamed from: e, reason: collision with root package name */
    public int f414858e;

    /* renamed from: f, reason: collision with root package name */
    public int f414859f;

    /* renamed from: g, reason: collision with root package name */
    public int f414860g;

    /* renamed from: h, reason: collision with root package name */
    public String f414861h;

    /* renamed from: i, reason: collision with root package name */
    public int f414862i;

    /* renamed from: m, reason: collision with root package name */
    public String f414863m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y25)) {
            return false;
        }
        y25 y25Var = (y25) fVar;
        return oy0.f.a(Integer.valueOf(this.f414857d), Integer.valueOf(y25Var.f414857d)) && oy0.f.a(Integer.valueOf(this.f414858e), Integer.valueOf(y25Var.f414858e)) && oy0.f.a(Integer.valueOf(this.f414859f), Integer.valueOf(y25Var.f414859f)) && oy0.f.a(Integer.valueOf(this.f414860g), Integer.valueOf(y25Var.f414860g)) && oy0.f.a(this.f414861h, y25Var.f414861h) && oy0.f.a(Integer.valueOf(this.f414862i), Integer.valueOf(y25Var.f414862i)) && oy0.f.a(this.f414863m, y25Var.f414863m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414857d);
            aVar.e(2, this.f414858e);
            aVar.e(3, this.f414859f);
            aVar.e(4, this.f414860g);
            String str = this.f414861h;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f414862i);
            String str2 = this.f414863m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414857d) + 0 + gl5.a.e(2, this.f414858e) + gl5.a.e(3, this.f414859f) + gl5.a.e(4, this.f414860g);
            String str3 = this.f414861h;
            if (str3 != null) {
                iE += gl5.a.j(5, str3);
            }
            int iE2 = iE + gl5.a.e(6, this.f414862i);
            String str4 = this.f414863m;
            return str4 != null ? iE2 + gl5.a.j(7, str4) : iE2;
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
        y25 y25Var = (y25) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                y25Var.f414857d = aVar3.g(iIntValue);
                return 0;
            case 2:
                y25Var.f414858e = aVar3.g(iIntValue);
                return 0;
            case 3:
                y25Var.f414859f = aVar3.g(iIntValue);
                return 0;
            case 4:
                y25Var.f414860g = aVar3.g(iIntValue);
                return 0;
            case 5:
                y25Var.f414861h = aVar3.k(iIntValue);
                return 0;
            case 6:
                y25Var.f414862i = aVar3.g(iIntValue);
                return 0;
            case 7:
                y25Var.f414863m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
