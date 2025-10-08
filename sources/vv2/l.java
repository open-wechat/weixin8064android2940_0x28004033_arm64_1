package vv2;

/* loaded from: classes8.dex */
public class l extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386567d;

    /* renamed from: e, reason: collision with root package name */
    public int f386568e;

    /* renamed from: f, reason: collision with root package name */
    public int f386569f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l)) {
            return false;
        }
        l lVar = (l) fVar;
        return oy0.f.a(Integer.valueOf(this.f386567d), Integer.valueOf(lVar.f386567d)) && oy0.f.a(Integer.valueOf(this.f386568e), Integer.valueOf(lVar.f386568e)) && oy0.f.a(Integer.valueOf(this.f386569f), Integer.valueOf(lVar.f386569f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386567d);
            aVar.e(2, this.f386568e);
            aVar.e(3, this.f386569f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f386567d) + 0 + gl5.a.e(2, this.f386568e) + gl5.a.e(3, this.f386569f);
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
        l lVar = (l) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lVar.f386567d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lVar.f386568e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        lVar.f386569f = aVar3.g(iIntValue);
        return 0;
    }
}
