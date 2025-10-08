package wq4;

/* loaded from: classes7.dex */
public class gh5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399917d;

    /* renamed from: e, reason: collision with root package name */
    public String f399918e;

    /* renamed from: f, reason: collision with root package name */
    public String f399919f;

    /* renamed from: g, reason: collision with root package name */
    public int f399920g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399921h;

    /* renamed from: i, reason: collision with root package name */
    public String f399922i;

    /* renamed from: m, reason: collision with root package name */
    public String f399923m;

    /* renamed from: n, reason: collision with root package name */
    public long f399924n;

    /* renamed from: o, reason: collision with root package name */
    public String f399925o;

    /* renamed from: p, reason: collision with root package name */
    public String f399926p;

    /* renamed from: q, reason: collision with root package name */
    public String f399927q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gh5)) {
            return false;
        }
        gh5 gh5Var = (gh5) fVar;
        return oy0.f.a(this.f399917d, gh5Var.f399917d) && oy0.f.a(this.f399918e, gh5Var.f399918e) && oy0.f.a(this.f399919f, gh5Var.f399919f) && oy0.f.a(Integer.valueOf(this.f399920g), Integer.valueOf(gh5Var.f399920g)) && oy0.f.a(this.f399921h, gh5Var.f399921h) && oy0.f.a(this.f399922i, gh5Var.f399922i) && oy0.f.a(this.f399923m, gh5Var.f399923m) && oy0.f.a(Long.valueOf(this.f399924n), Long.valueOf(gh5Var.f399924n)) && oy0.f.a(this.f399925o, gh5Var.f399925o) && oy0.f.a(this.f399926p, gh5Var.f399926p) && oy0.f.a(this.f399927q, gh5Var.f399927q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399917d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f399918e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f399919f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f399920g);
            com.tencent.mm.protobuf.g gVar = this.f399921h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            String str4 = this.f399922i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f399923m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.h(8, this.f399924n);
            String str6 = this.f399925o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f399926p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f399927q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f399917d;
            int iJ = str9 != null ? 0 + gl5.a.j(1, str9) : 0;
            String str10 = this.f399918e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f399919f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            int iE = iJ + gl5.a.e(4, this.f399920g);
            com.tencent.mm.protobuf.g gVar2 = this.f399921h;
            if (gVar2 != null) {
                iE += gl5.a.b(5, gVar2);
            }
            String str12 = this.f399922i;
            if (str12 != null) {
                iE += gl5.a.j(6, str12);
            }
            String str13 = this.f399923m;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            int iH = iE + gl5.a.h(8, this.f399924n);
            String str14 = this.f399925o;
            if (str14 != null) {
                iH += gl5.a.j(9, str14);
            }
            String str15 = this.f399926p;
            if (str15 != null) {
                iH += gl5.a.j(10, str15);
            }
            String str16 = this.f399927q;
            return str16 != null ? iH + gl5.a.j(11, str16) : iH;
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
        gh5 gh5Var = (gh5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gh5Var.f399917d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gh5Var.f399918e = aVar3.k(iIntValue);
                return 0;
            case 3:
                gh5Var.f399919f = aVar3.k(iIntValue);
                return 0;
            case 4:
                gh5Var.f399920g = aVar3.g(iIntValue);
                return 0;
            case 5:
                gh5Var.f399921h = aVar3.d(iIntValue);
                return 0;
            case 6:
                gh5Var.f399922i = aVar3.k(iIntValue);
                return 0;
            case 7:
                gh5Var.f399923m = aVar3.k(iIntValue);
                return 0;
            case 8:
                gh5Var.f399924n = aVar3.i(iIntValue);
                return 0;
            case 9:
                gh5Var.f399925o = aVar3.k(iIntValue);
                return 0;
            case 10:
                gh5Var.f399926p = aVar3.k(iIntValue);
                return 0;
            case 11:
                gh5Var.f399927q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
