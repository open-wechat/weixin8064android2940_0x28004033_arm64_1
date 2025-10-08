package vv2;

/* loaded from: classes8.dex */
public class y extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386893d;

    /* renamed from: e, reason: collision with root package name */
    public int f386894e;

    /* renamed from: f, reason: collision with root package name */
    public int f386895f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y)) {
            return false;
        }
        y yVar = (y) fVar;
        return oy0.f.a(Integer.valueOf(this.f386893d), Integer.valueOf(yVar.f386893d)) && oy0.f.a(Integer.valueOf(this.f386894e), Integer.valueOf(yVar.f386894e)) && oy0.f.a(Integer.valueOf(this.f386895f), Integer.valueOf(yVar.f386895f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386893d);
            aVar.e(2, this.f386894e);
            aVar.e(3, this.f386895f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f386893d) + 0 + gl5.a.e(2, this.f386894e) + gl5.a.e(3, this.f386895f);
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
        y yVar = (y) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yVar.f386893d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yVar.f386894e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        yVar.f386895f = aVar3.g(iIntValue);
        return 0;
    }
}
