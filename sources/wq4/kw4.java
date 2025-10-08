package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class kw4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f403510d;

    /* renamed from: e */
    public long f403511e;

    /* renamed from: f */
    public String f403512f;

    /* renamed from: g */
    public String f403513g;

    /* renamed from: h */
    public String f403514h;

    /* renamed from: i */
    public String f403515i;

    /* renamed from: m */
    public gb6 f403516m;

    /* renamed from: n */
    public cf4 f403517n;

    /* renamed from: o */
    public ec4 f403518o;

    /* renamed from: p */
    public int f403519p;

    /* renamed from: q */
    public int f403520q;

    /* renamed from: r */
    public String f403521r;

    /* renamed from: s */
    public String f403522s;

    /* renamed from: t */
    public String f403523t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kw4)) {
            return false;
        }
        kw4 kw4Var = (kw4) fVar;
        return oy0.f.a(Integer.valueOf(this.f403510d), Integer.valueOf(kw4Var.f403510d)) && oy0.f.a(Long.valueOf(this.f403511e), Long.valueOf(kw4Var.f403511e)) && oy0.f.a(this.f403512f, kw4Var.f403512f) && oy0.f.a(this.f403513g, kw4Var.f403513g) && oy0.f.a(this.f403514h, kw4Var.f403514h) && oy0.f.a(this.f403515i, kw4Var.f403515i) && oy0.f.a(this.f403516m, kw4Var.f403516m) && oy0.f.a(this.f403517n, kw4Var.f403517n) && oy0.f.a(this.f403518o, kw4Var.f403518o) && oy0.f.a(Integer.valueOf(this.f403519p), Integer.valueOf(kw4Var.f403519p)) && oy0.f.a(Integer.valueOf(this.f403520q), Integer.valueOf(kw4Var.f403520q)) && oy0.f.a(this.f403521r, kw4Var.f403521r) && oy0.f.a(this.f403522s, kw4Var.f403522s) && oy0.f.a(this.f403523t, kw4Var.f403523t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403510d);
            aVar.h(2, this.f403511e);
            String str = this.f403512f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f403513g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f403514h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f403515i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            gb6 gb6Var = this.f403516m;
            if (gb6Var != null) {
                aVar.i(7, gb6Var.computeSize());
                this.f403516m.writeFields(aVar);
            }
            cf4 cf4Var = this.f403517n;
            if (cf4Var != null) {
                aVar.i(8, cf4Var.computeSize());
                this.f403517n.writeFields(aVar);
            }
            ec4 ec4Var = this.f403518o;
            if (ec4Var != null) {
                aVar.i(9, ec4Var.computeSize());
                this.f403518o.writeFields(aVar);
            }
            aVar.e(10, this.f403519p);
            aVar.e(11, this.f403520q);
            String str5 = this.f403521r;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            String str6 = this.f403522s;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            String str7 = this.f403523t;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403510d) + 0 + gl5.a.h(2, this.f403511e);
            String str8 = this.f403512f;
            if (str8 != null) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f403513g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f403514h;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f403515i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            gb6 gb6Var2 = this.f403516m;
            if (gb6Var2 != null) {
                iE += gl5.a.i(7, gb6Var2.computeSize());
            }
            cf4 cf4Var2 = this.f403517n;
            if (cf4Var2 != null) {
                iE += gl5.a.i(8, cf4Var2.computeSize());
            }
            ec4 ec4Var2 = this.f403518o;
            if (ec4Var2 != null) {
                iE += gl5.a.i(9, ec4Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(10, this.f403519p) + gl5.a.e(11, this.f403520q);
            String str12 = this.f403521r;
            if (str12 != null) {
                iE2 += gl5.a.j(12, str12);
            }
            String str13 = this.f403522s;
            if (str13 != null) {
                iE2 += gl5.a.j(13, str13);
            }
            String str14 = this.f403523t;
            return str14 != null ? iE2 + gl5.a.j(14, str14) : iE2;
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
        kw4 kw4Var = (kw4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                kw4Var.f403510d = aVar3.g(iIntValue);
                return 0;
            case 2:
                kw4Var.f403511e = aVar3.i(iIntValue);
                return 0;
            case 3:
                kw4Var.f403512f = aVar3.k(iIntValue);
                return 0;
            case 4:
                kw4Var.f403513g = aVar3.k(iIntValue);
                return 0;
            case 5:
                kw4Var.f403514h = aVar3.k(iIntValue);
                return 0;
            case 6:
                kw4Var.f403515i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    gb6 gb6Var3 = new gb6();
                    if (bArr != null && bArr.length > 0) {
                        gb6Var3.parseFrom(bArr);
                    }
                    kw4Var.f403516m = gb6Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    cf4 cf4Var3 = new cf4();
                    if (bArr2 != null && bArr2.length > 0) {
                        cf4Var3.parseFrom(bArr2);
                    }
                    kw4Var.f403517n = cf4Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    ec4 ec4Var3 = new ec4();
                    if (bArr3 != null && bArr3.length > 0) {
                        ec4Var3.parseFrom(bArr3);
                    }
                    kw4Var.f403518o = ec4Var3;
                }
                return 0;
            case 10:
                kw4Var.f403519p = aVar3.g(iIntValue);
                return 0;
            case 11:
                kw4Var.f403520q = aVar3.g(iIntValue);
                return 0;
            case 12:
                kw4Var.f403521r = aVar3.k(iIntValue);
                return 0;
            case 13:
                kw4Var.f403522s = aVar3.k(iIntValue);
                return 0;
            case 14:
                kw4Var.f403523t = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
