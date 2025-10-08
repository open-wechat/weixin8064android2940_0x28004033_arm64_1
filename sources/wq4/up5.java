package wq4;

/* loaded from: classes4.dex */
public class up5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411845d;

    /* renamed from: e, reason: collision with root package name */
    public long f411846e;

    /* renamed from: f, reason: collision with root package name */
    public long f411847f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof up5)) {
            return false;
        }
        up5 up5Var = (up5) fVar;
        return oy0.f.a(this.f411845d, up5Var.f411845d) && oy0.f.a(Long.valueOf(this.f411846e), Long.valueOf(up5Var.f411846e)) && oy0.f.a(Long.valueOf(this.f411847f), Long.valueOf(up5Var.f411847f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411845d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f411846e);
            aVar.h(3, this.f411847f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f411845d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f411846e) + gl5.a.h(3, this.f411847f);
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
        up5 up5Var = (up5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            up5Var.f411845d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            up5Var.f411846e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        up5Var.f411847f = aVar3.i(iIntValue);
        return 0;
    }
}
