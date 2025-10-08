package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class yt4 extends df5 {

    /* renamed from: d */
    public String f415516d;

    /* renamed from: e */
    public String f415517e;

    /* renamed from: f */
    public String f415518f;

    /* renamed from: g */
    public String f415519g;

    /* renamed from: h */
    public String f415520h;

    /* renamed from: i */
    public String f415521i;

    /* renamed from: m */
    public String f415522m;

    /* renamed from: n */
    public String f415523n;

    /* renamed from: o */
    public String f415524o;

    /* renamed from: p */
    public r1 f415525p;

    /* renamed from: q */
    public String f415526q;

    /* renamed from: r */
    public String f415527r;

    /* renamed from: s */
    public String f415528s;

    /* renamed from: t */
    public String f415529t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yt4)) {
            return false;
        }
        yt4 yt4Var = (yt4) fVar;
        return oy0.f.a(this.BaseRequest, yt4Var.BaseRequest) && oy0.f.a(this.f415516d, yt4Var.f415516d) && oy0.f.a(this.f415517e, yt4Var.f415517e) && oy0.f.a(this.f415518f, yt4Var.f415518f) && oy0.f.a(this.f415519g, yt4Var.f415519g) && oy0.f.a(this.f415520h, yt4Var.f415520h) && oy0.f.a(this.f415521i, yt4Var.f415521i) && oy0.f.a(this.f415522m, yt4Var.f415522m) && oy0.f.a(this.f415523n, yt4Var.f415523n) && oy0.f.a(this.f415524o, yt4Var.f415524o) && oy0.f.a(this.f415525p, yt4Var.f415525p) && oy0.f.a(this.f415526q, yt4Var.f415526q) && oy0.f.a(this.f415527r, yt4Var.f415527r) && oy0.f.a(this.f415528s, yt4Var.f415528s) && oy0.f.a(this.f415529t, yt4Var.f415529t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f415516d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f415517e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f415518f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f415519g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f415520h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f415521i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f415522m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f415523n;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            String str9 = this.f415524o;
            if (str9 != null) {
                aVar.j(10, str9);
            }
            r1 r1Var = this.f415525p;
            if (r1Var != null) {
                aVar.i(11, r1Var.computeSize());
                this.f415525p.writeFields(aVar);
            }
            String str10 = this.f415526q;
            if (str10 != null) {
                aVar.j(12, str10);
            }
            String str11 = this.f415527r;
            if (str11 != null) {
                aVar.j(13, str11);
            }
            String str12 = this.f415528s;
            if (str12 != null) {
                aVar.j(14, str12);
            }
            String str13 = this.f415529t;
            if (str13 != null) {
                aVar.j(15, str13);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str14 = this.f415516d;
            if (str14 != null) {
                i17 += gl5.a.j(2, str14);
            }
            String str15 = this.f415517e;
            if (str15 != null) {
                i17 += gl5.a.j(3, str15);
            }
            String str16 = this.f415518f;
            if (str16 != null) {
                i17 += gl5.a.j(4, str16);
            }
            String str17 = this.f415519g;
            if (str17 != null) {
                i17 += gl5.a.j(5, str17);
            }
            String str18 = this.f415520h;
            if (str18 != null) {
                i17 += gl5.a.j(6, str18);
            }
            String str19 = this.f415521i;
            if (str19 != null) {
                i17 += gl5.a.j(7, str19);
            }
            String str20 = this.f415522m;
            if (str20 != null) {
                i17 += gl5.a.j(8, str20);
            }
            String str21 = this.f415523n;
            if (str21 != null) {
                i17 += gl5.a.j(9, str21);
            }
            String str22 = this.f415524o;
            if (str22 != null) {
                i17 += gl5.a.j(10, str22);
            }
            r1 r1Var2 = this.f415525p;
            if (r1Var2 != null) {
                i17 += gl5.a.i(11, r1Var2.computeSize());
            }
            String str23 = this.f415526q;
            if (str23 != null) {
                i17 += gl5.a.j(12, str23);
            }
            String str24 = this.f415527r;
            if (str24 != null) {
                i17 += gl5.a.j(13, str24);
            }
            String str25 = this.f415528s;
            if (str25 != null) {
                i17 += gl5.a.j(14, str25);
            }
            String str26 = this.f415529t;
            return str26 != null ? i17 + gl5.a.j(15, str26) : i17;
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
        yt4 yt4Var = (yt4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    yt4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                yt4Var.f415516d = aVar3.k(iIntValue);
                return 0;
            case 3:
                yt4Var.f415517e = aVar3.k(iIntValue);
                return 0;
            case 4:
                yt4Var.f415518f = aVar3.k(iIntValue);
                return 0;
            case 5:
                yt4Var.f415519g = aVar3.k(iIntValue);
                return 0;
            case 6:
                yt4Var.f415520h = aVar3.k(iIntValue);
                return 0;
            case 7:
                yt4Var.f415521i = aVar3.k(iIntValue);
                return 0;
            case 8:
                yt4Var.f415522m = aVar3.k(iIntValue);
                return 0;
            case 9:
                yt4Var.f415523n = aVar3.k(iIntValue);
                return 0;
            case 10:
                yt4Var.f415524o = aVar3.k(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    r1 r1Var3 = new r1();
                    if (bArr2 != null && bArr2.length > 0) {
                        r1Var3.parseFrom(bArr2);
                    }
                    yt4Var.f415525p = r1Var3;
                }
                return 0;
            case 12:
                yt4Var.f415526q = aVar3.k(iIntValue);
                return 0;
            case 13:
                yt4Var.f415527r = aVar3.k(iIntValue);
                return 0;
            case 14:
                yt4Var.f415528s = aVar3.k(iIntValue);
                return 0;
            case 15:
                yt4Var.f415529t = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
