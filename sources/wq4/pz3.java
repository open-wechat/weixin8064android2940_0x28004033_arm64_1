package wq4;

/* loaded from: classes3.dex */
public class pz3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f407817d;

    /* renamed from: e */
    public String f407818e;

    /* renamed from: f */
    public String f407819f;

    /* renamed from: g */
    public String f407820g;

    /* renamed from: h */
    public boolean f407821h;

    /* renamed from: i */
    public int f407822i;

    /* renamed from: m */
    public int f407823m;

    /* renamed from: n */
    public String f407824n;

    /* renamed from: o */
    public boolean f407825o;

    /* renamed from: p */
    public boolean f407826p;

    /* renamed from: q */
    public int f407827q;

    /* renamed from: r */
    public String f407828r;

    /* renamed from: s */
    public int f407829s;

    /* renamed from: t */
    public boolean f407830t;

    /* renamed from: u */
    public int f407831u;

    /* renamed from: v */
    public int f407832v;

    /* renamed from: w */
    public int f407833w;

    /* renamed from: x */
    public int f407834x;

    /* renamed from: y */
    public float f407835y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pz3)) {
            return false;
        }
        pz3 pz3Var = (pz3) fVar;
        return oy0.f.a(this.f407817d, pz3Var.f407817d) && oy0.f.a(this.f407818e, pz3Var.f407818e) && oy0.f.a(this.f407819f, pz3Var.f407819f) && oy0.f.a(this.f407820g, pz3Var.f407820g) && oy0.f.a(Boolean.valueOf(this.f407821h), Boolean.valueOf(pz3Var.f407821h)) && oy0.f.a(Integer.valueOf(this.f407822i), Integer.valueOf(pz3Var.f407822i)) && oy0.f.a(Integer.valueOf(this.f407823m), Integer.valueOf(pz3Var.f407823m)) && oy0.f.a(this.f407824n, pz3Var.f407824n) && oy0.f.a(Boolean.valueOf(this.f407825o), Boolean.valueOf(pz3Var.f407825o)) && oy0.f.a(Boolean.valueOf(this.f407826p), Boolean.valueOf(pz3Var.f407826p)) && oy0.f.a(Integer.valueOf(this.f407827q), Integer.valueOf(pz3Var.f407827q)) && oy0.f.a(this.f407828r, pz3Var.f407828r) && oy0.f.a(Integer.valueOf(this.f407829s), Integer.valueOf(pz3Var.f407829s)) && oy0.f.a(Boolean.valueOf(this.f407830t), Boolean.valueOf(pz3Var.f407830t)) && oy0.f.a(Integer.valueOf(this.f407831u), Integer.valueOf(pz3Var.f407831u)) && oy0.f.a(Integer.valueOf(this.f407832v), Integer.valueOf(pz3Var.f407832v)) && oy0.f.a(Integer.valueOf(this.f407833w), Integer.valueOf(pz3Var.f407833w)) && oy0.f.a(Integer.valueOf(this.f407834x), Integer.valueOf(pz3Var.f407834x)) && oy0.f.a(Float.valueOf(this.f407835y), Float.valueOf(pz3Var.f407835y));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407817d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407818e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407819f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f407820g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.a(5, this.f407821h);
            aVar.e(6, this.f407822i);
            aVar.e(7, this.f407823m);
            String str5 = this.f407824n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.a(9, this.f407825o);
            aVar.a(10, this.f407826p);
            aVar.e(11, this.f407827q);
            String str6 = this.f407828r;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            aVar.e(13, this.f407829s);
            aVar.a(14, this.f407830t);
            aVar.e(15, this.f407831u);
            aVar.e(17, this.f407832v);
            aVar.e(18, this.f407833w);
            aVar.e(19, this.f407834x);
            aVar.d(20, this.f407835y);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f407817d;
            int iJ = str7 != null ? gl5.a.j(1, str7) + 0 : 0;
            String str8 = this.f407818e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f407819f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f407820g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            int iA = iJ + gl5.a.a(5, this.f407821h) + gl5.a.e(6, this.f407822i) + gl5.a.e(7, this.f407823m);
            String str11 = this.f407824n;
            if (str11 != null) {
                iA += gl5.a.j(8, str11);
            }
            int iA2 = iA + gl5.a.a(9, this.f407825o) + gl5.a.a(10, this.f407826p) + gl5.a.e(11, this.f407827q);
            String str12 = this.f407828r;
            if (str12 != null) {
                iA2 += gl5.a.j(12, str12);
            }
            return iA2 + gl5.a.e(13, this.f407829s) + gl5.a.a(14, this.f407830t) + gl5.a.e(15, this.f407831u) + gl5.a.e(17, this.f407832v) + gl5.a.e(18, this.f407833w) + gl5.a.e(19, this.f407834x) + gl5.a.d(20, this.f407835y);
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
        pz3 pz3Var = (pz3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                pz3Var.f407817d = aVar3.k(iIntValue);
                return 0;
            case 2:
                pz3Var.f407818e = aVar3.k(iIntValue);
                return 0;
            case 3:
                pz3Var.f407819f = aVar3.k(iIntValue);
                return 0;
            case 4:
                pz3Var.f407820g = aVar3.k(iIntValue);
                return 0;
            case 5:
                pz3Var.f407821h = aVar3.c(iIntValue);
                return 0;
            case 6:
                pz3Var.f407822i = aVar3.g(iIntValue);
                return 0;
            case 7:
                pz3Var.f407823m = aVar3.g(iIntValue);
                return 0;
            case 8:
                pz3Var.f407824n = aVar3.k(iIntValue);
                return 0;
            case 9:
                pz3Var.f407825o = aVar3.c(iIntValue);
                return 0;
            case 10:
                pz3Var.f407826p = aVar3.c(iIntValue);
                return 0;
            case 11:
                pz3Var.f407827q = aVar3.g(iIntValue);
                return 0;
            case 12:
                pz3Var.f407828r = aVar3.k(iIntValue);
                return 0;
            case 13:
                pz3Var.f407829s = aVar3.g(iIntValue);
                return 0;
            case 14:
                pz3Var.f407830t = aVar3.c(iIntValue);
                return 0;
            case 15:
                pz3Var.f407831u = aVar3.g(iIntValue);
                return 0;
            case 16:
            default:
                return -1;
            case 17:
                pz3Var.f407832v = aVar3.g(iIntValue);
                return 0;
            case 18:
                pz3Var.f407833w = aVar3.g(iIntValue);
                return 0;
            case 19:
                pz3Var.f407834x = aVar3.g(iIntValue);
                return 0;
            case 20:
                pz3Var.f407835y = aVar3.f(iIntValue);
                return 0;
        }
    }
}
