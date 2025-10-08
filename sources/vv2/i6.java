package vv2;

/* loaded from: classes9.dex */
public class i6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386511d;

    /* renamed from: e, reason: collision with root package name */
    public String f386512e;

    /* renamed from: f, reason: collision with root package name */
    public String f386513f;

    /* renamed from: g, reason: collision with root package name */
    public String f386514g;

    /* renamed from: h, reason: collision with root package name */
    public String f386515h;

    /* renamed from: i, reason: collision with root package name */
    public int f386516i;

    /* renamed from: m, reason: collision with root package name */
    public String f386517m;

    /* renamed from: n, reason: collision with root package name */
    public String f386518n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i6)) {
            return false;
        }
        i6 i6Var = (i6) fVar;
        return oy0.f.a(this.f386511d, i6Var.f386511d) && oy0.f.a(this.f386512e, i6Var.f386512e) && oy0.f.a(this.f386513f, i6Var.f386513f) && oy0.f.a(this.f386514g, i6Var.f386514g) && oy0.f.a(this.f386515h, i6Var.f386515h) && oy0.f.a(Integer.valueOf(this.f386516i), Integer.valueOf(i6Var.f386516i)) && oy0.f.a(this.f386517m, i6Var.f386517m) && oy0.f.a(this.f386518n, i6Var.f386518n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386511d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386512e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386513f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386514g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f386515h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f386516i);
            String str6 = this.f386517m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f386518n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f386511d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f386512e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f386513f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f386514g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f386515h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            int iE = iJ + gl5.a.e(6, this.f386516i);
            String str13 = this.f386517m;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            String str14 = this.f386518n;
            return str14 != null ? iE + gl5.a.j(8, str14) : iE;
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
        i6 i6Var = (i6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                i6Var.f386511d = aVar3.k(iIntValue);
                return 0;
            case 2:
                i6Var.f386512e = aVar3.k(iIntValue);
                return 0;
            case 3:
                i6Var.f386513f = aVar3.k(iIntValue);
                return 0;
            case 4:
                i6Var.f386514g = aVar3.k(iIntValue);
                return 0;
            case 5:
                i6Var.f386515h = aVar3.k(iIntValue);
                return 0;
            case 6:
                i6Var.f386516i = aVar3.g(iIntValue);
                return 0;
            case 7:
                i6Var.f386517m = aVar3.k(iIntValue);
                return 0;
            case 8:
                i6Var.f386518n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
