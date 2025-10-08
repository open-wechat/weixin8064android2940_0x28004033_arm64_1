package wq4;

/* loaded from: classes8.dex */
public class tf5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410732d;

    /* renamed from: e, reason: collision with root package name */
    public int f410733e;

    /* renamed from: f, reason: collision with root package name */
    public int f410734f;

    /* renamed from: g, reason: collision with root package name */
    public int f410735g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tf5)) {
            return false;
        }
        tf5 tf5Var = (tf5) fVar;
        return oy0.f.a(Integer.valueOf(this.f410732d), Integer.valueOf(tf5Var.f410732d)) && oy0.f.a(Integer.valueOf(this.f410733e), Integer.valueOf(tf5Var.f410733e)) && oy0.f.a(Integer.valueOf(this.f410734f), Integer.valueOf(tf5Var.f410734f)) && oy0.f.a(Integer.valueOf(this.f410735g), Integer.valueOf(tf5Var.f410735g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410732d);
            aVar.e(2, this.f410733e);
            aVar.e(3, this.f410734f);
            aVar.e(4, this.f410735g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f410732d) + 0 + gl5.a.e(2, this.f410733e) + gl5.a.e(3, this.f410734f) + gl5.a.e(4, this.f410735g);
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
        tf5 tf5Var = (tf5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            tf5Var.f410732d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            tf5Var.f410733e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            tf5Var.f410734f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        tf5Var.f410735g = aVar3.g(iIntValue);
        return 0;
    }
}
