package wq4;

/* loaded from: classes4.dex */
public class cx5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396865d;

    /* renamed from: e, reason: collision with root package name */
    public String f396866e;

    /* renamed from: f, reason: collision with root package name */
    public String f396867f;

    /* renamed from: g, reason: collision with root package name */
    public int f396868g;

    /* renamed from: h, reason: collision with root package name */
    public int f396869h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cx5)) {
            return false;
        }
        cx5 cx5Var = (cx5) fVar;
        return oy0.f.a(this.f396865d, cx5Var.f396865d) && oy0.f.a(this.f396866e, cx5Var.f396866e) && oy0.f.a(this.f396867f, cx5Var.f396867f) && oy0.f.a(Integer.valueOf(this.f396868g), Integer.valueOf(cx5Var.f396868g)) && oy0.f.a(Integer.valueOf(this.f396869h), Integer.valueOf(cx5Var.f396869h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396865d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396866e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f396867f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f396868g);
            aVar.e(5, this.f396869h);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f396865d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f396866e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f396867f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.e(4, this.f396868g) + gl5.a.e(5, this.f396869h);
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
        cx5 cx5Var = (cx5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cx5Var.f396865d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            cx5Var.f396866e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            cx5Var.f396867f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            cx5Var.f396868g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        cx5Var.f396869h = aVar3.g(iIntValue);
        return 0;
    }
}
