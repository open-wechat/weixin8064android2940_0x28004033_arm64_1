package wq4;

/* loaded from: classes4.dex */
public class l27 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403701d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403702e;

    /* renamed from: f, reason: collision with root package name */
    public String f403703f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l27)) {
            return false;
        }
        l27 l27Var = (l27) fVar;
        return oy0.f.a(Integer.valueOf(this.f403701d), Integer.valueOf(l27Var.f403701d)) && oy0.f.a(this.f403702e, l27Var.f403702e) && oy0.f.a(this.f403703f, l27Var.f403703f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403701d);
            com.tencent.mm.protobuf.g gVar = this.f403702e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            String str = this.f403703f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403701d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f403702e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            String str2 = this.f403703f;
            return str2 != null ? iE + gl5.a.j(3, str2) : iE;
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
        l27 l27Var = (l27) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l27Var.f403701d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            l27Var.f403702e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        l27Var.f403703f = aVar3.k(iIntValue);
        return 0;
    }
}
