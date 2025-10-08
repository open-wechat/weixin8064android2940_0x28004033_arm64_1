package wq4;

/* loaded from: classes8.dex */
public class j24 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public double f402050d;

    /* renamed from: e */
    public double f402051e;

    /* renamed from: f */
    public double f402052f;

    /* renamed from: g */
    public int f402053g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j24)) {
            return false;
        }
        j24 j24Var = (j24) fVar;
        return oy0.f.a(Double.valueOf(this.f402050d), Double.valueOf(j24Var.f402050d)) && oy0.f.a(Double.valueOf(this.f402051e), Double.valueOf(j24Var.f402051e)) && oy0.f.a(Double.valueOf(this.f402052f), Double.valueOf(j24Var.f402052f)) && oy0.f.a(Integer.valueOf(this.f402053g), Integer.valueOf(j24Var.f402053g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.c(2, this.f402050d);
            aVar.c(3, this.f402051e);
            aVar.c(5, this.f402052f);
            aVar.e(6, this.f402053g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.c(2, this.f402050d) + 0 + gl5.a.c(3, this.f402051e) + gl5.a.c(5, this.f402052f) + gl5.a.e(6, this.f402053g);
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
        j24 j24Var = (j24) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 2) {
            j24Var.f402050d = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            j24Var.f402051e = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            j24Var.f402052f = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue != 6) {
            return -1;
        }
        j24Var.f402053g = aVar3.g(iIntValue);
        return 0;
    }
}
