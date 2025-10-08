package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class hl0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f400864d;

    /* renamed from: e */
    public int f400865e;

    /* renamed from: f */
    public String f400866f;

    /* renamed from: g */
    public String f400867g;

    /* renamed from: h */
    public int f400868h;

    /* renamed from: i */
    public String f400869i;

    /* renamed from: m */
    public String f400870m;

    /* renamed from: n */
    public int f400871n;

    /* renamed from: o */
    public String f400872o;

    /* renamed from: p */
    public String f400873p;

    /* renamed from: q */
    public String f400874q;

    /* renamed from: r */
    public int f400875r;

    /* renamed from: s */
    public boolean f400876s;

    /* renamed from: t */
    public boolean f400877t;

    /* renamed from: u */
    public LinkedList f400878u = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hl0)) {
            return false;
        }
        hl0 hl0Var = (hl0) fVar;
        return oy0.f.a(this.f400864d, hl0Var.f400864d) && oy0.f.a(Integer.valueOf(this.f400865e), Integer.valueOf(hl0Var.f400865e)) && oy0.f.a(this.f400866f, hl0Var.f400866f) && oy0.f.a(this.f400867g, hl0Var.f400867g) && oy0.f.a(Integer.valueOf(this.f400868h), Integer.valueOf(hl0Var.f400868h)) && oy0.f.a(this.f400869i, hl0Var.f400869i) && oy0.f.a(this.f400870m, hl0Var.f400870m) && oy0.f.a(Integer.valueOf(this.f400871n), Integer.valueOf(hl0Var.f400871n)) && oy0.f.a(this.f400872o, hl0Var.f400872o) && oy0.f.a(this.f400873p, hl0Var.f400873p) && oy0.f.a(this.f400874q, hl0Var.f400874q) && oy0.f.a(Integer.valueOf(this.f400875r), Integer.valueOf(hl0Var.f400875r)) && oy0.f.a(Boolean.valueOf(this.f400876s), Boolean.valueOf(hl0Var.f400876s)) && oy0.f.a(Boolean.valueOf(this.f400877t), Boolean.valueOf(hl0Var.f400877t)) && oy0.f.a(this.f400878u, hl0Var.f400878u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400864d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f400865e);
            String str2 = this.f400866f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f400867g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f400868h);
            String str4 = this.f400869i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f400870m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f400871n);
            String str6 = this.f400872o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f400873p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f400874q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            aVar.e(12, this.f400875r);
            aVar.a(13, this.f400876s);
            aVar.a(14, this.f400877t);
            aVar.g(15, 8, this.f400878u);
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f400864d;
            int iJ = (str9 != null ? gl5.a.j(1, str9) + 0 : 0) + gl5.a.e(2, this.f400865e);
            String str10 = this.f400866f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f400867g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            int iE = iJ + gl5.a.e(5, this.f400868h);
            String str12 = this.f400869i;
            if (str12 != null) {
                iE += gl5.a.j(6, str12);
            }
            String str13 = this.f400870m;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            int iE2 = iE + gl5.a.e(8, this.f400871n);
            String str14 = this.f400872o;
            if (str14 != null) {
                iE2 += gl5.a.j(9, str14);
            }
            String str15 = this.f400873p;
            if (str15 != null) {
                iE2 += gl5.a.j(10, str15);
            }
            String str16 = this.f400874q;
            if (str16 != null) {
                iE2 += gl5.a.j(11, str16);
            }
            return iE2 + gl5.a.e(12, this.f400875r) + gl5.a.a(13, this.f400876s) + gl5.a.a(14, this.f400877t) + gl5.a.g(15, 8, this.f400878u);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f400878u.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        hl0 hl0Var = (hl0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                hl0Var.f400864d = aVar3.k(iIntValue);
                return 0;
            case 2:
                hl0Var.f400865e = aVar3.g(iIntValue);
                return 0;
            case 3:
                hl0Var.f400866f = aVar3.k(iIntValue);
                return 0;
            case 4:
                hl0Var.f400867g = aVar3.k(iIntValue);
                return 0;
            case 5:
                hl0Var.f400868h = aVar3.g(iIntValue);
                return 0;
            case 6:
                hl0Var.f400869i = aVar3.k(iIntValue);
                return 0;
            case 7:
                hl0Var.f400870m = aVar3.k(iIntValue);
                return 0;
            case 8:
                hl0Var.f400871n = aVar3.g(iIntValue);
                return 0;
            case 9:
                hl0Var.f400872o = aVar3.k(iIntValue);
                return 0;
            case 10:
                hl0Var.f400873p = aVar3.k(iIntValue);
                return 0;
            case 11:
                hl0Var.f400874q = aVar3.k(iIntValue);
                return 0;
            case 12:
                hl0Var.f400875r = aVar3.g(iIntValue);
                return 0;
            case 13:
                hl0Var.f400876s = aVar3.c(iIntValue);
                return 0;
            case 14:
                hl0Var.f400877t = aVar3.c(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    gl0 gl0Var = new gl0();
                    if (bArr2 != null && bArr2.length > 0) {
                        gl0Var.parseFrom(bArr2);
                    }
                    hl0Var.f400878u.add(gl0Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
