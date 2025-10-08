package wq4;

/* loaded from: classes10.dex */
public class lq0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404313d;

    /* renamed from: e, reason: collision with root package name */
    public int f404314e;

    /* renamed from: f, reason: collision with root package name */
    public int f404315f;

    /* renamed from: g, reason: collision with root package name */
    public int f404316g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lq0)) {
            return false;
        }
        lq0 lq0Var = (lq0) fVar;
        return oy0.f.a(Integer.valueOf(this.f404313d), Integer.valueOf(lq0Var.f404313d)) && oy0.f.a(Integer.valueOf(this.f404314e), Integer.valueOf(lq0Var.f404314e)) && oy0.f.a(Integer.valueOf(this.f404315f), Integer.valueOf(lq0Var.f404315f)) && oy0.f.a(Integer.valueOf(this.f404316g), Integer.valueOf(lq0Var.f404316g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404313d);
            aVar.e(2, this.f404314e);
            aVar.e(3, this.f404315f);
            aVar.e(4, this.f404316g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f404313d) + 0 + gl5.a.e(2, this.f404314e) + gl5.a.e(3, this.f404315f) + gl5.a.e(4, this.f404316g);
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
        lq0 lq0Var = (lq0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lq0Var.f404313d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lq0Var.f404314e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            lq0Var.f404315f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        lq0Var.f404316g = aVar3.g(iIntValue);
        return 0;
    }
}
