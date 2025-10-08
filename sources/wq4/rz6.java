package wq4;

/* loaded from: classes4.dex */
public class rz6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409462d;

    /* renamed from: e, reason: collision with root package name */
    public int f409463e;

    /* renamed from: f, reason: collision with root package name */
    public int f409464f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rz6)) {
            return false;
        }
        rz6 rz6Var = (rz6) fVar;
        return oy0.f.a(this.f409462d, rz6Var.f409462d) && oy0.f.a(Integer.valueOf(this.f409463e), Integer.valueOf(rz6Var.f409463e)) && oy0.f.a(Integer.valueOf(this.f409464f), Integer.valueOf(rz6Var.f409464f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409462d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f409463e);
            aVar.e(3, this.f409464f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f409462d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f409463e) + gl5.a.e(3, this.f409464f);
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
        rz6 rz6Var = (rz6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rz6Var.f409462d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            rz6Var.f409463e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        rz6Var.f409464f = aVar3.g(iIntValue);
        return 0;
    }
}
