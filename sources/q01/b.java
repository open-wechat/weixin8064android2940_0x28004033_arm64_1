package q01;

import com.tencent.mm.protobuf.f;

/* loaded from: classes10.dex */
public class b extends f {

    /* renamed from: d */
    public int f332028d;

    /* renamed from: e */
    public String f332029e;

    /* renamed from: f */
    public String f332030f;

    /* renamed from: g */
    public String f332031g;

    /* renamed from: h */
    public String f332032h;

    /* renamed from: i */
    public String f332033i;

    /* renamed from: m */
    public String f332034m;

    /* renamed from: n */
    public String f332035n;

    /* renamed from: o */
    public String f332036o;

    /* renamed from: p */
    public String f332037p;

    /* renamed from: q */
    public String f332038q;

    /* renamed from: r */
    public String f332039r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(Integer.valueOf(this.f332028d), Integer.valueOf(bVar.f332028d)) && oy0.f.a(this.f332029e, bVar.f332029e) && oy0.f.a(this.f332030f, bVar.f332030f) && oy0.f.a(this.f332031g, bVar.f332031g) && oy0.f.a(this.f332032h, bVar.f332032h) && oy0.f.a(this.f332033i, bVar.f332033i) && oy0.f.a(this.f332034m, bVar.f332034m) && oy0.f.a(this.f332035n, bVar.f332035n) && oy0.f.a(this.f332036o, bVar.f332036o) && oy0.f.a(this.f332037p, bVar.f332037p) && oy0.f.a(this.f332038q, bVar.f332038q) && oy0.f.a(this.f332039r, bVar.f332039r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f332028d);
            String str = this.f332029e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f332030f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f332031g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f332032h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f332033i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f332034m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f332035n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f332036o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            String str9 = this.f332037p;
            if (str9 != null) {
                aVar.j(10, str9);
            }
            String str10 = this.f332038q;
            if (str10 != null) {
                aVar.j(11, str10);
            }
            String str11 = this.f332039r;
            if (str11 != null) {
                aVar.j(12, str11);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f332028d) + 0;
            String str12 = this.f332029e;
            if (str12 != null) {
                iE += gl5.a.j(2, str12);
            }
            String str13 = this.f332030f;
            if (str13 != null) {
                iE += gl5.a.j(3, str13);
            }
            String str14 = this.f332031g;
            if (str14 != null) {
                iE += gl5.a.j(4, str14);
            }
            String str15 = this.f332032h;
            if (str15 != null) {
                iE += gl5.a.j(5, str15);
            }
            String str16 = this.f332033i;
            if (str16 != null) {
                iE += gl5.a.j(6, str16);
            }
            String str17 = this.f332034m;
            if (str17 != null) {
                iE += gl5.a.j(7, str17);
            }
            String str18 = this.f332035n;
            if (str18 != null) {
                iE += gl5.a.j(8, str18);
            }
            String str19 = this.f332036o;
            if (str19 != null) {
                iE += gl5.a.j(9, str19);
            }
            String str20 = this.f332037p;
            if (str20 != null) {
                iE += gl5.a.j(10, str20);
            }
            String str21 = this.f332038q;
            if (str21 != null) {
                iE += gl5.a.j(11, str21);
            }
            String str22 = this.f332039r;
            return str22 != null ? iE + gl5.a.j(12, str22) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bVar.f332028d = aVar3.g(iIntValue);
                return 0;
            case 2:
                bVar.f332029e = aVar3.k(iIntValue);
                return 0;
            case 3:
                bVar.f332030f = aVar3.k(iIntValue);
                return 0;
            case 4:
                bVar.f332031g = aVar3.k(iIntValue);
                return 0;
            case 5:
                bVar.f332032h = aVar3.k(iIntValue);
                return 0;
            case 6:
                bVar.f332033i = aVar3.k(iIntValue);
                return 0;
            case 7:
                bVar.f332034m = aVar3.k(iIntValue);
                return 0;
            case 8:
                bVar.f332035n = aVar3.k(iIntValue);
                return 0;
            case 9:
                bVar.f332036o = aVar3.k(iIntValue);
                return 0;
            case 10:
                bVar.f332037p = aVar3.k(iIntValue);
                return 0;
            case 11:
                bVar.f332038q = aVar3.k(iIntValue);
                return 0;
            case 12:
                bVar.f332039r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
