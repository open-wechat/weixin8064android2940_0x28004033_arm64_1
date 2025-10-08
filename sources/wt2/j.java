package wt2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes9.dex */
public class j extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f417207d;

    /* renamed from: e, reason: collision with root package name */
    public int f417208e;

    /* renamed from: f, reason: collision with root package name */
    public int f417209f;

    /* renamed from: g, reason: collision with root package name */
    public String f417210g;

    /* renamed from: h, reason: collision with root package name */
    public String f417211h;

    /* renamed from: i, reason: collision with root package name */
    public String f417212i;

    /* renamed from: m, reason: collision with root package name */
    public int f417213m;

    /* renamed from: n, reason: collision with root package name */
    public String f417214n;

    /* renamed from: o, reason: collision with root package name */
    public String f417215o;

    /* renamed from: p, reason: collision with root package name */
    public String f417216p;

    /* renamed from: q, reason: collision with root package name */
    public String f417217q;

    /* renamed from: r, reason: collision with root package name */
    public String f417218r;

    /* renamed from: s, reason: collision with root package name */
    public String f417219s;

    /* renamed from: t, reason: collision with root package name */
    public String f417220t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(this.BaseRequest, jVar.BaseRequest) && oy0.f.a(this.f417207d, jVar.f417207d) && oy0.f.a(Integer.valueOf(this.f417208e), Integer.valueOf(jVar.f417208e)) && oy0.f.a(Integer.valueOf(this.f417209f), Integer.valueOf(jVar.f417209f)) && oy0.f.a(this.f417210g, jVar.f417210g) && oy0.f.a(this.f417211h, jVar.f417211h) && oy0.f.a(this.f417212i, jVar.f417212i) && oy0.f.a(Integer.valueOf(this.f417213m), Integer.valueOf(jVar.f417213m)) && oy0.f.a(this.f417214n, jVar.f417214n) && oy0.f.a(this.f417215o, jVar.f417215o) && oy0.f.a(this.f417216p, jVar.f417216p) && oy0.f.a(this.f417217q, jVar.f417217q) && oy0.f.a(this.f417218r, jVar.f417218r) && oy0.f.a(this.f417219s, jVar.f417219s) && oy0.f.a(this.f417220t, jVar.f417220t);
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
            String str = this.f417207d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f417208e);
            aVar.e(4, this.f417209f);
            String str2 = this.f417210g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f417211h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f417212i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f417213m);
            String str5 = this.f417214n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f417215o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f417216p;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            String str8 = this.f417217q;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            String str9 = this.f417218r;
            if (str9 != null) {
                aVar.j(13, str9);
            }
            String str10 = this.f417219s;
            if (str10 != null) {
                aVar.j(14, str10);
            }
            String str11 = this.f417220t;
            if (str11 != null) {
                aVar.j(15, str11);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str12 = this.f417207d;
            if (str12 != null) {
                i17 += gl5.a.j(2, str12);
            }
            int iE = i17 + gl5.a.e(3, this.f417208e) + gl5.a.e(4, this.f417209f);
            String str13 = this.f417210g;
            if (str13 != null) {
                iE += gl5.a.j(5, str13);
            }
            String str14 = this.f417211h;
            if (str14 != null) {
                iE += gl5.a.j(6, str14);
            }
            String str15 = this.f417212i;
            if (str15 != null) {
                iE += gl5.a.j(7, str15);
            }
            int iE2 = iE + gl5.a.e(8, this.f417213m);
            String str16 = this.f417214n;
            if (str16 != null) {
                iE2 += gl5.a.j(9, str16);
            }
            String str17 = this.f417215o;
            if (str17 != null) {
                iE2 += gl5.a.j(10, str17);
            }
            String str18 = this.f417216p;
            if (str18 != null) {
                iE2 += gl5.a.j(11, str18);
            }
            String str19 = this.f417217q;
            if (str19 != null) {
                iE2 += gl5.a.j(12, str19);
            }
            String str20 = this.f417218r;
            if (str20 != null) {
                iE2 += gl5.a.j(13, str20);
            }
            String str21 = this.f417219s;
            if (str21 != null) {
                iE2 += gl5.a.j(14, str21);
            }
            String str22 = this.f417220t;
            return str22 != null ? iE2 + gl5.a.j(15, str22) : iE2;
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
        j jVar = (j) objArr[1];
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
                    jVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                jVar.f417207d = aVar3.k(iIntValue);
                return 0;
            case 3:
                jVar.f417208e = aVar3.g(iIntValue);
                return 0;
            case 4:
                jVar.f417209f = aVar3.g(iIntValue);
                return 0;
            case 5:
                jVar.f417210g = aVar3.k(iIntValue);
                return 0;
            case 6:
                jVar.f417211h = aVar3.k(iIntValue);
                return 0;
            case 7:
                jVar.f417212i = aVar3.k(iIntValue);
                return 0;
            case 8:
                jVar.f417213m = aVar3.g(iIntValue);
                return 0;
            case 9:
                jVar.f417214n = aVar3.k(iIntValue);
                return 0;
            case 10:
                jVar.f417215o = aVar3.k(iIntValue);
                return 0;
            case 11:
                jVar.f417216p = aVar3.k(iIntValue);
                return 0;
            case 12:
                jVar.f417217q = aVar3.k(iIntValue);
                return 0;
            case 13:
                jVar.f417218r = aVar3.k(iIntValue);
                return 0;
            case 14:
                jVar.f417219s = aVar3.k(iIntValue);
                return 0;
            case 15:
                jVar.f417220t = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
