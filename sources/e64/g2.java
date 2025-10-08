package e64;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class g2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public b0 f219105d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f219106e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public boolean f219107f;

    /* renamed from: g, reason: collision with root package name */
    public String f219108g;

    /* renamed from: h, reason: collision with root package name */
    public String f219109h;

    /* renamed from: i, reason: collision with root package name */
    public int f219110i;

    /* renamed from: m, reason: collision with root package name */
    public int f219111m;

    /* renamed from: n, reason: collision with root package name */
    public long f219112n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f219113o;

    /* renamed from: p, reason: collision with root package name */
    public String f219114p;

    /* renamed from: q, reason: collision with root package name */
    public String f219115q;

    /* renamed from: r, reason: collision with root package name */
    public String f219116r;

    /* renamed from: s, reason: collision with root package name */
    public String f219117s;

    /* renamed from: t, reason: collision with root package name */
    public long f219118t;

    /* renamed from: u, reason: collision with root package name */
    public String f219119u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) fVar;
        return oy0.f.a(this.f219105d, g2Var.f219105d) && oy0.f.a(this.f219106e, g2Var.f219106e) && oy0.f.a(Boolean.valueOf(this.f219107f), Boolean.valueOf(g2Var.f219107f)) && oy0.f.a(this.f219108g, g2Var.f219108g) && oy0.f.a(this.f219109h, g2Var.f219109h) && oy0.f.a(Integer.valueOf(this.f219110i), Integer.valueOf(g2Var.f219110i)) && oy0.f.a(Integer.valueOf(this.f219111m), Integer.valueOf(g2Var.f219111m)) && oy0.f.a(Long.valueOf(this.f219112n), Long.valueOf(g2Var.f219112n)) && oy0.f.a(Boolean.valueOf(this.f219113o), Boolean.valueOf(g2Var.f219113o)) && oy0.f.a(this.f219114p, g2Var.f219114p) && oy0.f.a(this.f219115q, g2Var.f219115q) && oy0.f.a(this.f219116r, g2Var.f219116r) && oy0.f.a(this.f219117s, g2Var.f219117s) && oy0.f.a(Long.valueOf(this.f219118t), Long.valueOf(g2Var.f219118t)) && oy0.f.a(this.f219119u, g2Var.f219119u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            b0 b0Var = this.f219105d;
            if (b0Var != null) {
                aVar.i(1, b0Var.computeSize());
                this.f219105d.writeFields(aVar);
            }
            aVar.g(2, 1, this.f219106e);
            aVar.a(3, this.f219107f);
            String str = this.f219108g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f219109h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f219110i);
            aVar.e(7, this.f219111m);
            aVar.h(8, this.f219112n);
            aVar.a(9, this.f219113o);
            String str3 = this.f219114p;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            String str4 = this.f219115q;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            String str5 = this.f219116r;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            String str6 = this.f219117s;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            aVar.h(14, this.f219118t);
            String str7 = this.f219119u;
            if (str7 != null) {
                aVar.j(15, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            b0 b0Var2 = this.f219105d;
            int i17 = (b0Var2 != null ? gl5.a.i(1, b0Var2.computeSize()) + 0 : 0) + gl5.a.g(2, 1, this.f219106e) + gl5.a.a(3, this.f219107f);
            String str8 = this.f219108g;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f219109h;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            int iE = i17 + gl5.a.e(6, this.f219110i) + gl5.a.e(7, this.f219111m) + gl5.a.h(8, this.f219112n) + gl5.a.a(9, this.f219113o);
            String str10 = this.f219114p;
            if (str10 != null) {
                iE += gl5.a.j(10, str10);
            }
            String str11 = this.f219115q;
            if (str11 != null) {
                iE += gl5.a.j(11, str11);
            }
            String str12 = this.f219116r;
            if (str12 != null) {
                iE += gl5.a.j(12, str12);
            }
            String str13 = this.f219117s;
            if (str13 != null) {
                iE += gl5.a.j(13, str13);
            }
            int iH = iE + gl5.a.h(14, this.f219118t);
            String str14 = this.f219119u;
            return str14 != null ? iH + gl5.a.j(15, str14) : iH;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f219106e.clear();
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
        g2 g2Var = (g2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    b0 b0Var3 = new b0();
                    if (bArr2 != null && bArr2.length > 0) {
                        b0Var3.parseFrom(bArr2);
                    }
                    g2Var.f219105d = b0Var3;
                }
                return 0;
            case 2:
                g2Var.f219106e.add(aVar3.k(iIntValue));
                return 0;
            case 3:
                g2Var.f219107f = aVar3.c(iIntValue);
                return 0;
            case 4:
                g2Var.f219108g = aVar3.k(iIntValue);
                return 0;
            case 5:
                g2Var.f219109h = aVar3.k(iIntValue);
                return 0;
            case 6:
                g2Var.f219110i = aVar3.g(iIntValue);
                return 0;
            case 7:
                g2Var.f219111m = aVar3.g(iIntValue);
                return 0;
            case 8:
                g2Var.f219112n = aVar3.i(iIntValue);
                return 0;
            case 9:
                g2Var.f219113o = aVar3.c(iIntValue);
                return 0;
            case 10:
                g2Var.f219114p = aVar3.k(iIntValue);
                return 0;
            case 11:
                g2Var.f219115q = aVar3.k(iIntValue);
                return 0;
            case 12:
                g2Var.f219116r = aVar3.k(iIntValue);
                return 0;
            case 13:
                g2Var.f219117s = aVar3.k(iIntValue);
                return 0;
            case 14:
                g2Var.f219118t = aVar3.i(iIntValue);
                return 0;
            case 15:
                g2Var.f219119u = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
