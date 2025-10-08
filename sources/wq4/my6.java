package wq4;

/* loaded from: classes7.dex */
public class my6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f405261d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f405262e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof my6)) {
            return false;
        }
        my6 my6Var = (my6) fVar;
        return oy0.f.a(Boolean.valueOf(this.f405261d), Boolean.valueOf(my6Var.f405261d)) && oy0.f.a(Boolean.valueOf(this.f405262e), Boolean.valueOf(my6Var.f405262e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f405261d);
            aVar.a(2, this.f405262e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f405261d) + 0 + gl5.a.a(2, this.f405262e);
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
        my6 my6Var = (my6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            my6Var.f405261d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        my6Var.f405262e = aVar3.c(iIntValue);
        return 0;
    }
}
