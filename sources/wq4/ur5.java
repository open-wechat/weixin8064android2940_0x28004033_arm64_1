package wq4;

/* loaded from: classes4.dex */
public class ur5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411912d;

    /* renamed from: e, reason: collision with root package name */
    public int f411913e;

    /* renamed from: f, reason: collision with root package name */
    public int f411914f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ur5)) {
            return false;
        }
        ur5 ur5Var = (ur5) fVar;
        return oy0.f.a(this.f411912d, ur5Var.f411912d) && oy0.f.a(Integer.valueOf(this.f411913e), Integer.valueOf(ur5Var.f411913e)) && oy0.f.a(Integer.valueOf(this.f411914f), Integer.valueOf(ur5Var.f411914f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411912d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f411913e);
            aVar.e(3, this.f411914f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f411912d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f411913e) + gl5.a.e(3, this.f411914f);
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
        ur5 ur5Var = (ur5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ur5Var.f411912d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ur5Var.f411913e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ur5Var.f411914f = aVar3.g(iIntValue);
        return 0;
    }
}
