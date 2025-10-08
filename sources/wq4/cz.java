package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class cz extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396889d;

    /* renamed from: e, reason: collision with root package name */
    public String f396890e;

    /* renamed from: f, reason: collision with root package name */
    public String f396891f;

    /* renamed from: g, reason: collision with root package name */
    public String f396892g;

    /* renamed from: h, reason: collision with root package name */
    public String f396893h;

    /* renamed from: i, reason: collision with root package name */
    public String f396894i;

    /* renamed from: m, reason: collision with root package name */
    public String f396895m;

    /* renamed from: n, reason: collision with root package name */
    public int f396896n;

    /* renamed from: o, reason: collision with root package name */
    public r1 f396897o;

    /* renamed from: p, reason: collision with root package name */
    public String f396898p;

    /* renamed from: q, reason: collision with root package name */
    public String f396899q;

    /* renamed from: r, reason: collision with root package name */
    public String f396900r;

    /* renamed from: s, reason: collision with root package name */
    public int f396901s;

    /* renamed from: t, reason: collision with root package name */
    public int f396902t;

    /* renamed from: u, reason: collision with root package name */
    public String f396903u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cz)) {
            return false;
        }
        cz czVar = (cz) fVar;
        return oy0.f.a(this.BaseRequest, czVar.BaseRequest) && oy0.f.a(this.f396889d, czVar.f396889d) && oy0.f.a(this.f396890e, czVar.f396890e) && oy0.f.a(this.f396891f, czVar.f396891f) && oy0.f.a(this.f396892g, czVar.f396892g) && oy0.f.a(this.f396893h, czVar.f396893h) && oy0.f.a(this.f396894i, czVar.f396894i) && oy0.f.a(this.f396895m, czVar.f396895m) && oy0.f.a(Integer.valueOf(this.f396896n), Integer.valueOf(czVar.f396896n)) && oy0.f.a(this.f396897o, czVar.f396897o) && oy0.f.a(this.f396898p, czVar.f396898p) && oy0.f.a(this.f396899q, czVar.f396899q) && oy0.f.a(this.f396900r, czVar.f396900r) && oy0.f.a(Integer.valueOf(this.f396901s), Integer.valueOf(czVar.f396901s)) && oy0.f.a(Integer.valueOf(this.f396902t), Integer.valueOf(czVar.f396902t)) && oy0.f.a(this.f396903u, czVar.f396903u);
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
            String str = this.f396889d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f396890e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f396891f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f396892g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f396893h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f396894i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f396895m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.e(9, this.f396896n);
            r1 r1Var = this.f396897o;
            if (r1Var != null) {
                aVar.i(10, r1Var.computeSize());
                this.f396897o.writeFields(aVar);
            }
            String str8 = this.f396898p;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f396899q;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            String str10 = this.f396900r;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            aVar.e(14, this.f396901s);
            aVar.e(15, this.f396902t);
            String str11 = this.f396903u;
            if (str11 != null) {
                aVar.j(16, str11);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str12 = this.f396889d;
            if (str12 != null) {
                i17 += gl5.a.j(2, str12);
            }
            String str13 = this.f396890e;
            if (str13 != null) {
                i17 += gl5.a.j(3, str13);
            }
            String str14 = this.f396891f;
            if (str14 != null) {
                i17 += gl5.a.j(4, str14);
            }
            String str15 = this.f396892g;
            if (str15 != null) {
                i17 += gl5.a.j(5, str15);
            }
            String str16 = this.f396893h;
            if (str16 != null) {
                i17 += gl5.a.j(6, str16);
            }
            String str17 = this.f396894i;
            if (str17 != null) {
                i17 += gl5.a.j(7, str17);
            }
            String str18 = this.f396895m;
            if (str18 != null) {
                i17 += gl5.a.j(8, str18);
            }
            int iE = i17 + gl5.a.e(9, this.f396896n);
            r1 r1Var2 = this.f396897o;
            if (r1Var2 != null) {
                iE += gl5.a.i(10, r1Var2.computeSize());
            }
            String str19 = this.f396898p;
            if (str19 != null) {
                iE += gl5.a.j(11, str19);
            }
            String str20 = this.f396899q;
            if (str20 != null) {
                iE += gl5.a.j(12, str20);
            }
            String str21 = this.f396900r;
            if (str21 != null) {
                iE += gl5.a.j(13, str21);
            }
            int iE2 = iE + gl5.a.e(14, this.f396901s) + gl5.a.e(15, this.f396902t);
            String str22 = this.f396903u;
            return str22 != null ? iE2 + gl5.a.j(16, str22) : iE2;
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
        cz czVar = (cz) objArr[1];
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
                    czVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                czVar.f396889d = aVar3.k(iIntValue);
                return 0;
            case 3:
                czVar.f396890e = aVar3.k(iIntValue);
                return 0;
            case 4:
                czVar.f396891f = aVar3.k(iIntValue);
                return 0;
            case 5:
                czVar.f396892g = aVar3.k(iIntValue);
                return 0;
            case 6:
                czVar.f396893h = aVar3.k(iIntValue);
                return 0;
            case 7:
                czVar.f396894i = aVar3.k(iIntValue);
                return 0;
            case 8:
                czVar.f396895m = aVar3.k(iIntValue);
                return 0;
            case 9:
                czVar.f396896n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    r1 r1Var3 = new r1();
                    if (bArr2 != null && bArr2.length > 0) {
                        r1Var3.parseFrom(bArr2);
                    }
                    czVar.f396897o = r1Var3;
                }
                return 0;
            case 11:
                czVar.f396898p = aVar3.k(iIntValue);
                return 0;
            case 12:
                czVar.f396899q = aVar3.k(iIntValue);
                return 0;
            case 13:
                czVar.f396900r = aVar3.k(iIntValue);
                return 0;
            case 14:
                czVar.f396901s = aVar3.g(iIntValue);
                return 0;
            case 15:
                czVar.f396902t = aVar3.g(iIntValue);
                return 0;
            case 16:
                czVar.f396903u = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
