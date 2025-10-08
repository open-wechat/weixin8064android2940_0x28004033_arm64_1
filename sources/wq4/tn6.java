package wq4;

/* loaded from: classes7.dex */
public class tn6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410890d;

    /* renamed from: e, reason: collision with root package name */
    public int f410891e;

    /* renamed from: f, reason: collision with root package name */
    public int f410892f;

    /* renamed from: g, reason: collision with root package name */
    public int f410893g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tn6)) {
            return false;
        }
        tn6 tn6Var = (tn6) fVar;
        return oy0.f.a(Integer.valueOf(this.f410890d), Integer.valueOf(tn6Var.f410890d)) && oy0.f.a(Integer.valueOf(this.f410891e), Integer.valueOf(tn6Var.f410891e)) && oy0.f.a(Integer.valueOf(this.f410892f), Integer.valueOf(tn6Var.f410892f)) && oy0.f.a(Integer.valueOf(this.f410893g), Integer.valueOf(tn6Var.f410893g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410890d);
            aVar.e(2, this.f410891e);
            aVar.e(3, this.f410892f);
            aVar.e(4, this.f410893g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f410890d) + 0 + gl5.a.e(2, this.f410891e) + gl5.a.e(3, this.f410892f) + gl5.a.e(4, this.f410893g);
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
        tn6 tn6Var = (tn6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            tn6Var.f410890d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            tn6Var.f410891e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            tn6Var.f410892f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        tn6Var.f410893g = aVar3.g(iIntValue);
        return 0;
    }
}
