package wq4;

/* loaded from: classes12.dex */
public class xl0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414447d;

    /* renamed from: e, reason: collision with root package name */
    public int f414448e;

    /* renamed from: f, reason: collision with root package name */
    public int f414449f;

    /* renamed from: g, reason: collision with root package name */
    public String f414450g;

    /* renamed from: h, reason: collision with root package name */
    public int f414451h;

    /* renamed from: i, reason: collision with root package name */
    public String f414452i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xl0)) {
            return false;
        }
        xl0 xl0Var = (xl0) fVar;
        return oy0.f.a(Integer.valueOf(this.f414447d), Integer.valueOf(xl0Var.f414447d)) && oy0.f.a(Integer.valueOf(this.f414448e), Integer.valueOf(xl0Var.f414448e)) && oy0.f.a(Integer.valueOf(this.f414449f), Integer.valueOf(xl0Var.f414449f)) && oy0.f.a(this.f414450g, xl0Var.f414450g) && oy0.f.a(Integer.valueOf(this.f414451h), Integer.valueOf(xl0Var.f414451h)) && oy0.f.a(this.f414452i, xl0Var.f414452i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414447d);
            aVar.e(2, this.f414448e);
            aVar.e(3, this.f414449f);
            String str = this.f414450g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f414451h);
            String str2 = this.f414452i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414447d) + 0 + gl5.a.e(2, this.f414448e) + gl5.a.e(3, this.f414449f);
            String str3 = this.f414450g;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            int iE2 = iE + gl5.a.e(5, this.f414451h);
            String str4 = this.f414452i;
            return str4 != null ? iE2 + gl5.a.j(6, str4) : iE2;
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
        xl0 xl0Var = (xl0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xl0Var.f414447d = aVar3.g(iIntValue);
                return 0;
            case 2:
                xl0Var.f414448e = aVar3.g(iIntValue);
                return 0;
            case 3:
                xl0Var.f414449f = aVar3.g(iIntValue);
                return 0;
            case 4:
                xl0Var.f414450g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xl0Var.f414451h = aVar3.g(iIntValue);
                return 0;
            case 6:
                xl0Var.f414452i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
