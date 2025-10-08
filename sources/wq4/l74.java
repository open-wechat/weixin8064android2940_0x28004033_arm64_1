package wq4;

/* loaded from: classes8.dex */
public class l74 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403817d;

    /* renamed from: e, reason: collision with root package name */
    public long f403818e;

    /* renamed from: f, reason: collision with root package name */
    public long f403819f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l74)) {
            return false;
        }
        l74 l74Var = (l74) fVar;
        return oy0.f.a(this.f403817d, l74Var.f403817d) && oy0.f.a(Long.valueOf(this.f403818e), Long.valueOf(l74Var.f403818e)) && oy0.f.a(Long.valueOf(this.f403819f), Long.valueOf(l74Var.f403819f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403817d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f403818e);
            aVar.h(3, this.f403819f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f403817d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f403818e) + gl5.a.h(3, this.f403819f);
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
        l74 l74Var = (l74) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l74Var.f403817d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            l74Var.f403818e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        l74Var.f403819f = aVar3.i(iIntValue);
        return 0;
    }
}
