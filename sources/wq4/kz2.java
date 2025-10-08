package wq4;

/* loaded from: classes7.dex */
public class kz2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403620d;

    /* renamed from: e, reason: collision with root package name */
    public int f403621e;

    /* renamed from: f, reason: collision with root package name */
    public int f403622f;

    /* renamed from: g, reason: collision with root package name */
    public long f403623g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kz2)) {
            return false;
        }
        kz2 kz2Var = (kz2) fVar;
        return oy0.f.a(this.f403620d, kz2Var.f403620d) && oy0.f.a(Integer.valueOf(this.f403621e), Integer.valueOf(kz2Var.f403621e)) && oy0.f.a(Integer.valueOf(this.f403622f), Integer.valueOf(kz2Var.f403622f)) && oy0.f.a(Long.valueOf(this.f403623g), Long.valueOf(kz2Var.f403623g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403620d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f403621e);
            aVar.e(3, this.f403622f);
            aVar.h(99, this.f403623g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f403620d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f403621e) + gl5.a.e(3, this.f403622f) + gl5.a.h(99, this.f403623g);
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
        kz2 kz2Var = (kz2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kz2Var.f403620d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kz2Var.f403621e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            kz2Var.f403622f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 99) {
            return -1;
        }
        kz2Var.f403623g = aVar3.i(iIntValue);
        return 0;
    }
}
