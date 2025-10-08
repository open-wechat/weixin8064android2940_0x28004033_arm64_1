package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class mu4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f405169d;

    /* renamed from: e, reason: collision with root package name */
    public String f405170e;

    /* renamed from: f, reason: collision with root package name */
    public String f405171f;

    /* renamed from: g, reason: collision with root package name */
    public String f405172g;

    /* renamed from: h, reason: collision with root package name */
    public String f405173h;

    /* renamed from: i, reason: collision with root package name */
    public String f405174i;

    /* renamed from: m, reason: collision with root package name */
    public String f405175m;

    /* renamed from: n, reason: collision with root package name */
    public String f405176n;

    /* renamed from: o, reason: collision with root package name */
    public int f405177o;

    /* renamed from: p, reason: collision with root package name */
    public String f405178p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mu4)) {
            return false;
        }
        mu4 mu4Var = (mu4) fVar;
        return oy0.f.a(this.BaseRequest, mu4Var.BaseRequest) && oy0.f.a(this.f405169d, mu4Var.f405169d) && oy0.f.a(this.f405170e, mu4Var.f405170e) && oy0.f.a(this.f405171f, mu4Var.f405171f) && oy0.f.a(this.f405172g, mu4Var.f405172g) && oy0.f.a(this.f405173h, mu4Var.f405173h) && oy0.f.a(this.f405174i, mu4Var.f405174i) && oy0.f.a(this.f405175m, mu4Var.f405175m) && oy0.f.a(this.f405176n, mu4Var.f405176n) && oy0.f.a(Integer.valueOf(this.f405177o), Integer.valueOf(mu4Var.f405177o)) && oy0.f.a(this.f405178p, mu4Var.f405178p);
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
            String str = this.f405169d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f405170e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f405171f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f405172g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f405173h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f405174i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f405175m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f405176n;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            aVar.e(10, this.f405177o);
            String str9 = this.f405178p;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str10 = this.f405169d;
            if (str10 != null) {
                i17 += gl5.a.j(2, str10);
            }
            String str11 = this.f405170e;
            if (str11 != null) {
                i17 += gl5.a.j(3, str11);
            }
            String str12 = this.f405171f;
            if (str12 != null) {
                i17 += gl5.a.j(4, str12);
            }
            String str13 = this.f405172g;
            if (str13 != null) {
                i17 += gl5.a.j(5, str13);
            }
            String str14 = this.f405173h;
            if (str14 != null) {
                i17 += gl5.a.j(6, str14);
            }
            String str15 = this.f405174i;
            if (str15 != null) {
                i17 += gl5.a.j(7, str15);
            }
            String str16 = this.f405175m;
            if (str16 != null) {
                i17 += gl5.a.j(8, str16);
            }
            String str17 = this.f405176n;
            if (str17 != null) {
                i17 += gl5.a.j(9, str17);
            }
            int iE = i17 + gl5.a.e(10, this.f405177o);
            String str18 = this.f405178p;
            return str18 != null ? iE + gl5.a.j(11, str18) : iE;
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
        mu4 mu4Var = (mu4) objArr[1];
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
                    mu4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                mu4Var.f405169d = aVar3.k(iIntValue);
                return 0;
            case 3:
                mu4Var.f405170e = aVar3.k(iIntValue);
                return 0;
            case 4:
                mu4Var.f405171f = aVar3.k(iIntValue);
                return 0;
            case 5:
                mu4Var.f405172g = aVar3.k(iIntValue);
                return 0;
            case 6:
                mu4Var.f405173h = aVar3.k(iIntValue);
                return 0;
            case 7:
                mu4Var.f405174i = aVar3.k(iIntValue);
                return 0;
            case 8:
                mu4Var.f405175m = aVar3.k(iIntValue);
                return 0;
            case 9:
                mu4Var.f405176n = aVar3.k(iIntValue);
                return 0;
            case 10:
                mu4Var.f405177o = aVar3.g(iIntValue);
                return 0;
            case 11:
                mu4Var.f405178p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
