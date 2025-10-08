package wq4;

/* loaded from: classes8.dex */
public class kc6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403041d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403042e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403043f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kc6)) {
            return false;
        }
        kc6 kc6Var = (kc6) fVar;
        return oy0.f.a(Integer.valueOf(this.f403041d), Integer.valueOf(kc6Var.f403041d)) && oy0.f.a(this.f403042e, kc6Var.f403042e) && oy0.f.a(this.f403043f, kc6Var.f403043f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403041d);
            com.tencent.mm.protobuf.g gVar = this.f403042e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f403043f;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403041d) + 0;
            com.tencent.mm.protobuf.g gVar3 = this.f403042e;
            if (gVar3 != null) {
                iE += gl5.a.b(2, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f403043f;
            return gVar4 != null ? iE + gl5.a.b(3, gVar4) : iE;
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
        kc6 kc6Var = (kc6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kc6Var.f403041d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kc6Var.f403042e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        kc6Var.f403043f = aVar3.d(iIntValue);
        return 0;
    }
}
