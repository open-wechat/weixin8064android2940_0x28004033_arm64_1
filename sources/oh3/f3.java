package oh3;

/* loaded from: classes4.dex */
public class f3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f319687d;

    /* renamed from: e */
    public int f319688e;

    /* renamed from: f */
    public String f319689f;

    /* renamed from: g */
    public String f319690g;

    /* renamed from: h */
    public com.tencent.mm.protobuf.g f319691h;

    /* renamed from: i */
    public int f319692i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f3)) {
            return false;
        }
        f3 f3Var = (f3) fVar;
        return oy0.f.a(Integer.valueOf(this.f319687d), Integer.valueOf(f3Var.f319687d)) && oy0.f.a(Integer.valueOf(this.f319688e), Integer.valueOf(f3Var.f319688e)) && oy0.f.a(this.f319689f, f3Var.f319689f) && oy0.f.a(this.f319690g, f3Var.f319690g) && oy0.f.a(this.f319691h, f3Var.f319691h) && oy0.f.a(Integer.valueOf(this.f319692i), Integer.valueOf(f3Var.f319692i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f319687d);
            aVar.e(2, this.f319688e);
            String str = this.f319689f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f319690g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f319691h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            aVar.e(6, this.f319692i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f319687d) + 0 + gl5.a.e(2, this.f319688e);
            String str3 = this.f319689f;
            if (str3 != null) {
                iE += gl5.a.j(3, str3);
            }
            String str4 = this.f319690g;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f319691h;
            if (gVar2 != null) {
                iE += gl5.a.b(5, gVar2);
            }
            return iE + gl5.a.e(6, this.f319692i);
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
        f3 f3Var = (f3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                f3Var.f319687d = aVar3.g(iIntValue);
                return 0;
            case 2:
                f3Var.f319688e = aVar3.g(iIntValue);
                return 0;
            case 3:
                f3Var.f319689f = aVar3.k(iIntValue);
                return 0;
            case 4:
                f3Var.f319690g = aVar3.k(iIntValue);
                return 0;
            case 5:
                f3Var.f319691h = aVar3.d(iIntValue);
                return 0;
            case 6:
                f3Var.f319692i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
