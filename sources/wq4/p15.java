package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class p15 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406960d;

    /* renamed from: f, reason: collision with root package name */
    public int f406962f;

    /* renamed from: g, reason: collision with root package name */
    public int f406963g;

    /* renamed from: h, reason: collision with root package name */
    public String f406964h;

    /* renamed from: i, reason: collision with root package name */
    public String f406965i;

    /* renamed from: m, reason: collision with root package name */
    public String f406966m;

    /* renamed from: n, reason: collision with root package name */
    public String f406967n;

    /* renamed from: o, reason: collision with root package name */
    public int f406968o;

    /* renamed from: p, reason: collision with root package name */
    public String f406969p;

    /* renamed from: q, reason: collision with root package name */
    public String f406970q;

    /* renamed from: r, reason: collision with root package name */
    public int f406971r;

    /* renamed from: s, reason: collision with root package name */
    public int f406972s;

    /* renamed from: t, reason: collision with root package name */
    public String f406973t;

    /* renamed from: u, reason: collision with root package name */
    public int f406974u;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f406961e = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public LinkedList f406975v = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p15)) {
            return false;
        }
        p15 p15Var = (p15) fVar;
        return oy0.f.a(Integer.valueOf(this.f406960d), Integer.valueOf(p15Var.f406960d)) && oy0.f.a(this.f406961e, p15Var.f406961e) && oy0.f.a(Integer.valueOf(this.f406962f), Integer.valueOf(p15Var.f406962f)) && oy0.f.a(Integer.valueOf(this.f406963g), Integer.valueOf(p15Var.f406963g)) && oy0.f.a(this.f406964h, p15Var.f406964h) && oy0.f.a(this.f406965i, p15Var.f406965i) && oy0.f.a(this.f406966m, p15Var.f406966m) && oy0.f.a(this.f406967n, p15Var.f406967n) && oy0.f.a(Integer.valueOf(this.f406968o), Integer.valueOf(p15Var.f406968o)) && oy0.f.a(this.f406969p, p15Var.f406969p) && oy0.f.a(this.f406970q, p15Var.f406970q) && oy0.f.a(Integer.valueOf(this.f406971r), Integer.valueOf(p15Var.f406971r)) && oy0.f.a(Integer.valueOf(this.f406972s), Integer.valueOf(p15Var.f406972s)) && oy0.f.a(this.f406973t, p15Var.f406973t) && oy0.f.a(Integer.valueOf(this.f406974u), Integer.valueOf(p15Var.f406974u)) && oy0.f.a(this.f406975v, p15Var.f406975v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406960d);
            aVar.g(2, 8, this.f406961e);
            aVar.e(3, this.f406962f);
            aVar.e(4, this.f406963g);
            String str = this.f406964h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f406965i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f406966m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f406967n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f406968o);
            String str5 = this.f406969p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f406970q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.e(12, this.f406971r);
            aVar.e(13, this.f406972s);
            String str7 = this.f406973t;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            aVar.e(15, this.f406974u);
            aVar.g(16, 8, this.f406975v);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406960d) + 0 + gl5.a.g(2, 8, this.f406961e) + gl5.a.e(3, this.f406962f) + gl5.a.e(4, this.f406963g);
            String str8 = this.f406964h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            String str9 = this.f406965i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f406966m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            String str11 = this.f406967n;
            if (str11 != null) {
                iE += gl5.a.j(8, str11);
            }
            int iE2 = iE + gl5.a.e(9, this.f406968o);
            String str12 = this.f406969p;
            if (str12 != null) {
                iE2 += gl5.a.j(10, str12);
            }
            String str13 = this.f406970q;
            if (str13 != null) {
                iE2 += gl5.a.j(11, str13);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f406971r) + gl5.a.e(13, this.f406972s);
            String str14 = this.f406973t;
            if (str14 != null) {
                iE3 += gl5.a.j(14, str14);
            }
            return iE3 + gl5.a.e(15, this.f406974u) + gl5.a.g(16, 8, this.f406975v);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f406961e.clear();
            this.f406975v.clear();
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
        p15 p15Var = (p15) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                p15Var.f406960d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    xt3 xt3Var = new xt3();
                    if (bArr2 != null && bArr2.length > 0) {
                        xt3Var.parseFrom(bArr2);
                    }
                    p15Var.f406961e.add(xt3Var);
                }
                return 0;
            case 3:
                p15Var.f406962f = aVar3.g(iIntValue);
                return 0;
            case 4:
                p15Var.f406963g = aVar3.g(iIntValue);
                return 0;
            case 5:
                p15Var.f406964h = aVar3.k(iIntValue);
                return 0;
            case 6:
                p15Var.f406965i = aVar3.k(iIntValue);
                return 0;
            case 7:
                p15Var.f406966m = aVar3.k(iIntValue);
                return 0;
            case 8:
                p15Var.f406967n = aVar3.k(iIntValue);
                return 0;
            case 9:
                p15Var.f406968o = aVar3.g(iIntValue);
                return 0;
            case 10:
                p15Var.f406969p = aVar3.k(iIntValue);
                return 0;
            case 11:
                p15Var.f406970q = aVar3.k(iIntValue);
                return 0;
            case 12:
                p15Var.f406971r = aVar3.g(iIntValue);
                return 0;
            case 13:
                p15Var.f406972s = aVar3.g(iIntValue);
                return 0;
            case 14:
                p15Var.f406973t = aVar3.k(iIntValue);
                return 0;
            case 15:
                p15Var.f406974u = aVar3.g(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    db0 db0Var = new db0();
                    if (bArr3 != null && bArr3.length > 0) {
                        db0Var.parseFrom(bArr3);
                    }
                    p15Var.f406975v.add(db0Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
