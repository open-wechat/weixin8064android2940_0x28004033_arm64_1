package wq4;

/* loaded from: classes7.dex */
public class o extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406162d;

    /* renamed from: e, reason: collision with root package name */
    public long f406163e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o)) {
            return false;
        }
        o oVar = (o) fVar;
        return oy0.f.a(this.f406162d, oVar.f406162d) && oy0.f.a(Long.valueOf(this.f406163e), Long.valueOf(oVar.f406163e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406162d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f406163e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f406162d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f406163e);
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
        o oVar = (o) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            oVar.f406162d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        oVar.f406163e = aVar3.i(iIntValue);
        return 0;
    }
}
