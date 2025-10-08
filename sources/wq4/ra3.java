package wq4;

/* loaded from: classes4.dex */
public class ra3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408916d;

    /* renamed from: e, reason: collision with root package name */
    public String f408917e;

    /* renamed from: f, reason: collision with root package name */
    public int f408918f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ra3)) {
            return false;
        }
        ra3 ra3Var = (ra3) fVar;
        return oy0.f.a(this.f408916d, ra3Var.f408916d) && oy0.f.a(this.f408917e, ra3Var.f408917e) && oy0.f.a(Integer.valueOf(this.f408918f), Integer.valueOf(ra3Var.f408918f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408916d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408917e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f408918f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f408916d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f408917e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f408918f);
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
        ra3 ra3Var = (ra3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ra3Var.f408916d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ra3Var.f408917e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ra3Var.f408918f = aVar3.g(iIntValue);
        return 0;
    }
}
