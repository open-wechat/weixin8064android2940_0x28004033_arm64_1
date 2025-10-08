package wq4;

/* loaded from: classes8.dex */
public class in5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401754d;

    /* renamed from: e, reason: collision with root package name */
    public int f401755e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401756f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401757g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof in5)) {
            return false;
        }
        in5 in5Var = (in5) fVar;
        return oy0.f.a(Integer.valueOf(this.f401754d), Integer.valueOf(in5Var.f401754d)) && oy0.f.a(Integer.valueOf(this.f401755e), Integer.valueOf(in5Var.f401755e)) && oy0.f.a(this.f401756f, in5Var.f401756f) && oy0.f.a(this.f401757g, in5Var.f401757g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401754d);
            aVar.e(2, this.f401755e);
            com.tencent.mm.protobuf.g gVar = this.f401756f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f401757g;
            if (gVar2 != null) {
                aVar.b(4, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f401754d) + 0 + gl5.a.e(2, this.f401755e);
            com.tencent.mm.protobuf.g gVar3 = this.f401756f;
            if (gVar3 != null) {
                iE += gl5.a.b(3, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f401757g;
            return gVar4 != null ? iE + gl5.a.b(4, gVar4) : iE;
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
        in5 in5Var = (in5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            in5Var.f401754d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            in5Var.f401755e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            in5Var.f401756f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        in5Var.f401757g = aVar3.d(iIntValue);
        return 0;
    }
}
