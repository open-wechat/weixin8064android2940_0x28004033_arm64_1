package wd0;

/* loaded from: classes8.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f390574d;

    /* renamed from: e, reason: collision with root package name */
    public long f390575e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f390576f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(this.f390574d, gVar.f390574d) && oy0.f.a(Long.valueOf(this.f390575e), Long.valueOf(gVar.f390575e)) && oy0.f.a(Boolean.valueOf(this.f390576f), Boolean.valueOf(gVar.f390576f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f390574d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f390575e);
            aVar.a(3, this.f390576f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f390574d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f390575e) + gl5.a.a(3, this.f390576f);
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
        g gVar = (g) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gVar.f390574d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            gVar.f390575e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        gVar.f390576f = aVar3.c(iIntValue);
        return 0;
    }
}
