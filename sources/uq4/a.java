package uq4;

/* loaded from: classes8.dex */
public class a extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f375076d;

    /* renamed from: e, reason: collision with root package name */
    public int f375077e;

    /* renamed from: f, reason: collision with root package name */
    public int f375078f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(Integer.valueOf(this.f375076d), Integer.valueOf(aVar.f375076d)) && oy0.f.a(Integer.valueOf(this.f375077e), Integer.valueOf(aVar.f375077e)) && oy0.f.a(Integer.valueOf(this.f375078f), Integer.valueOf(aVar.f375078f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f375076d);
            aVar.e(2, this.f375077e);
            aVar.e(3, this.f375078f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f375076d) + 0 + gl5.a.e(2, this.f375077e) + gl5.a.e(3, this.f375078f);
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
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            aVar4.f375076d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            aVar4.f375077e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        aVar4.f375078f = aVar3.g(iIntValue);
        return 0;
    }
}
