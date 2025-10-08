package wq4;

/* loaded from: classes4.dex */
public class lw6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f404484d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f404485e;

    /* renamed from: f, reason: collision with root package name */
    public int f404486f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lw6)) {
            return false;
        }
        lw6 lw6Var = (lw6) fVar;
        return oy0.f.a(Long.valueOf(this.f404484d), Long.valueOf(lw6Var.f404484d)) && oy0.f.a(this.f404485e, lw6Var.f404485e) && oy0.f.a(Integer.valueOf(this.f404486f), Integer.valueOf(lw6Var.f404486f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f404484d);
            com.tencent.mm.protobuf.g gVar = this.f404485e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f404486f);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f404484d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f404485e;
            if (gVar2 != null) {
                iH += gl5.a.b(2, gVar2);
            }
            return iH + gl5.a.e(3, this.f404486f);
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
        lw6 lw6Var = (lw6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lw6Var.f404484d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lw6Var.f404485e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        lw6Var.f404486f = aVar3.g(iIntValue);
        return 0;
    }
}
