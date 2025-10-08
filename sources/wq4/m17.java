package wq4;

/* loaded from: classes8.dex */
public class m17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f404595d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f404596e;

    /* renamed from: f, reason: collision with root package name */
    public int f404597f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m17)) {
            return false;
        }
        m17 m17Var = (m17) fVar;
        return oy0.f.a(Boolean.valueOf(this.f404595d), Boolean.valueOf(m17Var.f404595d)) && oy0.f.a(Boolean.valueOf(this.f404596e), Boolean.valueOf(m17Var.f404596e)) && oy0.f.a(Integer.valueOf(this.f404597f), Integer.valueOf(m17Var.f404597f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f404595d);
            aVar.a(2, this.f404596e);
            aVar.e(3, this.f404597f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f404595d) + 0 + gl5.a.a(2, this.f404596e) + gl5.a.e(3, this.f404597f);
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
        m17 m17Var = (m17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            m17Var.f404595d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            m17Var.f404596e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        m17Var.f404597f = aVar3.g(iIntValue);
        return 0;
    }
}
