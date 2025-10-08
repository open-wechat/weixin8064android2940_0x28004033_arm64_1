package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class lt extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242050d;

    /* renamed from: e, reason: collision with root package name */
    public String f242051e;

    /* renamed from: f, reason: collision with root package name */
    public gt f242052f;

    /* renamed from: g, reason: collision with root package name */
    public String f242053g;

    /* renamed from: h, reason: collision with root package name */
    public String f242054h;

    /* renamed from: i, reason: collision with root package name */
    public String f242055i;

    /* renamed from: m, reason: collision with root package name */
    public String f242056m;

    /* renamed from: n, reason: collision with root package name */
    public String f242057n;

    /* renamed from: o, reason: collision with root package name */
    public int f242058o;

    /* renamed from: p, reason: collision with root package name */
    public int f242059p;

    /* renamed from: q, reason: collision with root package name */
    public int f242060q;

    /* renamed from: r, reason: collision with root package name */
    public int f242061r;

    /* renamed from: s, reason: collision with root package name */
    public int f242062s;

    /* renamed from: t, reason: collision with root package name */
    public int f242063t;

    /* renamed from: u, reason: collision with root package name */
    public int f242064u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean[] f242065v = new boolean[18];

    static {
        new lt();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public lt parseFrom(byte[] bArr) {
        return (lt) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lt)) {
            return false;
        }
        lt ltVar = (lt) fVar;
        return oy0.f.a(this.f242050d, ltVar.f242050d) && oy0.f.a(this.f242051e, ltVar.f242051e) && oy0.f.a(this.f242052f, ltVar.f242052f) && oy0.f.a(this.f242053g, ltVar.f242053g) && oy0.f.a(this.f242054h, ltVar.f242054h) && oy0.f.a(this.f242055i, ltVar.f242055i) && oy0.f.a(this.f242056m, ltVar.f242056m) && oy0.f.a(this.f242057n, ltVar.f242057n) && oy0.f.a(Integer.valueOf(this.f242058o), Integer.valueOf(ltVar.f242058o)) && oy0.f.a(Integer.valueOf(this.f242059p), Integer.valueOf(ltVar.f242059p)) && oy0.f.a(Integer.valueOf(this.f242060q), Integer.valueOf(ltVar.f242060q)) && oy0.f.a(Integer.valueOf(this.f242061r), Integer.valueOf(ltVar.f242061r)) && oy0.f.a(Integer.valueOf(this.f242062s), Integer.valueOf(ltVar.f242062s)) && oy0.f.a(Integer.valueOf(this.f242063t), Integer.valueOf(ltVar.f242063t)) && oy0.f.a(Integer.valueOf(this.f242064u), Integer.valueOf(ltVar.f242064u));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new lt();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f242065v;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242050d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f242051e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            gt gtVar = this.f242052f;
            if (gtVar != null && zArr[3]) {
                aVar.i(3, gtVar.computeSize());
                this.f242052f.writeFields(aVar);
            }
            String str3 = this.f242053g;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            String str4 = this.f242054h;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            String str5 = this.f242055i;
            if (str5 != null && zArr[8]) {
                aVar.j(8, str5);
            }
            String str6 = this.f242056m;
            if (str6 != null && zArr[9]) {
                aVar.j(9, str6);
            }
            String str7 = this.f242057n;
            if (str7 != null && zArr[10]) {
                aVar.j(10, str7);
            }
            if (zArr[11]) {
                aVar.e(11, this.f242058o);
            }
            if (zArr[12]) {
                aVar.e(12, this.f242059p);
            }
            if (zArr[13]) {
                aVar.e(13, this.f242060q);
            }
            if (zArr[14]) {
                aVar.e(14, this.f242061r);
            }
            if (zArr[15]) {
                aVar.e(15, this.f242062s);
            }
            if (zArr[16]) {
                aVar.e(16, this.f242063t);
            }
            if (zArr[17]) {
                aVar.e(17, this.f242064u);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f242050d;
            if (str8 != null && zArr[1]) {
                iE = gl5.a.j(1, str8) + 0;
            }
            String str9 = this.f242051e;
            if (str9 != null && zArr[2]) {
                iE += gl5.a.j(2, str9);
            }
            gt gtVar2 = this.f242052f;
            if (gtVar2 != null && zArr[3]) {
                iE += gl5.a.i(3, gtVar2.computeSize());
            }
            String str10 = this.f242053g;
            if (str10 != null && zArr[6]) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f242054h;
            if (str11 != null && zArr[7]) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f242055i;
            if (str12 != null && zArr[8]) {
                iE += gl5.a.j(8, str12);
            }
            String str13 = this.f242056m;
            if (str13 != null && zArr[9]) {
                iE += gl5.a.j(9, str13);
            }
            String str14 = this.f242057n;
            if (str14 != null && zArr[10]) {
                iE += gl5.a.j(10, str14);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f242058o);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f242059p);
            }
            if (zArr[13]) {
                iE += gl5.a.e(13, this.f242060q);
            }
            if (zArr[14]) {
                iE += gl5.a.e(14, this.f242061r);
            }
            if (zArr[15]) {
                iE += gl5.a.e(15, this.f242062s);
            }
            if (zArr[16]) {
                iE += gl5.a.e(16, this.f242063t);
            }
            return zArr[17] ? iE + gl5.a.e(17, this.f242064u) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f242050d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242051e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    gt gtVar3 = new gt();
                    if (bArr != null && bArr.length > 0) {
                        gtVar3.parseFrom(bArr);
                    }
                    this.f242052f = gtVar3;
                }
                zArr[3] = true;
                return 0;
            case 4:
            case 5:
            default:
                return -1;
            case 6:
                this.f242053g = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242054h = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f242055i = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f242056m = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f242057n = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f242058o = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f242059p = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f242060q = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f242061r = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f242062s = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f242063t = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f242064u = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
        }
    }
}
