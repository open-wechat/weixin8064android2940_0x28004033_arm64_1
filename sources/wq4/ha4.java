package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ha4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f400650d;

    /* renamed from: e, reason: collision with root package name */
    public String f400651e;

    /* renamed from: f, reason: collision with root package name */
    public String f400652f;

    /* renamed from: g, reason: collision with root package name */
    public String f400653g;

    /* renamed from: h, reason: collision with root package name */
    public String f400654h;

    /* renamed from: i, reason: collision with root package name */
    public String f400655i;

    /* renamed from: m, reason: collision with root package name */
    public String f400656m;

    /* renamed from: n, reason: collision with root package name */
    public String f400657n;

    /* renamed from: o, reason: collision with root package name */
    public cq3 f400658o;

    /* renamed from: p, reason: collision with root package name */
    public int f400659p;

    /* renamed from: q, reason: collision with root package name */
    public long f400660q;

    /* renamed from: r, reason: collision with root package name */
    public String f400661r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f400662s;

    /* renamed from: t, reason: collision with root package name */
    public String f400663t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f400664u;

    /* renamed from: v, reason: collision with root package name */
    public String f400665v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ha4)) {
            return false;
        }
        ha4 ha4Var = (ha4) fVar;
        return oy0.f.a(this.BaseResponse, ha4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f400650d), Integer.valueOf(ha4Var.f400650d)) && oy0.f.a(this.f400651e, ha4Var.f400651e) && oy0.f.a(this.f400652f, ha4Var.f400652f) && oy0.f.a(this.f400653g, ha4Var.f400653g) && oy0.f.a(this.f400654h, ha4Var.f400654h) && oy0.f.a(this.f400655i, ha4Var.f400655i) && oy0.f.a(this.f400656m, ha4Var.f400656m) && oy0.f.a(this.f400657n, ha4Var.f400657n) && oy0.f.a(this.f400658o, ha4Var.f400658o) && oy0.f.a(Integer.valueOf(this.f400659p), Integer.valueOf(ha4Var.f400659p)) && oy0.f.a(Long.valueOf(this.f400660q), Long.valueOf(ha4Var.f400660q)) && oy0.f.a(this.f400661r, ha4Var.f400661r) && oy0.f.a(Boolean.valueOf(this.f400662s), Boolean.valueOf(ha4Var.f400662s)) && oy0.f.a(this.f400663t, ha4Var.f400663t) && oy0.f.a(Boolean.valueOf(this.f400664u), Boolean.valueOf(ha4Var.f400664u)) && oy0.f.a(this.f400665v, ha4Var.f400665v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f400650d);
            String str = this.f400651e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f400652f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f400653g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f400654h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f400655i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f400656m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f400657n;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            cq3 cq3Var = this.f400658o;
            if (cq3Var != null) {
                aVar.i(10, cq3Var.computeSize());
                this.f400658o.writeFields(aVar);
            }
            aVar.e(11, this.f400659p);
            aVar.h(12, this.f400660q);
            String str8 = this.f400661r;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            aVar.a(14, this.f400662s);
            String str9 = this.f400663t;
            if (str9 != null) {
                aVar.j(15, str9);
            }
            aVar.a(16, this.f400664u);
            String str10 = this.f400665v;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f400650d);
            String str11 = this.f400651e;
            if (str11 != null) {
                i17 += gl5.a.j(3, str11);
            }
            String str12 = this.f400652f;
            if (str12 != null) {
                i17 += gl5.a.j(4, str12);
            }
            String str13 = this.f400653g;
            if (str13 != null) {
                i17 += gl5.a.j(5, str13);
            }
            String str14 = this.f400654h;
            if (str14 != null) {
                i17 += gl5.a.j(6, str14);
            }
            String str15 = this.f400655i;
            if (str15 != null) {
                i17 += gl5.a.j(7, str15);
            }
            String str16 = this.f400656m;
            if (str16 != null) {
                i17 += gl5.a.j(8, str16);
            }
            String str17 = this.f400657n;
            if (str17 != null) {
                i17 += gl5.a.j(9, str17);
            }
            cq3 cq3Var2 = this.f400658o;
            if (cq3Var2 != null) {
                i17 += gl5.a.i(10, cq3Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(11, this.f400659p) + gl5.a.h(12, this.f400660q);
            String str18 = this.f400661r;
            if (str18 != null) {
                iE += gl5.a.j(13, str18);
            }
            int iA = iE + gl5.a.a(14, this.f400662s);
            String str19 = this.f400663t;
            if (str19 != null) {
                iA += gl5.a.j(15, str19);
            }
            int iA2 = iA + gl5.a.a(16, this.f400664u);
            String str20 = this.f400665v;
            return str20 != null ? iA2 + gl5.a.j(17, str20) : iA2;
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
        ha4 ha4Var = (ha4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    ha4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ha4Var.f400650d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ha4Var.f400651e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ha4Var.f400652f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ha4Var.f400653g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ha4Var.f400654h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ha4Var.f400655i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ha4Var.f400656m = aVar3.k(iIntValue);
                return 0;
            case 9:
                ha4Var.f400657n = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    cq3 cq3Var3 = new cq3();
                    if (bArr2 != null && bArr2.length > 0) {
                        cq3Var3.parseFrom(bArr2);
                    }
                    ha4Var.f400658o = cq3Var3;
                }
                return 0;
            case 11:
                ha4Var.f400659p = aVar3.g(iIntValue);
                return 0;
            case 12:
                ha4Var.f400660q = aVar3.i(iIntValue);
                return 0;
            case 13:
                ha4Var.f400661r = aVar3.k(iIntValue);
                return 0;
            case 14:
                ha4Var.f400662s = aVar3.c(iIntValue);
                return 0;
            case 15:
                ha4Var.f400663t = aVar3.k(iIntValue);
                return 0;
            case 16:
                ha4Var.f400664u = aVar3.c(iIntValue);
                return 0;
            case 17:
                ha4Var.f400665v = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
