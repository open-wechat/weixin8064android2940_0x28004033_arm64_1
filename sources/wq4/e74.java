package wq4;

/* loaded from: classes4.dex */
public class e74 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public boolean f397991d;

    /* renamed from: e */
    public boolean f397992e;

    /* renamed from: f */
    public int f397993f;

    /* renamed from: g */
    public int f397994g;

    /* renamed from: h */
    public String f397995h;

    /* renamed from: i */
    public boolean f397996i;

    /* renamed from: m */
    public String f397997m;

    /* renamed from: n */
    public boolean f397998n;

    /* renamed from: o */
    public String f397999o;

    /* renamed from: p */
    public boolean f398000p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e74)) {
            return false;
        }
        e74 e74Var = (e74) fVar;
        return oy0.f.a(Boolean.valueOf(this.f397991d), Boolean.valueOf(e74Var.f397991d)) && oy0.f.a(Boolean.valueOf(this.f397992e), Boolean.valueOf(e74Var.f397992e)) && oy0.f.a(Integer.valueOf(this.f397993f), Integer.valueOf(e74Var.f397993f)) && oy0.f.a(Integer.valueOf(this.f397994g), Integer.valueOf(e74Var.f397994g)) && oy0.f.a(this.f397995h, e74Var.f397995h) && oy0.f.a(Boolean.valueOf(this.f397996i), Boolean.valueOf(e74Var.f397996i)) && oy0.f.a(this.f397997m, e74Var.f397997m) && oy0.f.a(Boolean.valueOf(this.f397998n), Boolean.valueOf(e74Var.f397998n)) && oy0.f.a(this.f397999o, e74Var.f397999o) && oy0.f.a(Boolean.valueOf(this.f398000p), Boolean.valueOf(e74Var.f398000p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f397991d);
            aVar.a(2, this.f397992e);
            aVar.e(3, this.f397993f);
            aVar.e(4, this.f397994g);
            String str = this.f397995h;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.a(6, this.f397996i);
            String str2 = this.f397997m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.a(8, this.f397998n);
            String str3 = this.f397999o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.a(10, this.f398000p);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f397991d) + 0 + gl5.a.a(2, this.f397992e) + gl5.a.e(3, this.f397993f) + gl5.a.e(4, this.f397994g);
            String str4 = this.f397995h;
            if (str4 != null) {
                iA += gl5.a.j(5, str4);
            }
            int iA2 = iA + gl5.a.a(6, this.f397996i);
            String str5 = this.f397997m;
            if (str5 != null) {
                iA2 += gl5.a.j(7, str5);
            }
            int iA3 = iA2 + gl5.a.a(8, this.f397998n);
            String str6 = this.f397999o;
            if (str6 != null) {
                iA3 += gl5.a.j(9, str6);
            }
            return iA3 + gl5.a.a(10, this.f398000p);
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
        e74 e74Var = (e74) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                e74Var.f397991d = aVar3.c(iIntValue);
                return 0;
            case 2:
                e74Var.f397992e = aVar3.c(iIntValue);
                return 0;
            case 3:
                e74Var.f397993f = aVar3.g(iIntValue);
                return 0;
            case 4:
                e74Var.f397994g = aVar3.g(iIntValue);
                return 0;
            case 5:
                e74Var.f397995h = aVar3.k(iIntValue);
                return 0;
            case 6:
                e74Var.f397996i = aVar3.c(iIntValue);
                return 0;
            case 7:
                e74Var.f397997m = aVar3.k(iIntValue);
                return 0;
            case 8:
                e74Var.f397998n = aVar3.c(iIntValue);
                return 0;
            case 9:
                e74Var.f397999o = aVar3.k(iIntValue);
                return 0;
            case 10:
                e74Var.f398000p = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
