package mv0;

/* loaded from: classes10.dex */
public class h0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f307236d;

    /* renamed from: e, reason: collision with root package name */
    public int f307237e;

    /* renamed from: f, reason: collision with root package name */
    public int f307238f;

    /* renamed from: g, reason: collision with root package name */
    public int f307239g;

    /* renamed from: h, reason: collision with root package name */
    public int f307240h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) fVar;
        return oy0.f.a(this.f307236d, h0Var.f307236d) && oy0.f.a(Integer.valueOf(this.f307237e), Integer.valueOf(h0Var.f307237e)) && oy0.f.a(Integer.valueOf(this.f307238f), Integer.valueOf(h0Var.f307238f)) && oy0.f.a(Integer.valueOf(this.f307239g), Integer.valueOf(h0Var.f307239g)) && oy0.f.a(Integer.valueOf(this.f307240h), Integer.valueOf(h0Var.f307240h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f307236d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f307237e);
            aVar.e(3, this.f307238f);
            aVar.e(4, this.f307239g);
            aVar.e(5, this.f307240h);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f307236d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f307237e) + gl5.a.e(3, this.f307238f) + gl5.a.e(4, this.f307239g) + gl5.a.e(5, this.f307240h);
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
        h0 h0Var = (h0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h0Var.f307236d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h0Var.f307237e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            h0Var.f307238f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            h0Var.f307239g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        h0Var.f307240h = aVar3.g(iIntValue);
        return 0;
    }
}
