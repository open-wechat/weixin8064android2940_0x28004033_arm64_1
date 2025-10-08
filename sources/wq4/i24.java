package wq4;

/* loaded from: classes4.dex */
public class i24 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public float f401270d;

    /* renamed from: e */
    public float f401271e;

    /* renamed from: f */
    public String f401272f;

    /* renamed from: g */
    public String f401273g;

    /* renamed from: h */
    public String f401274h;

    /* renamed from: i */
    public String f401275i;

    /* renamed from: m */
    public int f401276m;

    /* renamed from: n */
    public String f401277n;

    /* renamed from: o */
    public int f401278o;

    /* renamed from: p */
    public int f401279p;

    /* renamed from: q */
    public int f401280q;

    /* renamed from: r */
    public float f401281r;

    /* renamed from: s */
    public com.tencent.mm.protobuf.g f401282s;

    /* renamed from: t */
    public int f401283t;

    /* renamed from: u */
    public String f401284u;

    /* renamed from: v */
    public String f401285v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i24)) {
            return false;
        }
        i24 i24Var = (i24) fVar;
        return oy0.f.a(Float.valueOf(this.f401270d), Float.valueOf(i24Var.f401270d)) && oy0.f.a(Float.valueOf(this.f401271e), Float.valueOf(i24Var.f401271e)) && oy0.f.a(this.f401272f, i24Var.f401272f) && oy0.f.a(this.f401273g, i24Var.f401273g) && oy0.f.a(this.f401274h, i24Var.f401274h) && oy0.f.a(this.f401275i, i24Var.f401275i) && oy0.f.a(Integer.valueOf(this.f401276m), Integer.valueOf(i24Var.f401276m)) && oy0.f.a(this.f401277n, i24Var.f401277n) && oy0.f.a(Integer.valueOf(this.f401278o), Integer.valueOf(i24Var.f401278o)) && oy0.f.a(Integer.valueOf(this.f401279p), Integer.valueOf(i24Var.f401279p)) && oy0.f.a(Integer.valueOf(this.f401280q), Integer.valueOf(i24Var.f401280q)) && oy0.f.a(Float.valueOf(this.f401281r), Float.valueOf(i24Var.f401281r)) && oy0.f.a(this.f401282s, i24Var.f401282s) && oy0.f.a(Integer.valueOf(this.f401283t), Integer.valueOf(i24Var.f401283t)) && oy0.f.a(this.f401284u, i24Var.f401284u) && oy0.f.a(this.f401285v, i24Var.f401285v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f401270d);
            aVar.d(2, this.f401271e);
            String str = this.f401272f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f401273g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f401274h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f401275i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f401276m);
            String str5 = this.f401277n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.e(9, this.f401278o);
            aVar.e(10, this.f401279p);
            aVar.e(11, this.f401280q);
            aVar.d(12, this.f401281r);
            com.tencent.mm.protobuf.g gVar = this.f401282s;
            if (gVar != null) {
                aVar.b(13, gVar);
            }
            aVar.e(14, this.f401283t);
            String str6 = this.f401284u;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            String str7 = this.f401285v;
            if (str7 != null) {
                aVar.j(16, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = gl5.a.d(1, this.f401270d) + 0 + gl5.a.d(2, this.f401271e);
            String str8 = this.f401272f;
            if (str8 != null) {
                iD += gl5.a.j(3, str8);
            }
            String str9 = this.f401273g;
            if (str9 != null) {
                iD += gl5.a.j(4, str9);
            }
            String str10 = this.f401274h;
            if (str10 != null) {
                iD += gl5.a.j(5, str10);
            }
            String str11 = this.f401275i;
            if (str11 != null) {
                iD += gl5.a.j(6, str11);
            }
            int iE = iD + gl5.a.e(7, this.f401276m);
            String str12 = this.f401277n;
            if (str12 != null) {
                iE += gl5.a.j(8, str12);
            }
            int iE2 = iE + gl5.a.e(9, this.f401278o) + gl5.a.e(10, this.f401279p) + gl5.a.e(11, this.f401280q) + gl5.a.d(12, this.f401281r);
            com.tencent.mm.protobuf.g gVar2 = this.f401282s;
            if (gVar2 != null) {
                iE2 += gl5.a.b(13, gVar2);
            }
            int iE3 = iE2 + gl5.a.e(14, this.f401283t);
            String str13 = this.f401284u;
            if (str13 != null) {
                iE3 += gl5.a.j(15, str13);
            }
            String str14 = this.f401285v;
            return str14 != null ? iE3 + gl5.a.j(16, str14) : iE3;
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
        i24 i24Var = (i24) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                i24Var.f401270d = aVar3.f(iIntValue);
                return 0;
            case 2:
                i24Var.f401271e = aVar3.f(iIntValue);
                return 0;
            case 3:
                i24Var.f401272f = aVar3.k(iIntValue);
                return 0;
            case 4:
                i24Var.f401273g = aVar3.k(iIntValue);
                return 0;
            case 5:
                i24Var.f401274h = aVar3.k(iIntValue);
                return 0;
            case 6:
                i24Var.f401275i = aVar3.k(iIntValue);
                return 0;
            case 7:
                i24Var.f401276m = aVar3.g(iIntValue);
                return 0;
            case 8:
                i24Var.f401277n = aVar3.k(iIntValue);
                return 0;
            case 9:
                i24Var.f401278o = aVar3.g(iIntValue);
                return 0;
            case 10:
                i24Var.f401279p = aVar3.g(iIntValue);
                return 0;
            case 11:
                i24Var.f401280q = aVar3.g(iIntValue);
                return 0;
            case 12:
                i24Var.f401281r = aVar3.f(iIntValue);
                return 0;
            case 13:
                i24Var.f401282s = aVar3.d(iIntValue);
                return 0;
            case 14:
                i24Var.f401283t = aVar3.g(iIntValue);
                return 0;
            case 15:
                i24Var.f401284u = aVar3.k(iIntValue);
                return 0;
            case 16:
                i24Var.f401285v = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
