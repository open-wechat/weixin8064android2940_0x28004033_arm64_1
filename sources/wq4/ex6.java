package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ex6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f398597d;

    /* renamed from: e, reason: collision with root package name */
    public String f398598e;

    /* renamed from: f, reason: collision with root package name */
    public int f398599f;

    /* renamed from: g, reason: collision with root package name */
    public int f398600g;

    /* renamed from: h, reason: collision with root package name */
    public String f398601h;

    /* renamed from: i, reason: collision with root package name */
    public String f398602i;

    /* renamed from: m, reason: collision with root package name */
    public String f398603m;

    /* renamed from: n, reason: collision with root package name */
    public String f398604n;

    /* renamed from: o, reason: collision with root package name */
    public int f398605o;

    /* renamed from: p, reason: collision with root package name */
    public String f398606p;

    /* renamed from: q, reason: collision with root package name */
    public String f398607q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ex6)) {
            return false;
        }
        ex6 ex6Var = (ex6) fVar;
        return oy0.f.a(this.BaseRequest, ex6Var.BaseRequest) && oy0.f.a(this.f398597d, ex6Var.f398597d) && oy0.f.a(this.f398598e, ex6Var.f398598e) && oy0.f.a(Integer.valueOf(this.f398599f), Integer.valueOf(ex6Var.f398599f)) && oy0.f.a(Integer.valueOf(this.f398600g), Integer.valueOf(ex6Var.f398600g)) && oy0.f.a(this.f398601h, ex6Var.f398601h) && oy0.f.a(this.f398602i, ex6Var.f398602i) && oy0.f.a(this.f398603m, ex6Var.f398603m) && oy0.f.a(this.f398604n, ex6Var.f398604n) && oy0.f.a(Integer.valueOf(this.f398605o), Integer.valueOf(ex6Var.f398605o)) && oy0.f.a(this.f398606p, ex6Var.f398606p) && oy0.f.a(this.f398607q, ex6Var.f398607q);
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
            String str = this.f398597d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f398598e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f398599f);
            aVar.e(5, this.f398600g);
            String str3 = this.f398601h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f398602i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f398603m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f398604n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            aVar.e(10, this.f398605o);
            String str7 = this.f398606p;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            String str8 = this.f398607q;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str9 = this.f398597d;
            if (str9 != null) {
                i17 += gl5.a.j(2, str9);
            }
            String str10 = this.f398598e;
            if (str10 != null) {
                i17 += gl5.a.j(3, str10);
            }
            int iE = i17 + gl5.a.e(4, this.f398599f) + gl5.a.e(5, this.f398600g);
            String str11 = this.f398601h;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f398602i;
            if (str12 != null) {
                iE += gl5.a.j(7, str12);
            }
            String str13 = this.f398603m;
            if (str13 != null) {
                iE += gl5.a.j(8, str13);
            }
            String str14 = this.f398604n;
            if (str14 != null) {
                iE += gl5.a.j(9, str14);
            }
            int iE2 = iE + gl5.a.e(10, this.f398605o);
            String str15 = this.f398606p;
            if (str15 != null) {
                iE2 += gl5.a.j(11, str15);
            }
            String str16 = this.f398607q;
            return str16 != null ? iE2 + gl5.a.j(12, str16) : iE2;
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
        ex6 ex6Var = (ex6) objArr[1];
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
                    ex6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ex6Var.f398597d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ex6Var.f398598e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ex6Var.f398599f = aVar3.g(iIntValue);
                return 0;
            case 5:
                ex6Var.f398600g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ex6Var.f398601h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ex6Var.f398602i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ex6Var.f398603m = aVar3.k(iIntValue);
                return 0;
            case 9:
                ex6Var.f398604n = aVar3.k(iIntValue);
                return 0;
            case 10:
                ex6Var.f398605o = aVar3.g(iIntValue);
                return 0;
            case 11:
                ex6Var.f398606p = aVar3.k(iIntValue);
                return 0;
            case 12:
                ex6Var.f398607q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
