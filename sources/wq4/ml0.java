package wq4;

/* loaded from: classes8.dex */
public class ml0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404996d;

    /* renamed from: e, reason: collision with root package name */
    public int f404997e;

    /* renamed from: f, reason: collision with root package name */
    public String f404998f;

    /* renamed from: g, reason: collision with root package name */
    public int f404999g;

    /* renamed from: h, reason: collision with root package name */
    public int f405000h;

    /* renamed from: i, reason: collision with root package name */
    public int f405001i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ml0)) {
            return false;
        }
        ml0 ml0Var = (ml0) fVar;
        return oy0.f.a(Integer.valueOf(this.f404996d), Integer.valueOf(ml0Var.f404996d)) && oy0.f.a(Integer.valueOf(this.f404997e), Integer.valueOf(ml0Var.f404997e)) && oy0.f.a(this.f404998f, ml0Var.f404998f) && oy0.f.a(Integer.valueOf(this.f404999g), Integer.valueOf(ml0Var.f404999g)) && oy0.f.a(Integer.valueOf(this.f405000h), Integer.valueOf(ml0Var.f405000h)) && oy0.f.a(Integer.valueOf(this.f405001i), Integer.valueOf(ml0Var.f405001i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404996d);
            aVar.e(2, this.f404997e);
            String str = this.f404998f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f404999g);
            aVar.e(5, this.f405000h);
            aVar.e(6, this.f405001i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404996d) + 0 + gl5.a.e(2, this.f404997e);
            String str2 = this.f404998f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            return iE + gl5.a.e(4, this.f404999g) + gl5.a.e(5, this.f405000h) + gl5.a.e(6, this.f405001i);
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
        ml0 ml0Var = (ml0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ml0Var.f404996d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ml0Var.f404997e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ml0Var.f404998f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ml0Var.f404999g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ml0Var.f405000h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ml0Var.f405001i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
