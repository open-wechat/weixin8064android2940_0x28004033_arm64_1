package wq4;

/* loaded from: classes13.dex */
public class w94 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f413216d;

    /* renamed from: e */
    public int f413217e;

    /* renamed from: f */
    public int f413218f;

    /* renamed from: g */
    public int f413219g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w94)) {
            return false;
        }
        w94 w94Var = (w94) fVar;
        return oy0.f.a(Integer.valueOf(this.f413216d), Integer.valueOf(w94Var.f413216d)) && oy0.f.a(Integer.valueOf(this.f413217e), Integer.valueOf(w94Var.f413217e)) && oy0.f.a(Integer.valueOf(this.f413218f), Integer.valueOf(w94Var.f413218f)) && oy0.f.a(Integer.valueOf(this.f413219g), Integer.valueOf(w94Var.f413219g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413216d);
            aVar.e(2, this.f413217e);
            aVar.e(3, this.f413218f);
            aVar.e(4, this.f413219g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f413216d) + 0 + gl5.a.e(2, this.f413217e) + gl5.a.e(3, this.f413218f) + gl5.a.e(4, this.f413219g);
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
        w94 w94Var = (w94) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            w94Var.f413216d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            w94Var.f413217e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            w94Var.f413218f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        w94Var.f413219g = aVar3.g(iIntValue);
        return 0;
    }
}
