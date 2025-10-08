package wq4;

/* loaded from: classes10.dex */
public class k75 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f402954d;

    /* renamed from: e */
    public String f402955e;

    /* renamed from: f */
    public String f402956f;

    /* renamed from: g */
    public String f402957g;

    /* renamed from: h */
    public String f402958h;

    /* renamed from: i */
    public String f402959i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k75)) {
            return false;
        }
        k75 k75Var = (k75) fVar;
        return oy0.f.a(Integer.valueOf(this.f402954d), Integer.valueOf(k75Var.f402954d)) && oy0.f.a(this.f402955e, k75Var.f402955e) && oy0.f.a(this.f402956f, k75Var.f402956f) && oy0.f.a(this.f402957g, k75Var.f402957g) && oy0.f.a(this.f402958h, k75Var.f402958h) && oy0.f.a(this.f402959i, k75Var.f402959i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402954d);
            String str = this.f402955e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f402956f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f402957g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f402958h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f402959i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f402954d) + 0;
            String str6 = this.f402955e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f402956f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f402957g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f402958h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f402959i;
            return str10 != null ? iE + gl5.a.j(6, str10) : iE;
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
        k75 k75Var = (k75) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                k75Var.f402954d = aVar3.g(iIntValue);
                return 0;
            case 2:
                k75Var.f402955e = aVar3.k(iIntValue);
                return 0;
            case 3:
                k75Var.f402956f = aVar3.k(iIntValue);
                return 0;
            case 4:
                k75Var.f402957g = aVar3.k(iIntValue);
                return 0;
            case 5:
                k75Var.f402958h = aVar3.k(iIntValue);
                return 0;
            case 6:
                k75Var.f402959i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
