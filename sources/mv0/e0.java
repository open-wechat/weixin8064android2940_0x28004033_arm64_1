package mv0;

/* loaded from: classes4.dex */
public class e0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f307218d;

    /* renamed from: e, reason: collision with root package name */
    public int f307219e;

    /* renamed from: f, reason: collision with root package name */
    public int f307220f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) fVar;
        return oy0.f.a(this.f307218d, e0Var.f307218d) && oy0.f.a(Integer.valueOf(this.f307219e), Integer.valueOf(e0Var.f307219e)) && oy0.f.a(Integer.valueOf(this.f307220f), Integer.valueOf(e0Var.f307220f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f307218d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f307219e);
            aVar.e(4, this.f307220f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f307218d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f307219e) + gl5.a.e(4, this.f307220f);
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
        e0 e0Var = (e0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e0Var.f307218d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            e0Var.f307219e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        e0Var.f307220f = aVar3.g(iIntValue);
        return 0;
    }
}
