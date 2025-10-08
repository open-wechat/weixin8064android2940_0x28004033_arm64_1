package ud3;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class o extends com.tencent.mm.protobuf.f {
    public String A;

    /* renamed from: d, reason: collision with root package name */
    public String f372438d;

    /* renamed from: e, reason: collision with root package name */
    public double f372439e;

    /* renamed from: f, reason: collision with root package name */
    public String f372440f;

    /* renamed from: g, reason: collision with root package name */
    public int f372441g;

    /* renamed from: h, reason: collision with root package name */
    public String f372442h;

    /* renamed from: i, reason: collision with root package name */
    public int f372443i;

    /* renamed from: m, reason: collision with root package name */
    public String f372444m;

    /* renamed from: n, reason: collision with root package name */
    public int f372445n;

    /* renamed from: o, reason: collision with root package name */
    public int f372446o;

    /* renamed from: p, reason: collision with root package name */
    public String f372447p;

    /* renamed from: q, reason: collision with root package name */
    public String f372448q;

    /* renamed from: r, reason: collision with root package name */
    public String f372449r;

    /* renamed from: s, reason: collision with root package name */
    public String f372450s;

    /* renamed from: t, reason: collision with root package name */
    public String f372451t;

    /* renamed from: u, reason: collision with root package name */
    public String f372452u;

    /* renamed from: v, reason: collision with root package name */
    public int f372453v;

    /* renamed from: w, reason: collision with root package name */
    public final LinkedList f372454w = new LinkedList();

    /* renamed from: x, reason: collision with root package name */
    public String f372455x;

    /* renamed from: y, reason: collision with root package name */
    public String f372456y;

    /* renamed from: z, reason: collision with root package name */
    public double f372457z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o)) {
            return false;
        }
        o oVar = (o) fVar;
        return oy0.f.a(this.f372438d, oVar.f372438d) && oy0.f.a(Double.valueOf(this.f372439e), Double.valueOf(oVar.f372439e)) && oy0.f.a(this.f372440f, oVar.f372440f) && oy0.f.a(Integer.valueOf(this.f372441g), Integer.valueOf(oVar.f372441g)) && oy0.f.a(this.f372442h, oVar.f372442h) && oy0.f.a(Integer.valueOf(this.f372443i), Integer.valueOf(oVar.f372443i)) && oy0.f.a(this.f372444m, oVar.f372444m) && oy0.f.a(Integer.valueOf(this.f372445n), Integer.valueOf(oVar.f372445n)) && oy0.f.a(Integer.valueOf(this.f372446o), Integer.valueOf(oVar.f372446o)) && oy0.f.a(this.f372447p, oVar.f372447p) && oy0.f.a(this.f372448q, oVar.f372448q) && oy0.f.a(this.f372449r, oVar.f372449r) && oy0.f.a(this.f372450s, oVar.f372450s) && oy0.f.a(this.f372451t, oVar.f372451t) && oy0.f.a(this.f372452u, oVar.f372452u) && oy0.f.a(Integer.valueOf(this.f372453v), Integer.valueOf(oVar.f372453v)) && oy0.f.a(this.f372454w, oVar.f372454w) && oy0.f.a(this.f372455x, oVar.f372455x) && oy0.f.a(this.f372456y, oVar.f372456y) && oy0.f.a(Double.valueOf(this.f372457z), Double.valueOf(oVar.f372457z)) && oy0.f.a(this.A, oVar.A);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f372454w;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f372438d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.c(2, this.f372439e);
            String str2 = this.f372440f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f372441g);
            String str3 = this.f372442h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f372443i);
            String str4 = this.f372444m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f372445n);
            aVar.e(9, this.f372446o);
            String str5 = this.f372447p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f372448q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            String str7 = this.f372449r;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            String str8 = this.f372450s;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            String str9 = this.f372451t;
            if (str9 != null) {
                aVar.j(14, str9);
            }
            String str10 = this.f372452u;
            if (str10 != null) {
                aVar.j(15, str10);
            }
            aVar.e(16, this.f372453v);
            aVar.g(17, 8, linkedList);
            String str11 = this.f372455x;
            if (str11 != null) {
                aVar.j(18, str11);
            }
            String str12 = this.f372456y;
            if (str12 != null) {
                aVar.j(19, str12);
            }
            aVar.c(20, this.f372457z);
            String str13 = this.A;
            if (str13 != null) {
                aVar.j(21, str13);
            }
            return 0;
        }
        if (i16 == 1) {
            String str14 = this.f372438d;
            int iJ = (str14 != null ? gl5.a.j(1, str14) + 0 : 0) + gl5.a.c(2, this.f372439e);
            String str15 = this.f372440f;
            if (str15 != null) {
                iJ += gl5.a.j(3, str15);
            }
            int iE = iJ + gl5.a.e(4, this.f372441g);
            String str16 = this.f372442h;
            if (str16 != null) {
                iE += gl5.a.j(5, str16);
            }
            int iE2 = iE + gl5.a.e(6, this.f372443i);
            String str17 = this.f372444m;
            if (str17 != null) {
                iE2 += gl5.a.j(7, str17);
            }
            int iE3 = iE2 + gl5.a.e(8, this.f372445n) + gl5.a.e(9, this.f372446o);
            String str18 = this.f372447p;
            if (str18 != null) {
                iE3 += gl5.a.j(10, str18);
            }
            String str19 = this.f372448q;
            if (str19 != null) {
                iE3 += gl5.a.j(11, str19);
            }
            String str20 = this.f372449r;
            if (str20 != null) {
                iE3 += gl5.a.j(12, str20);
            }
            String str21 = this.f372450s;
            if (str21 != null) {
                iE3 += gl5.a.j(13, str21);
            }
            String str22 = this.f372451t;
            if (str22 != null) {
                iE3 += gl5.a.j(14, str22);
            }
            String str23 = this.f372452u;
            if (str23 != null) {
                iE3 += gl5.a.j(15, str23);
            }
            int iE4 = iE3 + gl5.a.e(16, this.f372453v) + gl5.a.g(17, 8, linkedList);
            String str24 = this.f372455x;
            if (str24 != null) {
                iE4 += gl5.a.j(18, str24);
            }
            String str25 = this.f372456y;
            if (str25 != null) {
                iE4 += gl5.a.j(19, str25);
            }
            int iC = iE4 + gl5.a.c(20, this.f372457z);
            String str26 = this.A;
            return str26 != null ? iC + gl5.a.j(21, str26) : iC;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        o oVar = (o) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                oVar.f372438d = aVar3.k(iIntValue);
                return 0;
            case 2:
                oVar.f372439e = aVar3.e(iIntValue);
                return 0;
            case 3:
                oVar.f372440f = aVar3.k(iIntValue);
                return 0;
            case 4:
                oVar.f372441g = aVar3.g(iIntValue);
                return 0;
            case 5:
                oVar.f372442h = aVar3.k(iIntValue);
                return 0;
            case 6:
                oVar.f372443i = aVar3.g(iIntValue);
                return 0;
            case 7:
                oVar.f372444m = aVar3.k(iIntValue);
                return 0;
            case 8:
                oVar.f372445n = aVar3.g(iIntValue);
                return 0;
            case 9:
                oVar.f372446o = aVar3.g(iIntValue);
                return 0;
            case 10:
                oVar.f372447p = aVar3.k(iIntValue);
                return 0;
            case 11:
                oVar.f372448q = aVar3.k(iIntValue);
                return 0;
            case 12:
                oVar.f372449r = aVar3.k(iIntValue);
                return 0;
            case 13:
                oVar.f372450s = aVar3.k(iIntValue);
                return 0;
            case 14:
                oVar.f372451t = aVar3.k(iIntValue);
                return 0;
            case 15:
                oVar.f372452u = aVar3.k(iIntValue);
                return 0;
            case 16:
                oVar.f372453v = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    t tVar = new t();
                    if (bArr2 != null && bArr2.length > 0) {
                        tVar.parseFrom(bArr2);
                    }
                    oVar.f372454w.add(tVar);
                }
                return 0;
            case 18:
                oVar.f372455x = aVar3.k(iIntValue);
                return 0;
            case 19:
                oVar.f372456y = aVar3.k(iIntValue);
                return 0;
            case 20:
                oVar.f372457z = aVar3.e(iIntValue);
                return 0;
            case 21:
                oVar.A = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
