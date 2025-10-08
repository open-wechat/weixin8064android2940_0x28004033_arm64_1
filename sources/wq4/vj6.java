package wq4;

/* loaded from: classes11.dex */
public class vj6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412584d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412585e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vj6)) {
            return false;
        }
        vj6 vj6Var = (vj6) fVar;
        return oy0.f.a(Integer.valueOf(this.f412584d), Integer.valueOf(vj6Var.f412584d)) && oy0.f.a(this.f412585e, vj6Var.f412585e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412584d);
            com.tencent.mm.protobuf.g gVar = this.f412585e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412584d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f412585e;
            return gVar2 != null ? iE + gl5.a.b(2, gVar2) : iE;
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
        vj6 vj6Var = (vj6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vj6Var.f412584d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        vj6Var.f412585e = aVar3.d(iIntValue);
        return 0;
    }
}
