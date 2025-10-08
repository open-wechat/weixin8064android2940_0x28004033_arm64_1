package wq4;

/* loaded from: classes4.dex */
public class th4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f410757d;

    /* renamed from: e */
    public String f410758e;

    /* renamed from: f */
    public String f410759f;

    /* renamed from: g */
    public String f410760g;

    /* renamed from: h */
    public com.tencent.mm.protobuf.g f410761h;

    /* renamed from: i */
    public boolean f410762i;

    /* renamed from: m */
    public boolean f410763m;

    /* renamed from: n */
    public boolean f410764n;

    /* renamed from: o */
    public int f410765o;

    /* renamed from: p */
    public boolean f410766p;

    /* renamed from: q */
    public boolean f410767q;

    /* renamed from: r */
    public int f410768r;

    /* renamed from: s */
    public int f410769s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof th4)) {
            return false;
        }
        th4 th4Var = (th4) fVar;
        return oy0.f.a(this.f410757d, th4Var.f410757d) && oy0.f.a(this.f410758e, th4Var.f410758e) && oy0.f.a(this.f410759f, th4Var.f410759f) && oy0.f.a(this.f410760g, th4Var.f410760g) && oy0.f.a(this.f410761h, th4Var.f410761h) && oy0.f.a(Boolean.valueOf(this.f410762i), Boolean.valueOf(th4Var.f410762i)) && oy0.f.a(Boolean.valueOf(this.f410763m), Boolean.valueOf(th4Var.f410763m)) && oy0.f.a(Boolean.valueOf(this.f410764n), Boolean.valueOf(th4Var.f410764n)) && oy0.f.a(Integer.valueOf(this.f410765o), Integer.valueOf(th4Var.f410765o)) && oy0.f.a(Boolean.valueOf(this.f410766p), Boolean.valueOf(th4Var.f410766p)) && oy0.f.a(Boolean.valueOf(this.f410767q), Boolean.valueOf(th4Var.f410767q)) && oy0.f.a(Integer.valueOf(this.f410768r), Integer.valueOf(th4Var.f410768r)) && oy0.f.a(Integer.valueOf(this.f410769s), Integer.valueOf(th4Var.f410769s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410757d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f410758e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f410759f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f410760g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f410761h;
            if (gVar != null) {
                aVar.b(6, gVar);
            }
            aVar.a(7, this.f410762i);
            aVar.a(8, this.f410763m);
            aVar.a(9, this.f410764n);
            aVar.e(10, this.f410765o);
            aVar.a(11, this.f410766p);
            aVar.a(12, this.f410767q);
            aVar.e(13, this.f410768r);
            aVar.e(14, this.f410769s);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f410757d;
            int iJ = str5 != null ? 0 + gl5.a.j(2, str5) : 0;
            String str6 = this.f410758e;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            String str7 = this.f410759f;
            if (str7 != null) {
                iJ += gl5.a.j(4, str7);
            }
            String str8 = this.f410760g;
            if (str8 != null) {
                iJ += gl5.a.j(5, str8);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f410761h;
            if (gVar2 != null) {
                iJ += gl5.a.b(6, gVar2);
            }
            return iJ + gl5.a.a(7, this.f410762i) + gl5.a.a(8, this.f410763m) + gl5.a.a(9, this.f410764n) + gl5.a.e(10, this.f410765o) + gl5.a.a(11, this.f410766p) + gl5.a.a(12, this.f410767q) + gl5.a.e(13, this.f410768r) + gl5.a.e(14, this.f410769s);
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
        th4 th4Var = (th4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 2:
                th4Var.f410757d = aVar3.k(iIntValue);
                return 0;
            case 3:
                th4Var.f410758e = aVar3.k(iIntValue);
                return 0;
            case 4:
                th4Var.f410759f = aVar3.k(iIntValue);
                return 0;
            case 5:
                th4Var.f410760g = aVar3.k(iIntValue);
                return 0;
            case 6:
                th4Var.f410761h = aVar3.d(iIntValue);
                return 0;
            case 7:
                th4Var.f410762i = aVar3.c(iIntValue);
                return 0;
            case 8:
                th4Var.f410763m = aVar3.c(iIntValue);
                return 0;
            case 9:
                th4Var.f410764n = aVar3.c(iIntValue);
                return 0;
            case 10:
                th4Var.f410765o = aVar3.g(iIntValue);
                return 0;
            case 11:
                th4Var.f410766p = aVar3.c(iIntValue);
                return 0;
            case 12:
                th4Var.f410767q = aVar3.c(iIntValue);
                return 0;
            case 13:
                th4Var.f410768r = aVar3.g(iIntValue);
                return 0;
            case 14:
                th4Var.f410769s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
