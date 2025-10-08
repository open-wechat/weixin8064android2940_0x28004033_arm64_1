package wq4;

/* loaded from: classes4.dex */
public class aw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f395136d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f395137e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aw)) {
            return false;
        }
        aw awVar = (aw) fVar;
        return oy0.f.a(Boolean.valueOf(this.f395136d), Boolean.valueOf(awVar.f395136d)) && oy0.f.a(Boolean.valueOf(this.f395137e), Boolean.valueOf(awVar.f395137e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f395136d);
            aVar.a(2, this.f395137e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f395136d) + 0 + gl5.a.a(2, this.f395137e);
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
        aw awVar = (aw) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            awVar.f395136d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        awVar.f395137e = aVar3.c(iIntValue);
        return 0;
    }
}
