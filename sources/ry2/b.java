package ry2;

import com.tencent.mm.protobuf.f;

/* loaded from: classes13.dex */
public class b extends f {

    /* renamed from: d */
    public int f350663d;

    /* renamed from: e */
    public String f350664e;

    /* renamed from: f */
    public String f350665f;

    /* renamed from: g */
    public String f350666g;

    /* renamed from: h */
    public String f350667h;

    /* renamed from: i */
    public String f350668i;

    /* renamed from: m */
    public String f350669m;

    /* renamed from: n */
    public String f350670n;

    /* renamed from: o */
    public String f350671o;

    /* renamed from: p */
    public String f350672p;

    /* renamed from: q */
    public String f350673q;

    /* renamed from: r */
    public String f350674r;

    /* renamed from: s */
    public String f350675s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(Integer.valueOf(this.f350663d), Integer.valueOf(bVar.f350663d)) && oy0.f.a(this.f350664e, bVar.f350664e) && oy0.f.a(this.f350665f, bVar.f350665f) && oy0.f.a(this.f350666g, bVar.f350666g) && oy0.f.a(this.f350667h, bVar.f350667h) && oy0.f.a(this.f350668i, bVar.f350668i) && oy0.f.a(this.f350669m, bVar.f350669m) && oy0.f.a(this.f350670n, bVar.f350670n) && oy0.f.a(this.f350671o, bVar.f350671o) && oy0.f.a(this.f350672p, bVar.f350672p) && oy0.f.a(this.f350673q, bVar.f350673q) && oy0.f.a(this.f350674r, bVar.f350674r) && oy0.f.a(this.f350675s, bVar.f350675s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f350663d);
            String str = this.f350664e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f350665f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f350666g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f350667h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f350668i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f350669m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f350670n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f350671o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            String str9 = this.f350672p;
            if (str9 != null) {
                aVar.j(10, str9);
            }
            String str10 = this.f350673q;
            if (str10 != null) {
                aVar.j(11, str10);
            }
            String str11 = this.f350674r;
            if (str11 != null) {
                aVar.j(12, str11);
            }
            String str12 = this.f350675s;
            if (str12 == null) {
                return 0;
            }
            aVar.j(13, str12);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f350663d) + 0;
            String str13 = this.f350664e;
            if (str13 != null) {
                iE += gl5.a.j(2, str13);
            }
            String str14 = this.f350665f;
            if (str14 != null) {
                iE += gl5.a.j(3, str14);
            }
            String str15 = this.f350666g;
            if (str15 != null) {
                iE += gl5.a.j(4, str15);
            }
            String str16 = this.f350667h;
            if (str16 != null) {
                iE += gl5.a.j(5, str16);
            }
            String str17 = this.f350668i;
            if (str17 != null) {
                iE += gl5.a.j(6, str17);
            }
            String str18 = this.f350669m;
            if (str18 != null) {
                iE += gl5.a.j(7, str18);
            }
            String str19 = this.f350670n;
            if (str19 != null) {
                iE += gl5.a.j(8, str19);
            }
            String str20 = this.f350671o;
            if (str20 != null) {
                iE += gl5.a.j(9, str20);
            }
            String str21 = this.f350672p;
            if (str21 != null) {
                iE += gl5.a.j(10, str21);
            }
            String str22 = this.f350673q;
            if (str22 != null) {
                iE += gl5.a.j(11, str22);
            }
            String str23 = this.f350674r;
            if (str23 != null) {
                iE += gl5.a.j(12, str23);
            }
            String str24 = this.f350675s;
            return str24 != null ? iE + gl5.a.j(13, str24) : iE;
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
                bVar.f350663d = aVar3.g(iIntValue);
                return 0;
            case 2:
                bVar.f350664e = aVar3.k(iIntValue);
                return 0;
            case 3:
                bVar.f350665f = aVar3.k(iIntValue);
                return 0;
            case 4:
                bVar.f350666g = aVar3.k(iIntValue);
                return 0;
            case 5:
                bVar.f350667h = aVar3.k(iIntValue);
                return 0;
            case 6:
                bVar.f350668i = aVar3.k(iIntValue);
                return 0;
            case 7:
                bVar.f350669m = aVar3.k(iIntValue);
                return 0;
            case 8:
                bVar.f350670n = aVar3.k(iIntValue);
                return 0;
            case 9:
                bVar.f350671o = aVar3.k(iIntValue);
                return 0;
            case 10:
                bVar.f350672p = aVar3.k(iIntValue);
                return 0;
            case 11:
                bVar.f350673q = aVar3.k(iIntValue);
                return 0;
            case 12:
                bVar.f350674r = aVar3.k(iIntValue);
                return 0;
            case 13:
                bVar.f350675s = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
