package wq4;

/* loaded from: classes8.dex */
public class qs extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408479d;

    /* renamed from: e, reason: collision with root package name */
    public long f408480e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qs)) {
            return false;
        }
        qs qsVar = (qs) fVar;
        return oy0.f.a(this.f408479d, qsVar.f408479d) && oy0.f.a(Long.valueOf(this.f408480e), Long.valueOf(qsVar.f408480e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408479d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f408480e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f408479d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f408480e);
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
        qs qsVar = (qs) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            qsVar.f408479d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        qsVar.f408480e = aVar3.i(iIntValue);
        return 0;
    }
}
