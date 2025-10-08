package wq4;

/* loaded from: classes4.dex */
public class tm4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410868d;

    /* renamed from: e, reason: collision with root package name */
    public String f410869e;

    /* renamed from: f, reason: collision with root package name */
    public String f410870f;

    /* renamed from: g, reason: collision with root package name */
    public String f410871g;

    /* renamed from: h, reason: collision with root package name */
    public int f410872h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f410873i;

    /* renamed from: m, reason: collision with root package name */
    public int f410874m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tm4)) {
            return false;
        }
        tm4 tm4Var = (tm4) fVar;
        return oy0.f.a(Integer.valueOf(this.f410868d), Integer.valueOf(tm4Var.f410868d)) && oy0.f.a(this.f410869e, tm4Var.f410869e) && oy0.f.a(this.f410870f, tm4Var.f410870f) && oy0.f.a(this.f410871g, tm4Var.f410871g) && oy0.f.a(Integer.valueOf(this.f410872h), Integer.valueOf(tm4Var.f410872h)) && oy0.f.a(Boolean.valueOf(this.f410873i), Boolean.valueOf(tm4Var.f410873i)) && oy0.f.a(Integer.valueOf(this.f410874m), Integer.valueOf(tm4Var.f410874m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410868d);
            String str = this.f410869e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f410870f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f410871g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f410872h);
            aVar.a(6, this.f410873i);
            aVar.e(7, this.f410874m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410868d) + 0;
            String str4 = this.f410869e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f410870f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f410871g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            return iE + gl5.a.e(5, this.f410872h) + gl5.a.a(6, this.f410873i) + gl5.a.e(7, this.f410874m);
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
        tm4 tm4Var = (tm4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tm4Var.f410868d = aVar3.g(iIntValue);
                return 0;
            case 2:
                tm4Var.f410869e = aVar3.k(iIntValue);
                return 0;
            case 3:
                tm4Var.f410870f = aVar3.k(iIntValue);
                return 0;
            case 4:
                tm4Var.f410871g = aVar3.k(iIntValue);
                return 0;
            case 5:
                tm4Var.f410872h = aVar3.g(iIntValue);
                return 0;
            case 6:
                tm4Var.f410873i = aVar3.c(iIntValue);
                return 0;
            case 7:
                tm4Var.f410874m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
