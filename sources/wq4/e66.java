package wq4;

/* loaded from: classes4.dex */
public class e66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397983d;

    /* renamed from: e, reason: collision with root package name */
    public int f397984e;

    /* renamed from: f, reason: collision with root package name */
    public int f397985f;

    /* renamed from: g, reason: collision with root package name */
    public String f397986g;

    /* renamed from: h, reason: collision with root package name */
    public String f397987h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e66)) {
            return false;
        }
        e66 e66Var = (e66) fVar;
        return oy0.f.a(this.f397983d, e66Var.f397983d) && oy0.f.a(Integer.valueOf(this.f397984e), Integer.valueOf(e66Var.f397984e)) && oy0.f.a(Integer.valueOf(this.f397985f), Integer.valueOf(e66Var.f397985f)) && oy0.f.a(this.f397986g, e66Var.f397986g) && oy0.f.a(this.f397987h, e66Var.f397987h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397983d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f397984e);
            aVar.e(3, this.f397985f);
            String str2 = this.f397986g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f397987h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f397983d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f397984e) + gl5.a.e(3, this.f397985f);
            String str5 = this.f397986g;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f397987h;
            return str6 != null ? iJ + gl5.a.j(5, str6) : iJ;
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
        e66 e66Var = (e66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e66Var.f397983d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            e66Var.f397984e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            e66Var.f397985f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            e66Var.f397986g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        e66Var.f397987h = aVar3.k(iIntValue);
        return 0;
    }
}
