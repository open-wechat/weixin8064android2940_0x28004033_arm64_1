package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g55 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399637d;

    /* renamed from: e, reason: collision with root package name */
    public String f399638e;

    /* renamed from: f, reason: collision with root package name */
    public int f399639f;

    /* renamed from: g, reason: collision with root package name */
    public String f399640g;

    /* renamed from: h, reason: collision with root package name */
    public int f399641h;

    /* renamed from: i, reason: collision with root package name */
    public int f399642i;

    /* renamed from: m, reason: collision with root package name */
    public String f399643m;

    /* renamed from: n, reason: collision with root package name */
    public String f399644n;

    /* renamed from: o, reason: collision with root package name */
    public String f399645o;

    /* renamed from: p, reason: collision with root package name */
    public String f399646p;

    /* renamed from: q, reason: collision with root package name */
    public String f399647q;

    /* renamed from: r, reason: collision with root package name */
    public String f399648r;

    /* renamed from: s, reason: collision with root package name */
    public String f399649s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g55)) {
            return false;
        }
        g55 g55Var = (g55) fVar;
        return oy0.f.a(this.BaseResponse, g55Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f399637d), Integer.valueOf(g55Var.f399637d)) && oy0.f.a(this.f399638e, g55Var.f399638e) && oy0.f.a(Integer.valueOf(this.f399639f), Integer.valueOf(g55Var.f399639f)) && oy0.f.a(this.f399640g, g55Var.f399640g) && oy0.f.a(Integer.valueOf(this.f399641h), Integer.valueOf(g55Var.f399641h)) && oy0.f.a(Integer.valueOf(this.f399642i), Integer.valueOf(g55Var.f399642i)) && oy0.f.a(this.f399643m, g55Var.f399643m) && oy0.f.a(this.f399644n, g55Var.f399644n) && oy0.f.a(this.f399645o, g55Var.f399645o) && oy0.f.a(this.f399646p, g55Var.f399646p) && oy0.f.a(this.f399647q, g55Var.f399647q) && oy0.f.a(this.f399648r, g55Var.f399648r) && oy0.f.a(this.f399649s, g55Var.f399649s);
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
            aVar.e(2, this.f399637d);
            String str = this.f399638e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f399639f);
            String str2 = this.f399640g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f399641h);
            aVar.e(7, this.f399642i);
            String str3 = this.f399643m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f399644n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f399645o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f399646p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            String str7 = this.f399647q;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            String str8 = this.f399648r;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            String str9 = this.f399649s;
            if (str9 != null) {
                aVar.j(15, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f399637d);
            String str10 = this.f399638e;
            if (str10 != null) {
                i17 += gl5.a.j(3, str10);
            }
            int iE = i17 + gl5.a.e(4, this.f399639f);
            String str11 = this.f399640g;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            int iE2 = iE + gl5.a.e(6, this.f399641h) + gl5.a.e(7, this.f399642i);
            String str12 = this.f399643m;
            if (str12 != null) {
                iE2 += gl5.a.j(8, str12);
            }
            String str13 = this.f399644n;
            if (str13 != null) {
                iE2 += gl5.a.j(9, str13);
            }
            String str14 = this.f399645o;
            if (str14 != null) {
                iE2 += gl5.a.j(10, str14);
            }
            String str15 = this.f399646p;
            if (str15 != null) {
                iE2 += gl5.a.j(11, str15);
            }
            String str16 = this.f399647q;
            if (str16 != null) {
                iE2 += gl5.a.j(12, str16);
            }
            String str17 = this.f399648r;
            if (str17 != null) {
                iE2 += gl5.a.j(14, str17);
            }
            String str18 = this.f399649s;
            return str18 != null ? iE2 + gl5.a.j(15, str18) : iE2;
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
        g55 g55Var = (g55) objArr[1];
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
                    g55Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                g55Var.f399637d = aVar3.g(iIntValue);
                return 0;
            case 3:
                g55Var.f399638e = aVar3.k(iIntValue);
                return 0;
            case 4:
                g55Var.f399639f = aVar3.g(iIntValue);
                return 0;
            case 5:
                g55Var.f399640g = aVar3.k(iIntValue);
                return 0;
            case 6:
                g55Var.f399641h = aVar3.g(iIntValue);
                return 0;
            case 7:
                g55Var.f399642i = aVar3.g(iIntValue);
                return 0;
            case 8:
                g55Var.f399643m = aVar3.k(iIntValue);
                return 0;
            case 9:
                g55Var.f399644n = aVar3.k(iIntValue);
                return 0;
            case 10:
                g55Var.f399645o = aVar3.k(iIntValue);
                return 0;
            case 11:
                g55Var.f399646p = aVar3.k(iIntValue);
                return 0;
            case 12:
                g55Var.f399647q = aVar3.k(iIntValue);
                return 0;
            case 13:
            default:
                return -1;
            case 14:
                g55Var.f399648r = aVar3.k(iIntValue);
                return 0;
            case 15:
                g55Var.f399649s = aVar3.k(iIntValue);
                return 0;
        }
    }
}
