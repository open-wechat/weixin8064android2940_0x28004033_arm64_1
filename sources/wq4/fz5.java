package wq4;

/* loaded from: classes3.dex */
public class fz5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399530d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399531e;

    /* renamed from: f, reason: collision with root package name */
    public int f399532f;

    /* renamed from: g, reason: collision with root package name */
    public long f399533g;

    /* renamed from: h, reason: collision with root package name */
    public String f399534h;

    /* renamed from: i, reason: collision with root package name */
    public String f399535i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fz5)) {
            return false;
        }
        fz5 fz5Var = (fz5) fVar;
        return oy0.f.a(Integer.valueOf(this.f399530d), Integer.valueOf(fz5Var.f399530d)) && oy0.f.a(this.f399531e, fz5Var.f399531e) && oy0.f.a(Integer.valueOf(this.f399532f), Integer.valueOf(fz5Var.f399532f)) && oy0.f.a(Long.valueOf(this.f399533g), Long.valueOf(fz5Var.f399533g)) && oy0.f.a(this.f399534h, fz5Var.f399534h) && oy0.f.a(this.f399535i, fz5Var.f399535i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399530d);
            com.tencent.mm.protobuf.g gVar = this.f399531e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f399532f);
            aVar.h(4, this.f399533g);
            String str = this.f399534h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f399535i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399530d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f399531e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            int iE2 = iE + gl5.a.e(3, this.f399532f) + gl5.a.h(4, this.f399533g);
            String str3 = this.f399534h;
            if (str3 != null) {
                iE2 += gl5.a.j(5, str3);
            }
            String str4 = this.f399535i;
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
        fz5 fz5Var = (fz5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fz5Var.f399530d = aVar3.g(iIntValue);
                return 0;
            case 2:
                fz5Var.f399531e = aVar3.d(iIntValue);
                return 0;
            case 3:
                fz5Var.f399532f = aVar3.g(iIntValue);
                return 0;
            case 4:
                fz5Var.f399533g = aVar3.i(iIntValue);
                return 0;
            case 5:
                fz5Var.f399534h = aVar3.k(iIntValue);
                return 0;
            case 6:
                fz5Var.f399535i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
