package wq4;

/* loaded from: classes11.dex */
public class nl3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f405738d;

    /* renamed from: e */
    public int f405739e;

    /* renamed from: f */
    public long f405740f;

    /* renamed from: g */
    public int f405741g;

    /* renamed from: h */
    public long f405742h;

    /* renamed from: i */
    public int f405743i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nl3)) {
            return false;
        }
        nl3 nl3Var = (nl3) fVar;
        return oy0.f.a(Long.valueOf(this.f405738d), Long.valueOf(nl3Var.f405738d)) && oy0.f.a(Integer.valueOf(this.f405739e), Integer.valueOf(nl3Var.f405739e)) && oy0.f.a(Long.valueOf(this.f405740f), Long.valueOf(nl3Var.f405740f)) && oy0.f.a(Integer.valueOf(this.f405741g), Integer.valueOf(nl3Var.f405741g)) && oy0.f.a(Long.valueOf(this.f405742h), Long.valueOf(nl3Var.f405742h)) && oy0.f.a(Integer.valueOf(this.f405743i), Integer.valueOf(nl3Var.f405743i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f405738d);
            aVar.e(2, this.f405739e);
            aVar.h(3, this.f405740f);
            aVar.e(4, this.f405741g);
            aVar.h(5, this.f405742h);
            aVar.e(6, this.f405743i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f405738d) + 0 + gl5.a.e(2, this.f405739e) + gl5.a.h(3, this.f405740f) + gl5.a.e(4, this.f405741g) + gl5.a.h(5, this.f405742h) + gl5.a.e(6, this.f405743i);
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
        nl3 nl3Var = (nl3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nl3Var.f405738d = aVar3.i(iIntValue);
                return 0;
            case 2:
                nl3Var.f405739e = aVar3.g(iIntValue);
                return 0;
            case 3:
                nl3Var.f405740f = aVar3.i(iIntValue);
                return 0;
            case 4:
                nl3Var.f405741g = aVar3.g(iIntValue);
                return 0;
            case 5:
                nl3Var.f405742h = aVar3.i(iIntValue);
                return 0;
            case 6:
                nl3Var.f405743i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
