package wq4;

/* loaded from: classes2.dex */
public class g16 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399562d;

    /* renamed from: e, reason: collision with root package name */
    public int f399563e;

    /* renamed from: f, reason: collision with root package name */
    public int f399564f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g16)) {
            return false;
        }
        g16 g16Var = (g16) fVar;
        return oy0.f.a(Integer.valueOf(this.f399562d), Integer.valueOf(g16Var.f399562d)) && oy0.f.a(Integer.valueOf(this.f399563e), Integer.valueOf(g16Var.f399563e)) && oy0.f.a(Integer.valueOf(this.f399564f), Integer.valueOf(g16Var.f399564f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399562d);
            aVar.e(2, this.f399563e);
            aVar.e(3, this.f399564f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f399562d) + 0 + gl5.a.e(2, this.f399563e) + gl5.a.e(3, this.f399564f);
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
        g16 g16Var = (g16) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            g16Var.f399562d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            g16Var.f399563e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        g16Var.f399564f = aVar3.g(iIntValue);
        return 0;
    }
}
