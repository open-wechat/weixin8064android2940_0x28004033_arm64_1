package wq4;

/* loaded from: classes8.dex */
public class k17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f402818d;

    /* renamed from: e */
    public int f402819e;

    /* renamed from: f */
    public int f402820f;

    /* renamed from: g */
    public int f402821g;

    /* renamed from: h */
    public int f402822h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k17)) {
            return false;
        }
        k17 k17Var = (k17) fVar;
        return oy0.f.a(Integer.valueOf(this.f402818d), Integer.valueOf(k17Var.f402818d)) && oy0.f.a(Integer.valueOf(this.f402819e), Integer.valueOf(k17Var.f402819e)) && oy0.f.a(Integer.valueOf(this.f402820f), Integer.valueOf(k17Var.f402820f)) && oy0.f.a(Integer.valueOf(this.f402821g), Integer.valueOf(k17Var.f402821g)) && oy0.f.a(Integer.valueOf(this.f402822h), Integer.valueOf(k17Var.f402822h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402818d);
            aVar.e(2, this.f402819e);
            aVar.e(3, this.f402820f);
            aVar.e(5, this.f402821g);
            aVar.e(6, this.f402822h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f402818d) + 0 + gl5.a.e(2, this.f402819e) + gl5.a.e(3, this.f402820f) + gl5.a.e(5, this.f402821g) + gl5.a.e(6, this.f402822h);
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
        k17 k17Var = (k17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            k17Var.f402818d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            k17Var.f402819e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            k17Var.f402820f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            k17Var.f402821g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 6) {
            return -1;
        }
        k17Var.f402822h = aVar3.g(iIntValue);
        return 0;
    }
}
