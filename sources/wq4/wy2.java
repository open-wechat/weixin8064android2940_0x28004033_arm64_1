package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class wy2 extends df5 {

    /* renamed from: d */
    public String f413834d;

    /* renamed from: e */
    public String f413835e;

    /* renamed from: f */
    public String f413836f;

    /* renamed from: g */
    public String f413837g;

    /* renamed from: h */
    public String f413838h;

    /* renamed from: i */
    public String f413839i;

    /* renamed from: m */
    public String f413840m;

    /* renamed from: n */
    public String f413841n;

    /* renamed from: o */
    public int f413842o;

    /* renamed from: p */
    public String f413843p;

    /* renamed from: q */
    public String f413844q;

    /* renamed from: r */
    public String f413845r;

    /* renamed from: s */
    public r1 f413846s;

    /* renamed from: t */
    public int f413847t;

    /* renamed from: u */
    public int f413848u;

    /* renamed from: v */
    public String f413849v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wy2)) {
            return false;
        }
        wy2 wy2Var = (wy2) fVar;
        return oy0.f.a(this.BaseRequest, wy2Var.BaseRequest) && oy0.f.a(this.f413834d, wy2Var.f413834d) && oy0.f.a(this.f413835e, wy2Var.f413835e) && oy0.f.a(this.f413836f, wy2Var.f413836f) && oy0.f.a(this.f413837g, wy2Var.f413837g) && oy0.f.a(this.f413838h, wy2Var.f413838h) && oy0.f.a(this.f413839i, wy2Var.f413839i) && oy0.f.a(this.f413840m, wy2Var.f413840m) && oy0.f.a(this.f413841n, wy2Var.f413841n) && oy0.f.a(Integer.valueOf(this.f413842o), Integer.valueOf(wy2Var.f413842o)) && oy0.f.a(this.f413843p, wy2Var.f413843p) && oy0.f.a(this.f413844q, wy2Var.f413844q) && oy0.f.a(this.f413845r, wy2Var.f413845r) && oy0.f.a(this.f413846s, wy2Var.f413846s) && oy0.f.a(Integer.valueOf(this.f413847t), Integer.valueOf(wy2Var.f413847t)) && oy0.f.a(Integer.valueOf(this.f413848u), Integer.valueOf(wy2Var.f413848u)) && oy0.f.a(this.f413849v, wy2Var.f413849v);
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
            String str = this.f413834d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f413835e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f413836f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f413837g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f413838h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f413839i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f413840m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f413841n;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            aVar.e(10, this.f413842o);
            String str9 = this.f413843p;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            String str10 = this.f413844q;
            if (str10 != null) {
                aVar.j(12, str10);
            }
            String str11 = this.f413845r;
            if (str11 != null) {
                aVar.j(13, str11);
            }
            r1 r1Var = this.f413846s;
            if (r1Var != null) {
                aVar.i(14, r1Var.computeSize());
                this.f413846s.writeFields(aVar);
            }
            aVar.e(15, this.f413847t);
            aVar.e(16, this.f413848u);
            String str12 = this.f413849v;
            if (str12 != null) {
                aVar.j(17, str12);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str13 = this.f413834d;
            if (str13 != null) {
                i17 += gl5.a.j(2, str13);
            }
            String str14 = this.f413835e;
            if (str14 != null) {
                i17 += gl5.a.j(3, str14);
            }
            String str15 = this.f413836f;
            if (str15 != null) {
                i17 += gl5.a.j(4, str15);
            }
            String str16 = this.f413837g;
            if (str16 != null) {
                i17 += gl5.a.j(5, str16);
            }
            String str17 = this.f413838h;
            if (str17 != null) {
                i17 += gl5.a.j(6, str17);
            }
            String str18 = this.f413839i;
            if (str18 != null) {
                i17 += gl5.a.j(7, str18);
            }
            String str19 = this.f413840m;
            if (str19 != null) {
                i17 += gl5.a.j(8, str19);
            }
            String str20 = this.f413841n;
            if (str20 != null) {
                i17 += gl5.a.j(9, str20);
            }
            int iE = i17 + gl5.a.e(10, this.f413842o);
            String str21 = this.f413843p;
            if (str21 != null) {
                iE += gl5.a.j(11, str21);
            }
            String str22 = this.f413844q;
            if (str22 != null) {
                iE += gl5.a.j(12, str22);
            }
            String str23 = this.f413845r;
            if (str23 != null) {
                iE += gl5.a.j(13, str23);
            }
            r1 r1Var2 = this.f413846s;
            if (r1Var2 != null) {
                iE += gl5.a.i(14, r1Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(15, this.f413847t) + gl5.a.e(16, this.f413848u);
            String str24 = this.f413849v;
            return str24 != null ? iE2 + gl5.a.j(17, str24) : iE2;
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
        wy2 wy2Var = (wy2) objArr[1];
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
                    wy2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                wy2Var.f413834d = aVar3.k(iIntValue);
                return 0;
            case 3:
                wy2Var.f413835e = aVar3.k(iIntValue);
                return 0;
            case 4:
                wy2Var.f413836f = aVar3.k(iIntValue);
                return 0;
            case 5:
                wy2Var.f413837g = aVar3.k(iIntValue);
                return 0;
            case 6:
                wy2Var.f413838h = aVar3.k(iIntValue);
                return 0;
            case 7:
                wy2Var.f413839i = aVar3.k(iIntValue);
                return 0;
            case 8:
                wy2Var.f413840m = aVar3.k(iIntValue);
                return 0;
            case 9:
                wy2Var.f413841n = aVar3.k(iIntValue);
                return 0;
            case 10:
                wy2Var.f413842o = aVar3.g(iIntValue);
                return 0;
            case 11:
                wy2Var.f413843p = aVar3.k(iIntValue);
                return 0;
            case 12:
                wy2Var.f413844q = aVar3.k(iIntValue);
                return 0;
            case 13:
                wy2Var.f413845r = aVar3.k(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    r1 r1Var3 = new r1();
                    if (bArr2 != null && bArr2.length > 0) {
                        r1Var3.parseFrom(bArr2);
                    }
                    wy2Var.f413846s = r1Var3;
                }
                return 0;
            case 15:
                wy2Var.f413847t = aVar3.g(iIntValue);
                return 0;
            case 16:
                wy2Var.f413848u = aVar3.g(iIntValue);
                return 0;
            case 17:
                wy2Var.f413849v = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
