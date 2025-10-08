package wq4;

/* loaded from: classes4.dex */
public class n17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public boolean f405317d;

    /* renamed from: e */
    public int f405318e;

    /* renamed from: f */
    public double f405319f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n17)) {
            return false;
        }
        n17 n17Var = (n17) fVar;
        return oy0.f.a(Boolean.valueOf(this.f405317d), Boolean.valueOf(n17Var.f405317d)) && oy0.f.a(Integer.valueOf(this.f405318e), Integer.valueOf(n17Var.f405318e)) && oy0.f.a(Double.valueOf(this.f405319f), Double.valueOf(n17Var.f405319f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f405317d);
            aVar.e(2, this.f405318e);
            aVar.c(3, this.f405319f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f405317d) + 0 + gl5.a.e(2, this.f405318e) + gl5.a.c(3, this.f405319f);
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
        n17 n17Var = (n17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            n17Var.f405317d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            n17Var.f405318e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        n17Var.f405319f = aVar3.e(iIntValue);
        return 0;
    }
}
