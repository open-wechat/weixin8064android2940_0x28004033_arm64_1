package wq4;

/* loaded from: classes4.dex */
public class ye5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415131d;

    /* renamed from: e, reason: collision with root package name */
    public int f415132e;

    /* renamed from: f, reason: collision with root package name */
    public int f415133f;

    /* renamed from: g, reason: collision with root package name */
    public int f415134g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ye5)) {
            return false;
        }
        ye5 ye5Var = (ye5) fVar;
        return oy0.f.a(this.f415131d, ye5Var.f415131d) && oy0.f.a(Integer.valueOf(this.f415132e), Integer.valueOf(ye5Var.f415132e)) && oy0.f.a(Integer.valueOf(this.f415133f), Integer.valueOf(ye5Var.f415133f)) && oy0.f.a(Integer.valueOf(this.f415134g), Integer.valueOf(ye5Var.f415134g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415131d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f415132e);
            aVar.e(3, this.f415133f);
            aVar.e(6, this.f415134g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f415131d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f415132e) + gl5.a.e(3, this.f415133f) + gl5.a.e(6, this.f415134g);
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
        ye5 ye5Var = (ye5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ye5Var.f415131d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ye5Var.f415132e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ye5Var.f415133f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 6) {
            return -1;
        }
        ye5Var.f415134g = aVar3.g(iIntValue);
        return 0;
    }
}
