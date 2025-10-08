package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class jf0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402324d;

    /* renamed from: e, reason: collision with root package name */
    public int f402325e;

    /* renamed from: f, reason: collision with root package name */
    public int f402326f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f402327g;

    /* renamed from: h, reason: collision with root package name */
    public int f402328h;

    /* renamed from: i, reason: collision with root package name */
    public String f402329i;

    /* renamed from: m, reason: collision with root package name */
    public String f402330m;

    /* renamed from: n, reason: collision with root package name */
    public String f402331n;

    /* renamed from: o, reason: collision with root package name */
    public String f402332o;

    /* renamed from: p, reason: collision with root package name */
    public String f402333p;

    /* renamed from: q, reason: collision with root package name */
    public int f402334q;

    /* renamed from: r, reason: collision with root package name */
    public String f402335r;

    /* renamed from: s, reason: collision with root package name */
    public String f402336s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jf0)) {
            return false;
        }
        jf0 jf0Var = (jf0) fVar;
        return oy0.f.a(this.f402324d, jf0Var.f402324d) && oy0.f.a(Integer.valueOf(this.f402325e), Integer.valueOf(jf0Var.f402325e)) && oy0.f.a(Integer.valueOf(this.f402326f), Integer.valueOf(jf0Var.f402326f)) && oy0.f.a(this.f402327g, jf0Var.f402327g) && oy0.f.a(Integer.valueOf(this.f402328h), Integer.valueOf(jf0Var.f402328h)) && oy0.f.a(this.f402329i, jf0Var.f402329i) && oy0.f.a(this.f402330m, jf0Var.f402330m) && oy0.f.a(this.f402331n, jf0Var.f402331n) && oy0.f.a(this.f402332o, jf0Var.f402332o) && oy0.f.a(this.f402333p, jf0Var.f402333p) && oy0.f.a(Integer.valueOf(this.f402334q), Integer.valueOf(jf0Var.f402334q)) && oy0.f.a(this.f402335r, jf0Var.f402335r) && oy0.f.a(this.f402336s, jf0Var.f402336s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402324d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f402325e);
            aVar.e(3, this.f402326f);
            nh5 nh5Var = this.f402327g;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f402327g.writeFields(aVar);
            }
            aVar.e(5, this.f402328h);
            String str2 = this.f402329i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f402330m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f402331n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f402332o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f402333p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            aVar.e(11, this.f402334q);
            String str7 = this.f402335r;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            String str8 = this.f402336s;
            if (str8 == null) {
                return 0;
            }
            aVar.j(16, str8);
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f402324d;
            int iJ = (str9 != null ? 0 + gl5.a.j(1, str9) : 0) + gl5.a.e(2, this.f402325e) + gl5.a.e(3, this.f402326f);
            nh5 nh5Var2 = this.f402327g;
            if (nh5Var2 != null) {
                iJ += gl5.a.i(4, nh5Var2.computeSize());
            }
            int iE = iJ + gl5.a.e(5, this.f402328h);
            String str10 = this.f402329i;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f402330m;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f402331n;
            if (str12 != null) {
                iE += gl5.a.j(8, str12);
            }
            String str13 = this.f402332o;
            if (str13 != null) {
                iE += gl5.a.j(9, str13);
            }
            String str14 = this.f402333p;
            if (str14 != null) {
                iE += gl5.a.j(10, str14);
            }
            int iE2 = iE + gl5.a.e(11, this.f402334q);
            String str15 = this.f402335r;
            if (str15 != null) {
                iE2 += gl5.a.j(12, str15);
            }
            String str16 = this.f402336s;
            return str16 != null ? iE2 + gl5.a.j(16, str16) : iE2;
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
        jf0 jf0Var = (jf0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 16) {
            jf0Var.f402336s = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                jf0Var.f402324d = aVar3.k(iIntValue);
                return 0;
            case 2:
                jf0Var.f402325e = aVar3.g(iIntValue);
                return 0;
            case 3:
                jf0Var.f402326f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    jf0Var.f402327g = nh5Var3;
                }
                return 0;
            case 5:
                jf0Var.f402328h = aVar3.g(iIntValue);
                return 0;
            case 6:
                jf0Var.f402329i = aVar3.k(iIntValue);
                return 0;
            case 7:
                jf0Var.f402330m = aVar3.k(iIntValue);
                return 0;
            case 8:
                jf0Var.f402331n = aVar3.k(iIntValue);
                return 0;
            case 9:
                jf0Var.f402332o = aVar3.k(iIntValue);
                return 0;
            case 10:
                jf0Var.f402333p = aVar3.k(iIntValue);
                return 0;
            case 11:
                jf0Var.f402334q = aVar3.g(iIntValue);
                return 0;
            case 12:
                jf0Var.f402335r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
