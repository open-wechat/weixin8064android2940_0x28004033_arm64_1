package ks1;

/* loaded from: classes2.dex */
public class m extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f293929d;

    /* renamed from: e, reason: collision with root package name */
    public long f293930e;

    /* renamed from: f, reason: collision with root package name */
    public long f293931f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m)) {
            return false;
        }
        m mVar = (m) fVar;
        return oy0.f.a(Long.valueOf(this.f293929d), Long.valueOf(mVar.f293929d)) && oy0.f.a(Long.valueOf(this.f293930e), Long.valueOf(mVar.f293930e)) && oy0.f.a(Long.valueOf(this.f293931f), Long.valueOf(mVar.f293931f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f293929d);
            aVar.h(2, this.f293930e);
            aVar.h(3, this.f293931f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f293929d) + 0 + gl5.a.h(2, this.f293930e) + gl5.a.h(3, this.f293931f);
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
        m mVar = (m) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mVar.f293929d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            mVar.f293930e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        mVar.f293931f = aVar3.i(iIntValue);
        return 0;
    }
}
