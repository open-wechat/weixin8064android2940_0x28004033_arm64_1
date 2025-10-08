package js1;

/* loaded from: classes2.dex */
public class t extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f283882d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f283883e;

    /* renamed from: f, reason: collision with root package name */
    public long f283884f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t)) {
            return false;
        }
        t tVar = (t) fVar;
        return oy0.f.a(Integer.valueOf(this.f283882d), Integer.valueOf(tVar.f283882d)) && oy0.f.a(Boolean.valueOf(this.f283883e), Boolean.valueOf(tVar.f283883e)) && oy0.f.a(Long.valueOf(this.f283884f), Long.valueOf(tVar.f283884f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f283882d);
            aVar.a(2, this.f283883e);
            aVar.h(3, this.f283884f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f283882d) + 0 + gl5.a.a(2, this.f283883e) + gl5.a.h(3, this.f283884f);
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
        t tVar = (t) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            tVar.f283882d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            tVar.f283883e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        tVar.f283884f = aVar3.i(iIntValue);
        return 0;
    }
}
