package wq4;

/* loaded from: classes12.dex */
public class ml3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f405002d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f405003e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f405004f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f405005g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ml3)) {
            return false;
        }
        ml3 ml3Var = (ml3) fVar;
        return oy0.f.a(Integer.valueOf(this.f405002d), Integer.valueOf(ml3Var.f405002d)) && oy0.f.a(this.f405003e, ml3Var.f405003e) && oy0.f.a(this.f405004f, ml3Var.f405004f) && oy0.f.a(this.f405005g, ml3Var.f405005g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405002d);
            com.tencent.mm.protobuf.g gVar = this.f405003e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f405004f;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f405005g;
            if (gVar3 != null) {
                aVar.b(4, gVar3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405002d) + 0;
            com.tencent.mm.protobuf.g gVar4 = this.f405003e;
            if (gVar4 != null) {
                iE += gl5.a.b(2, gVar4);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f405004f;
            if (gVar5 != null) {
                iE += gl5.a.b(3, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f405005g;
            return gVar6 != null ? iE + gl5.a.b(4, gVar6) : iE;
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
        ml3 ml3Var = (ml3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ml3Var.f405002d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ml3Var.f405003e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ml3Var.f405004f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ml3Var.f405005g = aVar3.d(iIntValue);
        return 0;
    }
}
