package wq4;

/* loaded from: classes7.dex */
public class z94 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415854d;

    /* renamed from: e, reason: collision with root package name */
    public String f415855e;

    /* renamed from: f, reason: collision with root package name */
    public int f415856f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f415857g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z94)) {
            return false;
        }
        z94 z94Var = (z94) fVar;
        return oy0.f.a(this.f415854d, z94Var.f415854d) && oy0.f.a(this.f415855e, z94Var.f415855e) && oy0.f.a(Integer.valueOf(this.f415856f), Integer.valueOf(z94Var.f415856f)) && oy0.f.a(Boolean.valueOf(this.f415857g), Boolean.valueOf(z94Var.f415857g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415854d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415855e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f415856f);
            aVar.a(4, this.f415857g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f415854d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f415855e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f415856f) + gl5.a.a(4, this.f415857g);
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
        z94 z94Var = (z94) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            z94Var.f415854d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            z94Var.f415855e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            z94Var.f415856f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        z94Var.f415857g = aVar3.c(iIntValue);
        return 0;
    }
}
