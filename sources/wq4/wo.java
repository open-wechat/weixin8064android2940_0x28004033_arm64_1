package wq4;

/* loaded from: classes2.dex */
public class wo extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413575d;

    /* renamed from: e, reason: collision with root package name */
    public int f413576e;

    /* renamed from: f, reason: collision with root package name */
    public long f413577f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wo)) {
            return false;
        }
        wo woVar = (wo) fVar;
        return oy0.f.a(this.f413575d, woVar.f413575d) && oy0.f.a(Integer.valueOf(this.f413576e), Integer.valueOf(woVar.f413576e)) && oy0.f.a(Long.valueOf(this.f413577f), Long.valueOf(woVar.f413577f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413575d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f413576e);
            aVar.h(3, this.f413577f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f413575d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f413576e) + gl5.a.h(3, this.f413577f);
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
        wo woVar = (wo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            woVar.f413575d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            woVar.f413576e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        woVar.f413577f = aVar3.i(iIntValue);
        return 0;
    }
}
