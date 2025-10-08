package wq4;

/* loaded from: classes8.dex */
public class zm extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f416193d;

    /* renamed from: e, reason: collision with root package name */
    public int f416194e;

    /* renamed from: f, reason: collision with root package name */
    public int f416195f;

    /* renamed from: g, reason: collision with root package name */
    public int f416196g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zm)) {
            return false;
        }
        zm zmVar = (zm) fVar;
        return oy0.f.a(Integer.valueOf(this.f416193d), Integer.valueOf(zmVar.f416193d)) && oy0.f.a(Integer.valueOf(this.f416194e), Integer.valueOf(zmVar.f416194e)) && oy0.f.a(Integer.valueOf(this.f416195f), Integer.valueOf(zmVar.f416195f)) && oy0.f.a(Integer.valueOf(this.f416196g), Integer.valueOf(zmVar.f416196g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f416193d);
            aVar.e(2, this.f416194e);
            aVar.e(3, this.f416195f);
            aVar.e(4, this.f416196g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f416193d) + 0 + gl5.a.e(2, this.f416194e) + gl5.a.e(3, this.f416195f) + gl5.a.e(4, this.f416196g);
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
        zm zmVar = (zm) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zmVar.f416193d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            zmVar.f416194e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            zmVar.f416195f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        zmVar.f416196g = aVar3.g(iIntValue);
        return 0;
    }
}
