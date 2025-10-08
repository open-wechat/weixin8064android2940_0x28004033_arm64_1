package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ef5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f398169d;

    /* renamed from: e, reason: collision with root package name */
    public String f398170e;

    /* renamed from: f, reason: collision with root package name */
    public String f398171f;

    /* renamed from: g, reason: collision with root package name */
    public int f398172g;

    /* renamed from: h, reason: collision with root package name */
    public int f398173h;

    /* renamed from: i, reason: collision with root package name */
    public String f398174i;

    /* renamed from: m, reason: collision with root package name */
    public int f398175m;

    /* renamed from: n, reason: collision with root package name */
    public int f398176n;

    /* renamed from: o, reason: collision with root package name */
    public String f398177o;

    /* renamed from: p, reason: collision with root package name */
    public String f398178p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398179q;

    /* renamed from: r, reason: collision with root package name */
    public int f398180r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ef5)) {
            return false;
        }
        ef5 ef5Var = (ef5) fVar;
        return oy0.f.a(this.BaseRequest, ef5Var.BaseRequest) && oy0.f.a(this.f398169d, ef5Var.f398169d) && oy0.f.a(this.f398170e, ef5Var.f398170e) && oy0.f.a(this.f398171f, ef5Var.f398171f) && oy0.f.a(Integer.valueOf(this.f398172g), Integer.valueOf(ef5Var.f398172g)) && oy0.f.a(Integer.valueOf(this.f398173h), Integer.valueOf(ef5Var.f398173h)) && oy0.f.a(this.f398174i, ef5Var.f398174i) && oy0.f.a(Integer.valueOf(this.f398175m), Integer.valueOf(ef5Var.f398175m)) && oy0.f.a(Integer.valueOf(this.f398176n), Integer.valueOf(ef5Var.f398176n)) && oy0.f.a(this.f398177o, ef5Var.f398177o) && oy0.f.a(this.f398178p, ef5Var.f398178p) && oy0.f.a(this.f398179q, ef5Var.f398179q) && oy0.f.a(Integer.valueOf(this.f398180r), Integer.valueOf(ef5Var.f398180r));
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
            String str = this.f398169d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f398170e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f398171f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f398172g);
            aVar.e(6, this.f398173h);
            String str4 = this.f398174i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f398175m);
            aVar.e(9, this.f398176n);
            String str5 = this.f398177o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f398178p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            com.tencent.mm.protobuf.g gVar = this.f398179q;
            if (gVar != null) {
                aVar.b(12, gVar);
            }
            aVar.e(13, this.f398180r);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f398169d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f398170e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f398171f;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            int iE = i17 + gl5.a.e(5, this.f398172g) + gl5.a.e(6, this.f398173h);
            String str10 = this.f398174i;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            int iE2 = iE + gl5.a.e(8, this.f398175m) + gl5.a.e(9, this.f398176n);
            String str11 = this.f398177o;
            if (str11 != null) {
                iE2 += gl5.a.j(10, str11);
            }
            String str12 = this.f398178p;
            if (str12 != null) {
                iE2 += gl5.a.j(11, str12);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f398179q;
            if (gVar2 != null) {
                iE2 += gl5.a.b(12, gVar2);
            }
            return iE2 + gl5.a.e(13, this.f398180r);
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
        ef5 ef5Var = (ef5) objArr[1];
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
                    ef5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ef5Var.f398169d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ef5Var.f398170e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ef5Var.f398171f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ef5Var.f398172g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ef5Var.f398173h = aVar3.g(iIntValue);
                return 0;
            case 7:
                ef5Var.f398174i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ef5Var.f398175m = aVar3.g(iIntValue);
                return 0;
            case 9:
                ef5Var.f398176n = aVar3.g(iIntValue);
                return 0;
            case 10:
                ef5Var.f398177o = aVar3.k(iIntValue);
                return 0;
            case 11:
                ef5Var.f398178p = aVar3.k(iIntValue);
                return 0;
            case 12:
                ef5Var.f398179q = aVar3.d(iIntValue);
                return 0;
            case 13:
                ef5Var.f398180r = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
