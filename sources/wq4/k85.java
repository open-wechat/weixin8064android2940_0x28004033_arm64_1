package wq4;

/* loaded from: classes4.dex */
public class k85 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402976d;

    /* renamed from: e, reason: collision with root package name */
    public long f402977e;

    /* renamed from: f, reason: collision with root package name */
    public long f402978f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k85)) {
            return false;
        }
        k85 k85Var = (k85) fVar;
        return oy0.f.a(this.f402976d, k85Var.f402976d) && oy0.f.a(Long.valueOf(this.f402977e), Long.valueOf(k85Var.f402977e)) && oy0.f.a(Long.valueOf(this.f402978f), Long.valueOf(k85Var.f402978f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402976d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f402977e);
            aVar.h(3, this.f402978f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f402976d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f402977e) + gl5.a.h(3, this.f402978f);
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
        k85 k85Var = (k85) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            k85Var.f402976d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            k85Var.f402977e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        k85Var.f402978f = aVar3.i(iIntValue);
        return 0;
    }
}
