package wq4;

/* loaded from: classes2.dex */
public class vx4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412937d;

    /* renamed from: e, reason: collision with root package name */
    public int f412938e;

    /* renamed from: f, reason: collision with root package name */
    public int f412939f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vx4)) {
            return false;
        }
        vx4 vx4Var = (vx4) fVar;
        return oy0.f.a(this.f412937d, vx4Var.f412937d) && oy0.f.a(Integer.valueOf(this.f412938e), Integer.valueOf(vx4Var.f412938e)) && oy0.f.a(Integer.valueOf(this.f412939f), Integer.valueOf(vx4Var.f412939f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412937d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f412938e);
            aVar.e(3, this.f412939f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f412937d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f412938e) + gl5.a.e(3, this.f412939f);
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
        vx4 vx4Var = (vx4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vx4Var.f412937d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vx4Var.f412938e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        vx4Var.f412939f = aVar3.g(iIntValue);
        return 0;
    }
}
