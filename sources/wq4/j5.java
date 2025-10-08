package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class j5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402085d;

    /* renamed from: e, reason: collision with root package name */
    public String f402086e;

    /* renamed from: f, reason: collision with root package name */
    public String f402087f;

    /* renamed from: g, reason: collision with root package name */
    public String f402088g;

    /* renamed from: h, reason: collision with root package name */
    public String f402089h;

    /* renamed from: i, reason: collision with root package name */
    public String f402090i;

    /* renamed from: m, reason: collision with root package name */
    public int f402091m;

    /* renamed from: n, reason: collision with root package name */
    public String f402092n;

    /* renamed from: o, reason: collision with root package name */
    public int f402093o;

    /* renamed from: p, reason: collision with root package name */
    public String f402094p;

    /* renamed from: q, reason: collision with root package name */
    public String f402095q;

    /* renamed from: r, reason: collision with root package name */
    public g5 f402096r;

    /* renamed from: s, reason: collision with root package name */
    public String f402097s;

    /* renamed from: t, reason: collision with root package name */
    public String f402098t;

    /* renamed from: u, reason: collision with root package name */
    public long f402099u;

    /* renamed from: v, reason: collision with root package name */
    public String f402100v;

    static {
        new j5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j5 parseFrom(byte[] bArr) {
        return (j5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j5)) {
            return false;
        }
        j5 j5Var = (j5) fVar;
        return oy0.f.a(this.f402085d, j5Var.f402085d) && oy0.f.a(this.f402086e, j5Var.f402086e) && oy0.f.a(this.f402087f, j5Var.f402087f) && oy0.f.a(this.f402088g, j5Var.f402088g) && oy0.f.a(this.f402089h, j5Var.f402089h) && oy0.f.a(this.f402090i, j5Var.f402090i) && oy0.f.a(Integer.valueOf(this.f402091m), Integer.valueOf(j5Var.f402091m)) && oy0.f.a(this.f402092n, j5Var.f402092n) && oy0.f.a(Integer.valueOf(this.f402093o), Integer.valueOf(j5Var.f402093o)) && oy0.f.a(this.f402094p, j5Var.f402094p) && oy0.f.a(this.f402095q, j5Var.f402095q) && oy0.f.a(this.f402096r, j5Var.f402096r) && oy0.f.a(this.f402097s, j5Var.f402097s) && oy0.f.a(this.f402098t, j5Var.f402098t) && oy0.f.a(Long.valueOf(this.f402099u), Long.valueOf(j5Var.f402099u)) && oy0.f.a(this.f402100v, j5Var.f402100v);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402085d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402086e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f402087f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f402088g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f402089h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f402090i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(7, this.f402091m);
            String str7 = this.f402092n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.e(9, this.f402093o);
            String str8 = this.f402094p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            String str9 = this.f402095q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            g5 g5Var = this.f402096r;
            if (g5Var != null) {
                aVar.i(12, g5Var.computeSize());
                this.f402096r.writeFields(aVar);
            }
            String str10 = this.f402097s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            String str11 = this.f402098t;
            if (str11 != null) {
                aVar.j(900, str11);
            }
            aVar.h(901, this.f402099u);
            String str12 = this.f402100v;
            if (str12 != null) {
                aVar.j(com.tencent.mm.plugin.appbrand.jsapi.lbs.r0.CTRL_INDEX, str12);
            }
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f402085d;
            int iJ = str13 != null ? gl5.a.j(1, str13) + 0 : 0;
            String str14 = this.f402086e;
            if (str14 != null) {
                iJ += gl5.a.j(2, str14);
            }
            String str15 = this.f402087f;
            if (str15 != null) {
                iJ += gl5.a.j(3, str15);
            }
            String str16 = this.f402088g;
            if (str16 != null) {
                iJ += gl5.a.j(4, str16);
            }
            String str17 = this.f402089h;
            if (str17 != null) {
                iJ += gl5.a.j(5, str17);
            }
            String str18 = this.f402090i;
            if (str18 != null) {
                iJ += gl5.a.j(6, str18);
            }
            int iE = iJ + gl5.a.e(7, this.f402091m);
            String str19 = this.f402092n;
            if (str19 != null) {
                iE += gl5.a.j(8, str19);
            }
            int iE2 = iE + gl5.a.e(9, this.f402093o);
            String str20 = this.f402094p;
            if (str20 != null) {
                iE2 += gl5.a.j(10, str20);
            }
            String str21 = this.f402095q;
            if (str21 != null) {
                iE2 += gl5.a.j(11, str21);
            }
            g5 g5Var2 = this.f402096r;
            if (g5Var2 != null) {
                iE2 += gl5.a.i(12, g5Var2.computeSize());
            }
            String str22 = this.f402097s;
            if (str22 != null) {
                iE2 += gl5.a.j(13, str22);
            }
            String str23 = this.f402098t;
            if (str23 != null) {
                iE2 += gl5.a.j(900, str23);
            }
            int iH = iE2 + gl5.a.h(901, this.f402099u);
            String str24 = this.f402100v;
            return str24 != null ? iH + gl5.a.j(com.tencent.mm.plugin.appbrand.jsapi.lbs.r0.CTRL_INDEX, str24) : iH;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f402085d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f402086e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f402087f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f402088g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f402089h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f402090i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f402091m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f402092n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f402093o = aVar3.g(iIntValue);
                return 0;
            case 10:
                this.f402094p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f402095q = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    g5 g5Var3 = new g5();
                    if (bArr != null && bArr.length > 0) {
                        g5Var3.parseFrom(bArr);
                    }
                    this.f402096r = g5Var3;
                }
                return 0;
            case 13:
                this.f402097s = aVar3.k(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 900:
                        this.f402098t = aVar3.k(iIntValue);
                        return 0;
                    case 901:
                        this.f402099u = aVar3.i(iIntValue);
                        return 0;
                    case com.tencent.mm.plugin.appbrand.jsapi.lbs.r0.CTRL_INDEX /* 902 */:
                        this.f402100v = aVar3.k(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
