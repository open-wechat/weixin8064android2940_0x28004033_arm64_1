package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class bi6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f395584d;

    /* renamed from: e, reason: collision with root package name */
    public String f395585e;

    /* renamed from: f, reason: collision with root package name */
    public int f395586f;

    /* renamed from: g, reason: collision with root package name */
    public int f395587g;

    /* renamed from: h, reason: collision with root package name */
    public String f395588h;

    /* renamed from: i, reason: collision with root package name */
    public int f395589i;

    /* renamed from: m, reason: collision with root package name */
    public int f395590m;

    /* renamed from: n, reason: collision with root package name */
    public nh5 f395591n;

    /* renamed from: o, reason: collision with root package name */
    public int f395592o;

    /* renamed from: p, reason: collision with root package name */
    public int f395593p;

    /* renamed from: q, reason: collision with root package name */
    public String f395594q;

    /* renamed from: r, reason: collision with root package name */
    public int f395595r;

    /* renamed from: s, reason: collision with root package name */
    public int f395596s;

    /* renamed from: t, reason: collision with root package name */
    public int f395597t;

    /* renamed from: u, reason: collision with root package name */
    public long f395598u;

    /* renamed from: v, reason: collision with root package name */
    public int f395599v;

    /* renamed from: w, reason: collision with root package name */
    public String f395600w;

    /* renamed from: x, reason: collision with root package name */
    public String f395601x;

    /* renamed from: y, reason: collision with root package name */
    public String f395602y;

    /* renamed from: z, reason: collision with root package name */
    public String f395603z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bi6)) {
            return false;
        }
        bi6 bi6Var = (bi6) fVar;
        return oy0.f.a(this.f395584d, bi6Var.f395584d) && oy0.f.a(this.f395585e, bi6Var.f395585e) && oy0.f.a(Integer.valueOf(this.f395586f), Integer.valueOf(bi6Var.f395586f)) && oy0.f.a(Integer.valueOf(this.f395587g), Integer.valueOf(bi6Var.f395587g)) && oy0.f.a(this.f395588h, bi6Var.f395588h) && oy0.f.a(Integer.valueOf(this.f395589i), Integer.valueOf(bi6Var.f395589i)) && oy0.f.a(Integer.valueOf(this.f395590m), Integer.valueOf(bi6Var.f395590m)) && oy0.f.a(this.f395591n, bi6Var.f395591n) && oy0.f.a(Integer.valueOf(this.f395592o), Integer.valueOf(bi6Var.f395592o)) && oy0.f.a(this.BaseRequest, bi6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f395593p), Integer.valueOf(bi6Var.f395593p)) && oy0.f.a(this.f395594q, bi6Var.f395594q) && oy0.f.a(Integer.valueOf(this.f395595r), Integer.valueOf(bi6Var.f395595r)) && oy0.f.a(Integer.valueOf(this.f395596s), Integer.valueOf(bi6Var.f395596s)) && oy0.f.a(Integer.valueOf(this.f395597t), Integer.valueOf(bi6Var.f395597t)) && oy0.f.a(Long.valueOf(this.f395598u), Long.valueOf(bi6Var.f395598u)) && oy0.f.a(Integer.valueOf(this.f395599v), Integer.valueOf(bi6Var.f395599v)) && oy0.f.a(this.f395600w, bi6Var.f395600w) && oy0.f.a(this.f395601x, bi6Var.f395601x) && oy0.f.a(this.f395602y, bi6Var.f395602y) && oy0.f.a(this.f395603z, bi6Var.f395603z);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395584d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395585e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f395586f);
            aVar.e(4, this.f395587g);
            String str3 = this.f395588h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f395589i);
            aVar.e(7, this.f395590m);
            nh5 nh5Var = this.f395591n;
            if (nh5Var != null) {
                aVar.i(8, nh5Var.computeSize());
                this.f395591n.writeFields(aVar);
            }
            aVar.e(9, this.f395592o);
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(10, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(11, this.f395593p);
            String str4 = this.f395594q;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            aVar.e(13, this.f395595r);
            aVar.e(14, this.f395596s);
            aVar.e(15, this.f395597t);
            aVar.h(16, this.f395598u);
            aVar.e(17, this.f395599v);
            String str5 = this.f395600w;
            if (str5 != null) {
                aVar.j(19, str5);
            }
            String str6 = this.f395601x;
            if (str6 != null) {
                aVar.j(20, str6);
            }
            String str7 = this.f395602y;
            if (str7 != null) {
                aVar.j(21, str7);
            }
            String str8 = this.f395603z;
            if (str8 != null) {
                aVar.j(24, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f395584d;
            int iJ = str9 != null ? gl5.a.j(1, str9) + 0 : 0;
            String str10 = this.f395585e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            int iE = iJ + gl5.a.e(3, this.f395586f) + gl5.a.e(4, this.f395587g);
            String str11 = this.f395588h;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            int iE2 = iE + gl5.a.e(6, this.f395589i) + gl5.a.e(7, this.f395590m);
            nh5 nh5Var2 = this.f395591n;
            if (nh5Var2 != null) {
                iE2 += gl5.a.i(8, nh5Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(9, this.f395592o);
            jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null) {
                iE3 += gl5.a.i(10, jdVar2.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(11, this.f395593p);
            String str12 = this.f395594q;
            if (str12 != null) {
                iE4 += gl5.a.j(12, str12);
            }
            int iE5 = iE4 + gl5.a.e(13, this.f395595r) + gl5.a.e(14, this.f395596s) + gl5.a.e(15, this.f395597t) + gl5.a.h(16, this.f395598u) + gl5.a.e(17, this.f395599v);
            String str13 = this.f395600w;
            if (str13 != null) {
                iE5 += gl5.a.j(19, str13);
            }
            String str14 = this.f395601x;
            if (str14 != null) {
                iE5 += gl5.a.j(20, str14);
            }
            String str15 = this.f395602y;
            if (str15 != null) {
                iE5 += gl5.a.j(21, str15);
            }
            String str16 = this.f395603z;
            return str16 != null ? iE5 + gl5.a.j(24, str16) : iE5;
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
        bi6 bi6Var = (bi6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bi6Var.f395584d = aVar3.k(iIntValue);
                return 0;
            case 2:
                bi6Var.f395585e = aVar3.k(iIntValue);
                return 0;
            case 3:
                bi6Var.f395586f = aVar3.g(iIntValue);
                return 0;
            case 4:
                bi6Var.f395587g = aVar3.g(iIntValue);
                return 0;
            case 5:
                bi6Var.f395588h = aVar3.k(iIntValue);
                return 0;
            case 6:
                bi6Var.f395589i = aVar3.g(iIntValue);
                return 0;
            case 7:
                bi6Var.f395590m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    bi6Var.f395591n = nh5Var3;
                }
                return 0;
            case 9:
                bi6Var.f395592o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    bi6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 11:
                bi6Var.f395593p = aVar3.g(iIntValue);
                return 0;
            case 12:
                bi6Var.f395594q = aVar3.k(iIntValue);
                return 0;
            case 13:
                bi6Var.f395595r = aVar3.g(iIntValue);
                return 0;
            case 14:
                bi6Var.f395596s = aVar3.g(iIntValue);
                return 0;
            case 15:
                bi6Var.f395597t = aVar3.g(iIntValue);
                return 0;
            case 16:
                bi6Var.f395598u = aVar3.i(iIntValue);
                return 0;
            case 17:
                bi6Var.f395599v = aVar3.g(iIntValue);
                return 0;
            case 18:
            case 22:
            case 23:
            default:
                return -1;
            case 19:
                bi6Var.f395600w = aVar3.k(iIntValue);
                return 0;
            case 20:
                bi6Var.f395601x = aVar3.k(iIntValue);
                return 0;
            case 21:
                bi6Var.f395602y = aVar3.k(iIntValue);
                return 0;
            case 24:
                bi6Var.f395603z = aVar3.k(iIntValue);
                return 0;
        }
    }
}
