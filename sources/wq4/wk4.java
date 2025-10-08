package wq4;

/* loaded from: classes8.dex */
public class wk4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413513d;

    /* renamed from: e, reason: collision with root package name */
    public long f413514e;

    /* renamed from: f, reason: collision with root package name */
    public int f413515f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wk4)) {
            return false;
        }
        wk4 wk4Var = (wk4) fVar;
        return oy0.f.a(Integer.valueOf(this.f413513d), Integer.valueOf(wk4Var.f413513d)) && oy0.f.a(Long.valueOf(this.f413514e), Long.valueOf(wk4Var.f413514e)) && oy0.f.a(Integer.valueOf(this.f413515f), Integer.valueOf(wk4Var.f413515f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413513d);
            aVar.h(2, this.f413514e);
            aVar.e(3, this.f413515f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f413513d) + 0 + gl5.a.h(2, this.f413514e) + gl5.a.e(3, this.f413515f);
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
        wk4 wk4Var = (wk4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wk4Var.f413513d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            wk4Var.f413514e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        wk4Var.f413515f = aVar3.g(iIntValue);
        return 0;
    }
}
