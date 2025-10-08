package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class oj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f243075d;

    /* renamed from: e, reason: collision with root package name */
    public float f243076e;

    /* renamed from: f, reason: collision with root package name */
    public String f243077f;

    /* renamed from: g, reason: collision with root package name */
    public String f243078g;

    /* renamed from: h, reason: collision with root package name */
    public String f243079h;

    /* renamed from: i, reason: collision with root package name */
    public String f243080i;

    /* renamed from: m, reason: collision with root package name */
    public int f243081m;

    /* renamed from: n, reason: collision with root package name */
    public String f243082n;

    /* renamed from: o, reason: collision with root package name */
    public String f243083o;

    /* renamed from: p, reason: collision with root package name */
    public String f243084p;

    /* renamed from: q, reason: collision with root package name */
    public int f243085q;

    /* renamed from: r, reason: collision with root package name */
    public String f243086r;

    /* renamed from: s, reason: collision with root package name */
    public String f243087s;

    /* renamed from: t, reason: collision with root package name */
    public String f243088t;

    /* renamed from: u, reason: collision with root package name */
    public long f243089u;

    /* renamed from: w, reason: collision with root package name */
    public int f243091w;

    /* renamed from: v, reason: collision with root package name */
    public LinkedList f243090v = new LinkedList();

    /* renamed from: x, reason: collision with root package name */
    public final boolean[] f243092x = new boolean[18];

    static {
        new oj();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public oj parseFrom(byte[] bArr) {
        return (oj) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oj)) {
            return false;
        }
        oj ojVar = (oj) fVar;
        return oy0.f.a(Float.valueOf(this.f243075d), Float.valueOf(ojVar.f243075d)) && oy0.f.a(Float.valueOf(this.f243076e), Float.valueOf(ojVar.f243076e)) && oy0.f.a(this.f243077f, ojVar.f243077f) && oy0.f.a(this.f243078g, ojVar.f243078g) && oy0.f.a(this.f243079h, ojVar.f243079h) && oy0.f.a(this.f243080i, ojVar.f243080i) && oy0.f.a(Integer.valueOf(this.f243081m), Integer.valueOf(ojVar.f243081m)) && oy0.f.a(this.f243082n, ojVar.f243082n) && oy0.f.a(this.f243083o, ojVar.f243083o) && oy0.f.a(this.f243084p, ojVar.f243084p) && oy0.f.a(Integer.valueOf(this.f243085q), Integer.valueOf(ojVar.f243085q)) && oy0.f.a(this.f243086r, ojVar.f243086r) && oy0.f.a(this.f243087s, ojVar.f243087s) && oy0.f.a(this.f243088t, ojVar.f243088t) && oy0.f.a(Long.valueOf(this.f243089u), Long.valueOf(ojVar.f243089u)) && oy0.f.a(this.f243090v, ojVar.f243090v) && oy0.f.a(Integer.valueOf(this.f243091w), Integer.valueOf(ojVar.f243091w));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new oj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243092x;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f243075d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f243076e);
            }
            String str = this.f243077f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f243078g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f243079h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            String str4 = this.f243080i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            if (zArr[7]) {
                aVar.e(7, this.f243081m);
            }
            String str5 = this.f243082n;
            if (str5 != null && zArr[8]) {
                aVar.j(8, str5);
            }
            String str6 = this.f243083o;
            if (str6 != null && zArr[9]) {
                aVar.j(9, str6);
            }
            String str7 = this.f243084p;
            if (str7 != null && zArr[10]) {
                aVar.j(10, str7);
            }
            if (zArr[11]) {
                aVar.e(11, this.f243085q);
            }
            String str8 = this.f243086r;
            if (str8 != null && zArr[12]) {
                aVar.j(12, str8);
            }
            String str9 = this.f243087s;
            if (str9 != null && zArr[13]) {
                aVar.j(13, str9);
            }
            String str10 = this.f243088t;
            if (str10 != null && zArr[14]) {
                aVar.j(14, str10);
            }
            if (zArr[15]) {
                aVar.h(15, this.f243089u);
            }
            aVar.g(16, 3, this.f243090v);
            if (zArr[17]) {
                aVar.e(17, this.f243091w);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? gl5.a.d(1, this.f243075d) + 0 : 0;
            if (zArr[2]) {
                iD += gl5.a.d(2, this.f243076e);
            }
            String str11 = this.f243077f;
            if (str11 != null && zArr[3]) {
                iD += gl5.a.j(3, str11);
            }
            String str12 = this.f243078g;
            if (str12 != null && zArr[4]) {
                iD += gl5.a.j(4, str12);
            }
            String str13 = this.f243079h;
            if (str13 != null && zArr[5]) {
                iD += gl5.a.j(5, str13);
            }
            String str14 = this.f243080i;
            if (str14 != null && zArr[6]) {
                iD += gl5.a.j(6, str14);
            }
            if (zArr[7]) {
                iD += gl5.a.e(7, this.f243081m);
            }
            String str15 = this.f243082n;
            if (str15 != null && zArr[8]) {
                iD += gl5.a.j(8, str15);
            }
            String str16 = this.f243083o;
            if (str16 != null && zArr[9]) {
                iD += gl5.a.j(9, str16);
            }
            String str17 = this.f243084p;
            if (str17 != null && zArr[10]) {
                iD += gl5.a.j(10, str17);
            }
            if (zArr[11]) {
                iD += gl5.a.e(11, this.f243085q);
            }
            String str18 = this.f243086r;
            if (str18 != null && zArr[12]) {
                iD += gl5.a.j(12, str18);
            }
            String str19 = this.f243087s;
            if (str19 != null && zArr[13]) {
                iD += gl5.a.j(13, str19);
            }
            String str20 = this.f243088t;
            if (str20 != null && zArr[14]) {
                iD += gl5.a.j(14, str20);
            }
            if (zArr[15]) {
                iD += gl5.a.h(15, this.f243089u);
            }
            int iG = iD + gl5.a.g(16, 3, this.f243090v);
            return zArr[17] ? iG + gl5.a.e(17, this.f243091w) : iG;
        }
        if (i16 == 2) {
            this.f243090v.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f243075d = aVar3.f(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243076e = aVar3.f(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243077f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243078g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243079h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243080i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243081m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243082n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243083o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243084p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f243085q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243086r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f243087s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f243088t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f243089u = aVar3.i(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f243090v.add(Long.valueOf(aVar3.i(iIntValue)));
                zArr[16] = true;
                return 0;
            case 17:
                this.f243091w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            default:
                return -1;
        }
    }
}
