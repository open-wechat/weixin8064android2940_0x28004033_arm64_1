package wq4;

/* loaded from: classes2.dex */
public class zp4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f416311d;

    /* renamed from: e, reason: collision with root package name */
    public int f416312e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zp4)) {
            return false;
        }
        zp4 zp4Var = (zp4) fVar;
        return oy0.f.a(Boolean.valueOf(this.f416311d), Boolean.valueOf(zp4Var.f416311d)) && oy0.f.a(Integer.valueOf(this.f416312e), Integer.valueOf(zp4Var.f416312e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f416311d);
            aVar.e(2, this.f416312e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f416311d) + 0 + gl5.a.e(2, this.f416312e);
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
        zp4 zp4Var = (zp4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zp4Var.f416311d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        zp4Var.f416312e = aVar3.g(iIntValue);
        return 0;
    }
}
