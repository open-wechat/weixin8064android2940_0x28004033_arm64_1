package wq4;

/* loaded from: classes9.dex */
public class ok4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406617d;

    /* renamed from: e, reason: collision with root package name */
    public int f406618e;

    /* renamed from: f, reason: collision with root package name */
    public int f406619f;

    /* renamed from: g, reason: collision with root package name */
    public int f406620g;

    /* renamed from: h, reason: collision with root package name */
    public int f406621h;

    /* renamed from: i, reason: collision with root package name */
    public int f406622i;

    /* renamed from: m, reason: collision with root package name */
    public int f406623m;

    /* renamed from: n, reason: collision with root package name */
    public int f406624n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ok4)) {
            return false;
        }
        ok4 ok4Var = (ok4) fVar;
        return oy0.f.a(Integer.valueOf(this.f406617d), Integer.valueOf(ok4Var.f406617d)) && oy0.f.a(Integer.valueOf(this.f406618e), Integer.valueOf(ok4Var.f406618e)) && oy0.f.a(Integer.valueOf(this.f406619f), Integer.valueOf(ok4Var.f406619f)) && oy0.f.a(Integer.valueOf(this.f406620g), Integer.valueOf(ok4Var.f406620g)) && oy0.f.a(Integer.valueOf(this.f406621h), Integer.valueOf(ok4Var.f406621h)) && oy0.f.a(Integer.valueOf(this.f406622i), Integer.valueOf(ok4Var.f406622i)) && oy0.f.a(Integer.valueOf(this.f406623m), Integer.valueOf(ok4Var.f406623m)) && oy0.f.a(Integer.valueOf(this.f406624n), Integer.valueOf(ok4Var.f406624n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406617d);
            aVar.e(2, this.f406618e);
            aVar.e(3, this.f406619f);
            aVar.e(4, this.f406620g);
            aVar.e(5, this.f406621h);
            aVar.e(6, this.f406622i);
            aVar.e(7, this.f406623m);
            aVar.e(8, this.f406624n);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f406617d) + 0 + gl5.a.e(2, this.f406618e) + gl5.a.e(3, this.f406619f) + gl5.a.e(4, this.f406620g) + gl5.a.e(5, this.f406621h) + gl5.a.e(6, this.f406622i) + gl5.a.e(7, this.f406623m) + gl5.a.e(8, this.f406624n);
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
        ok4 ok4Var = (ok4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ok4Var.f406617d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ok4Var.f406618e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ok4Var.f406619f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ok4Var.f406620g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ok4Var.f406621h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ok4Var.f406622i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ok4Var.f406623m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ok4Var.f406624n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
