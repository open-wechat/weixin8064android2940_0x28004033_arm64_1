package wq4;

/* loaded from: classes4.dex */
public class zt3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f416365d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f416366e;

    /* renamed from: f */
    public int f416367f;

    /* renamed from: g */
    public int f416368g;

    /* renamed from: h */
    public int f416369h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zt3)) {
            return false;
        }
        zt3 zt3Var = (zt3) fVar;
        return oy0.f.a(Integer.valueOf(this.f416365d), Integer.valueOf(zt3Var.f416365d)) && oy0.f.a(this.f416366e, zt3Var.f416366e) && oy0.f.a(Integer.valueOf(this.f416367f), Integer.valueOf(zt3Var.f416367f)) && oy0.f.a(Integer.valueOf(this.f416368g), Integer.valueOf(zt3Var.f416368g)) && oy0.f.a(Integer.valueOf(this.f416369h), Integer.valueOf(zt3Var.f416369h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f416365d);
            com.tencent.mm.protobuf.g gVar = this.f416366e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f416367f);
            aVar.e(4, this.f416368g);
            aVar.e(5, this.f416369h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f416365d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f416366e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            return iE + gl5.a.e(3, this.f416367f) + gl5.a.e(4, this.f416368g) + gl5.a.e(5, this.f416369h);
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
        zt3 zt3Var = (zt3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zt3Var.f416365d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            zt3Var.f416366e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            zt3Var.f416367f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            zt3Var.f416368g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        zt3Var.f416369h = aVar3.g(iIntValue);
        return 0;
    }
}
