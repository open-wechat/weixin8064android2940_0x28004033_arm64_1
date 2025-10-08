package wq4;

/* loaded from: classes7.dex */
public class kl0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f403219d;

    /* renamed from: e */
    public int f403220e;

    /* renamed from: f */
    public int f403221f;

    /* renamed from: g */
    public int f403222g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kl0)) {
            return false;
        }
        kl0 kl0Var = (kl0) fVar;
        return oy0.f.a(Integer.valueOf(this.f403219d), Integer.valueOf(kl0Var.f403219d)) && oy0.f.a(Integer.valueOf(this.f403220e), Integer.valueOf(kl0Var.f403220e)) && oy0.f.a(Integer.valueOf(this.f403221f), Integer.valueOf(kl0Var.f403221f)) && oy0.f.a(Integer.valueOf(this.f403222g), Integer.valueOf(kl0Var.f403222g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403219d);
            aVar.e(2, this.f403220e);
            aVar.e(3, this.f403221f);
            aVar.e(4, this.f403222g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f403219d) + 0 + gl5.a.e(2, this.f403220e) + gl5.a.e(3, this.f403221f) + gl5.a.e(4, this.f403222g);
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
        kl0 kl0Var = (kl0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kl0Var.f403219d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kl0Var.f403220e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            kl0Var.f403221f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        kl0Var.f403222g = aVar3.g(iIntValue);
        return 0;
    }
}
