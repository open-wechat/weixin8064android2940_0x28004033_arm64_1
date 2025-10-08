package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class lv4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f404442d;

    /* renamed from: e, reason: collision with root package name */
    public String f404443e;

    /* renamed from: f, reason: collision with root package name */
    public String f404444f;

    /* renamed from: g, reason: collision with root package name */
    public String f404445g;

    /* renamed from: h, reason: collision with root package name */
    public String f404446h;

    /* renamed from: i, reason: collision with root package name */
    public String f404447i;

    /* renamed from: m, reason: collision with root package name */
    public String f404448m;

    /* renamed from: n, reason: collision with root package name */
    public String f404449n;

    /* renamed from: o, reason: collision with root package name */
    public int f404450o;

    /* renamed from: p, reason: collision with root package name */
    public String f404451p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lv4)) {
            return false;
        }
        lv4 lv4Var = (lv4) fVar;
        return oy0.f.a(this.BaseRequest, lv4Var.BaseRequest) && oy0.f.a(this.f404442d, lv4Var.f404442d) && oy0.f.a(this.f404443e, lv4Var.f404443e) && oy0.f.a(this.f404444f, lv4Var.f404444f) && oy0.f.a(this.f404445g, lv4Var.f404445g) && oy0.f.a(this.f404446h, lv4Var.f404446h) && oy0.f.a(this.f404447i, lv4Var.f404447i) && oy0.f.a(this.f404448m, lv4Var.f404448m) && oy0.f.a(this.f404449n, lv4Var.f404449n) && oy0.f.a(Integer.valueOf(this.f404450o), Integer.valueOf(lv4Var.f404450o)) && oy0.f.a(this.f404451p, lv4Var.f404451p);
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
            String str = this.f404442d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f404443e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f404444f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f404445g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f404446h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f404447i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f404448m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f404449n;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            aVar.e(10, this.f404450o);
            String str9 = this.f404451p;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str10 = this.f404442d;
            if (str10 != null) {
                i17 += gl5.a.j(2, str10);
            }
            String str11 = this.f404443e;
            if (str11 != null) {
                i17 += gl5.a.j(3, str11);
            }
            String str12 = this.f404444f;
            if (str12 != null) {
                i17 += gl5.a.j(4, str12);
            }
            String str13 = this.f404445g;
            if (str13 != null) {
                i17 += gl5.a.j(5, str13);
            }
            String str14 = this.f404446h;
            if (str14 != null) {
                i17 += gl5.a.j(6, str14);
            }
            String str15 = this.f404447i;
            if (str15 != null) {
                i17 += gl5.a.j(7, str15);
            }
            String str16 = this.f404448m;
            if (str16 != null) {
                i17 += gl5.a.j(8, str16);
            }
            String str17 = this.f404449n;
            if (str17 != null) {
                i17 += gl5.a.j(9, str17);
            }
            int iE = i17 + gl5.a.e(10, this.f404450o);
            String str18 = this.f404451p;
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
        lv4 lv4Var = (lv4) objArr[1];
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
                    lv4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                lv4Var.f404442d = aVar3.k(iIntValue);
                return 0;
            case 3:
                lv4Var.f404443e = aVar3.k(iIntValue);
                return 0;
            case 4:
                lv4Var.f404444f = aVar3.k(iIntValue);
                return 0;
            case 5:
                lv4Var.f404445g = aVar3.k(iIntValue);
                return 0;
            case 6:
                lv4Var.f404446h = aVar3.k(iIntValue);
                return 0;
            case 7:
                lv4Var.f404447i = aVar3.k(iIntValue);
                return 0;
            case 8:
                lv4Var.f404448m = aVar3.k(iIntValue);
                return 0;
            case 9:
                lv4Var.f404449n = aVar3.k(iIntValue);
                return 0;
            case 10:
                lv4Var.f404450o = aVar3.g(iIntValue);
                return 0;
            case 11:
                lv4Var.f404451p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
