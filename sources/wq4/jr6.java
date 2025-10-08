package wq4;

/* loaded from: classes8.dex */
public class jr6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402651d;

    /* renamed from: e, reason: collision with root package name */
    public String f402652e;

    /* renamed from: f, reason: collision with root package name */
    public String f402653f;

    /* renamed from: g, reason: collision with root package name */
    public String f402654g;

    /* renamed from: h, reason: collision with root package name */
    public int f402655h;

    /* renamed from: i, reason: collision with root package name */
    public float f402656i;

    /* renamed from: m, reason: collision with root package name */
    public float f402657m;

    /* renamed from: n, reason: collision with root package name */
    public String f402658n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jr6)) {
            return false;
        }
        jr6 jr6Var = (jr6) fVar;
        return oy0.f.a(this.f402651d, jr6Var.f402651d) && oy0.f.a(this.f402652e, jr6Var.f402652e) && oy0.f.a(this.f402653f, jr6Var.f402653f) && oy0.f.a(this.f402654g, jr6Var.f402654g) && oy0.f.a(Integer.valueOf(this.f402655h), Integer.valueOf(jr6Var.f402655h)) && oy0.f.a(Float.valueOf(this.f402656i), Float.valueOf(jr6Var.f402656i)) && oy0.f.a(Float.valueOf(this.f402657m), Float.valueOf(jr6Var.f402657m)) && oy0.f.a(this.f402658n, jr6Var.f402658n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402651d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402652e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f402653f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f402654g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f402655h);
            aVar.d(6, this.f402656i);
            aVar.d(7, this.f402657m);
            String str5 = this.f402658n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f402651d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f402652e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f402653f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f402654g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f402655h) + gl5.a.d(6, this.f402656i) + gl5.a.d(7, this.f402657m);
            String str10 = this.f402658n;
            return str10 != null ? iE + gl5.a.j(8, str10) : iE;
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
        jr6 jr6Var = (jr6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jr6Var.f402651d = aVar3.k(iIntValue);
                return 0;
            case 2:
                jr6Var.f402652e = aVar3.k(iIntValue);
                return 0;
            case 3:
                jr6Var.f402653f = aVar3.k(iIntValue);
                return 0;
            case 4:
                jr6Var.f402654g = aVar3.k(iIntValue);
                return 0;
            case 5:
                jr6Var.f402655h = aVar3.g(iIntValue);
                return 0;
            case 6:
                jr6Var.f402656i = aVar3.f(iIntValue);
                return 0;
            case 7:
                jr6Var.f402657m = aVar3.f(iIntValue);
                return 0;
            case 8:
                jr6Var.f402658n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
