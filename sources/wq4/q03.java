package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class q03 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f407863d;

    /* renamed from: e, reason: collision with root package name */
    public String f407864e;

    /* renamed from: f, reason: collision with root package name */
    public String f407865f;

    /* renamed from: g, reason: collision with root package name */
    public int f407866g;

    /* renamed from: h, reason: collision with root package name */
    public String f407867h;

    /* renamed from: i, reason: collision with root package name */
    public int f407868i;

    /* renamed from: m, reason: collision with root package name */
    public int f407869m;

    /* renamed from: n, reason: collision with root package name */
    public String f407870n;

    /* renamed from: o, reason: collision with root package name */
    public String f407871o;

    /* renamed from: p, reason: collision with root package name */
    public String f407872p;

    /* renamed from: q, reason: collision with root package name */
    public int f407873q;

    /* renamed from: r, reason: collision with root package name */
    public String f407874r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q03)) {
            return false;
        }
        q03 q03Var = (q03) fVar;
        return oy0.f.a(this.BaseRequest, q03Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f407863d), Integer.valueOf(q03Var.f407863d)) && oy0.f.a(this.f407864e, q03Var.f407864e) && oy0.f.a(this.f407865f, q03Var.f407865f) && oy0.f.a(Integer.valueOf(this.f407866g), Integer.valueOf(q03Var.f407866g)) && oy0.f.a(this.f407867h, q03Var.f407867h) && oy0.f.a(Integer.valueOf(this.f407868i), Integer.valueOf(q03Var.f407868i)) && oy0.f.a(Integer.valueOf(this.f407869m), Integer.valueOf(q03Var.f407869m)) && oy0.f.a(this.f407870n, q03Var.f407870n) && oy0.f.a(this.f407871o, q03Var.f407871o) && oy0.f.a(this.f407872p, q03Var.f407872p) && oy0.f.a(Integer.valueOf(this.f407873q), Integer.valueOf(q03Var.f407873q)) && oy0.f.a(this.f407874r, q03Var.f407874r);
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
            aVar.e(2, this.f407863d);
            String str = this.f407864e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f407865f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f407866g);
            String str3 = this.f407867h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f407868i);
            aVar.e(8, this.f407869m);
            String str4 = this.f407870n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f407871o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f407872p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.e(12, this.f407873q);
            String str7 = this.f407874r;
            if (str7 == null) {
                return 0;
            }
            aVar.j(13, str7);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f407863d);
            String str8 = this.f407864e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f407865f;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            int iE = i17 + gl5.a.e(5, this.f407866g);
            String str10 = this.f407867h;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            int iE2 = iE + gl5.a.e(7, this.f407868i) + gl5.a.e(8, this.f407869m);
            String str11 = this.f407870n;
            if (str11 != null) {
                iE2 += gl5.a.j(9, str11);
            }
            String str12 = this.f407871o;
            if (str12 != null) {
                iE2 += gl5.a.j(10, str12);
            }
            String str13 = this.f407872p;
            if (str13 != null) {
                iE2 += gl5.a.j(11, str13);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f407873q);
            String str14 = this.f407874r;
            return str14 != null ? iE3 + gl5.a.j(13, str14) : iE3;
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
        q03 q03Var = (q03) objArr[1];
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
                    q03Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                q03Var.f407863d = aVar3.g(iIntValue);
                return 0;
            case 3:
                q03Var.f407864e = aVar3.k(iIntValue);
                return 0;
            case 4:
                q03Var.f407865f = aVar3.k(iIntValue);
                return 0;
            case 5:
                q03Var.f407866g = aVar3.g(iIntValue);
                return 0;
            case 6:
                q03Var.f407867h = aVar3.k(iIntValue);
                return 0;
            case 7:
                q03Var.f407868i = aVar3.g(iIntValue);
                return 0;
            case 8:
                q03Var.f407869m = aVar3.g(iIntValue);
                return 0;
            case 9:
                q03Var.f407870n = aVar3.k(iIntValue);
                return 0;
            case 10:
                q03Var.f407871o = aVar3.k(iIntValue);
                return 0;
            case 11:
                q03Var.f407872p = aVar3.k(iIntValue);
                return 0;
            case 12:
                q03Var.f407873q = aVar3.g(iIntValue);
                return 0;
            case 13:
                q03Var.f407874r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
