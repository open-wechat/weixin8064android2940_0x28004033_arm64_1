package wq4;

/* loaded from: classes3.dex */
public class gj0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399961d;

    /* renamed from: e, reason: collision with root package name */
    public int f399962e;

    /* renamed from: f, reason: collision with root package name */
    public int f399963f;

    /* renamed from: g, reason: collision with root package name */
    public int f399964g;

    /* renamed from: h, reason: collision with root package name */
    public int f399965h;

    /* renamed from: i, reason: collision with root package name */
    public int f399966i;

    /* renamed from: m, reason: collision with root package name */
    public int f399967m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gj0)) {
            return false;
        }
        gj0 gj0Var = (gj0) fVar;
        return oy0.f.a(this.f399961d, gj0Var.f399961d) && oy0.f.a(Integer.valueOf(this.f399962e), Integer.valueOf(gj0Var.f399962e)) && oy0.f.a(Integer.valueOf(this.f399963f), Integer.valueOf(gj0Var.f399963f)) && oy0.f.a(Integer.valueOf(this.f399964g), Integer.valueOf(gj0Var.f399964g)) && oy0.f.a(Integer.valueOf(this.f399965h), Integer.valueOf(gj0Var.f399965h)) && oy0.f.a(Integer.valueOf(this.f399966i), Integer.valueOf(gj0Var.f399966i)) && oy0.f.a(Integer.valueOf(this.f399967m), Integer.valueOf(gj0Var.f399967m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399961d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f399962e);
            aVar.e(3, this.f399963f);
            aVar.e(4, this.f399964g);
            aVar.e(5, this.f399965h);
            aVar.e(6, this.f399966i);
            aVar.e(7, this.f399967m);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f399961d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f399962e) + gl5.a.e(3, this.f399963f) + gl5.a.e(4, this.f399964g) + gl5.a.e(5, this.f399965h) + gl5.a.e(6, this.f399966i) + gl5.a.e(7, this.f399967m);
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
        gj0 gj0Var = (gj0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gj0Var.f399961d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gj0Var.f399962e = aVar3.g(iIntValue);
                return 0;
            case 3:
                gj0Var.f399963f = aVar3.g(iIntValue);
                return 0;
            case 4:
                gj0Var.f399964g = aVar3.g(iIntValue);
                return 0;
            case 5:
                gj0Var.f399965h = aVar3.g(iIntValue);
                return 0;
            case 6:
                gj0Var.f399966i = aVar3.g(iIntValue);
                return 0;
            case 7:
                gj0Var.f399967m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
