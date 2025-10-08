package wq4;

/* loaded from: classes10.dex */
public class v3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412197d;

    /* renamed from: e, reason: collision with root package name */
    public int f412198e;

    /* renamed from: f, reason: collision with root package name */
    public int f412199f;

    /* renamed from: g, reason: collision with root package name */
    public int f412200g;

    /* renamed from: h, reason: collision with root package name */
    public int f412201h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v3)) {
            return false;
        }
        v3 v3Var = (v3) fVar;
        return oy0.f.a(Integer.valueOf(this.f412197d), Integer.valueOf(v3Var.f412197d)) && oy0.f.a(Integer.valueOf(this.f412198e), Integer.valueOf(v3Var.f412198e)) && oy0.f.a(Integer.valueOf(this.f412199f), Integer.valueOf(v3Var.f412199f)) && oy0.f.a(Integer.valueOf(this.f412200g), Integer.valueOf(v3Var.f412200g)) && oy0.f.a(Integer.valueOf(this.f412201h), Integer.valueOf(v3Var.f412201h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412197d);
            aVar.e(2, this.f412198e);
            aVar.e(3, this.f412199f);
            aVar.e(4, this.f412200g);
            aVar.e(5, this.f412201h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f412197d) + 0 + gl5.a.e(2, this.f412198e) + gl5.a.e(3, this.f412199f) + gl5.a.e(4, this.f412200g) + gl5.a.e(5, this.f412201h);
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
        v3 v3Var = (v3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            v3Var.f412197d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            v3Var.f412198e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            v3Var.f412199f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            v3Var.f412200g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        v3Var.f412201h = aVar3.g(iIntValue);
        return 0;
    }
}
