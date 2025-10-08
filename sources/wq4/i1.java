package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class i1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401230d;

    /* renamed from: e, reason: collision with root package name */
    public String f401231e;

    /* renamed from: f, reason: collision with root package name */
    public int f401232f;

    /* renamed from: g, reason: collision with root package name */
    public String f401233g;

    /* renamed from: h, reason: collision with root package name */
    public String f401234h;

    /* renamed from: i, reason: collision with root package name */
    public String f401235i;

    /* renamed from: m, reason: collision with root package name */
    public int f401236m;

    /* renamed from: n, reason: collision with root package name */
    public int f401237n;

    /* renamed from: o, reason: collision with root package name */
    public int f401238o;

    /* renamed from: p, reason: collision with root package name */
    public String f401239p;

    /* renamed from: q, reason: collision with root package name */
    public int f401240q;

    /* renamed from: r, reason: collision with root package name */
    public String f401241r;

    /* renamed from: s, reason: collision with root package name */
    public String f401242s;

    /* renamed from: t, reason: collision with root package name */
    public int f401243t;

    /* renamed from: u, reason: collision with root package name */
    public String f401244u;

    /* renamed from: v, reason: collision with root package name */
    public String f401245v;

    /* renamed from: w, reason: collision with root package name */
    public int f401246w;

    /* renamed from: x, reason: collision with root package name */
    public c47 f401247x;

    /* renamed from: y, reason: collision with root package name */
    public z37 f401248y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) fVar;
        return oy0.f.a(this.f401230d, i1Var.f401230d) && oy0.f.a(this.f401231e, i1Var.f401231e) && oy0.f.a(Integer.valueOf(this.f401232f), Integer.valueOf(i1Var.f401232f)) && oy0.f.a(this.f401233g, i1Var.f401233g) && oy0.f.a(this.f401234h, i1Var.f401234h) && oy0.f.a(this.f401235i, i1Var.f401235i) && oy0.f.a(Integer.valueOf(this.f401236m), Integer.valueOf(i1Var.f401236m)) && oy0.f.a(Integer.valueOf(this.f401237n), Integer.valueOf(i1Var.f401237n)) && oy0.f.a(Integer.valueOf(this.f401238o), Integer.valueOf(i1Var.f401238o)) && oy0.f.a(this.f401239p, i1Var.f401239p) && oy0.f.a(Integer.valueOf(this.f401240q), Integer.valueOf(i1Var.f401240q)) && oy0.f.a(this.f401241r, i1Var.f401241r) && oy0.f.a(this.f401242s, i1Var.f401242s) && oy0.f.a(Integer.valueOf(this.f401243t), Integer.valueOf(i1Var.f401243t)) && oy0.f.a(this.f401244u, i1Var.f401244u) && oy0.f.a(this.f401245v, i1Var.f401245v) && oy0.f.a(Integer.valueOf(this.f401246w), Integer.valueOf(i1Var.f401246w)) && oy0.f.a(this.f401247x, i1Var.f401247x) && oy0.f.a(this.f401248y, i1Var.f401248y);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401230d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401231e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f401232f);
            String str3 = this.f401233g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f401234h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f401235i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(8, this.f401236m);
            aVar.e(9, this.f401237n);
            aVar.e(10, this.f401238o);
            String str6 = this.f401239p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.e(12, this.f401240q);
            String str7 = this.f401241r;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            String str8 = this.f401242s;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            aVar.e(15, this.f401243t);
            String str9 = this.f401244u;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            String str10 = this.f401245v;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            aVar.e(18, this.f401246w);
            c47 c47Var = this.f401247x;
            if (c47Var != null) {
                aVar.i(19, c47Var.computeSize());
                this.f401247x.writeFields(aVar);
            }
            z37 z37Var = this.f401248y;
            if (z37Var != null) {
                aVar.i(20, z37Var.computeSize());
                this.f401248y.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f401230d;
            int iJ = str11 != null ? gl5.a.j(1, str11) + 0 : 0;
            String str12 = this.f401231e;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            int iE = iJ + gl5.a.e(3, this.f401232f);
            String str13 = this.f401233g;
            if (str13 != null) {
                iE += gl5.a.j(4, str13);
            }
            String str14 = this.f401234h;
            if (str14 != null) {
                iE += gl5.a.j(5, str14);
            }
            String str15 = this.f401235i;
            if (str15 != null) {
                iE += gl5.a.j(6, str15);
            }
            int iE2 = iE + gl5.a.e(8, this.f401236m) + gl5.a.e(9, this.f401237n) + gl5.a.e(10, this.f401238o);
            String str16 = this.f401239p;
            if (str16 != null) {
                iE2 += gl5.a.j(11, str16);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f401240q);
            String str17 = this.f401241r;
            if (str17 != null) {
                iE3 += gl5.a.j(13, str17);
            }
            String str18 = this.f401242s;
            if (str18 != null) {
                iE3 += gl5.a.j(14, str18);
            }
            int iE4 = iE3 + gl5.a.e(15, this.f401243t);
            String str19 = this.f401244u;
            if (str19 != null) {
                iE4 += gl5.a.j(16, str19);
            }
            String str20 = this.f401245v;
            if (str20 != null) {
                iE4 += gl5.a.j(17, str20);
            }
            int iE5 = iE4 + gl5.a.e(18, this.f401246w);
            c47 c47Var2 = this.f401247x;
            if (c47Var2 != null) {
                iE5 += gl5.a.i(19, c47Var2.computeSize());
            }
            z37 z37Var2 = this.f401248y;
            return z37Var2 != null ? iE5 + gl5.a.i(20, z37Var2.computeSize()) : iE5;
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
        i1 i1Var = (i1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                i1Var.f401230d = aVar3.k(iIntValue);
                return 0;
            case 2:
                i1Var.f401231e = aVar3.k(iIntValue);
                return 0;
            case 3:
                i1Var.f401232f = aVar3.g(iIntValue);
                return 0;
            case 4:
                i1Var.f401233g = aVar3.k(iIntValue);
                return 0;
            case 5:
                i1Var.f401234h = aVar3.k(iIntValue);
                return 0;
            case 6:
                i1Var.f401235i = aVar3.k(iIntValue);
                return 0;
            case 7:
            default:
                return -1;
            case 8:
                i1Var.f401236m = aVar3.g(iIntValue);
                return 0;
            case 9:
                i1Var.f401237n = aVar3.g(iIntValue);
                return 0;
            case 10:
                i1Var.f401238o = aVar3.g(iIntValue);
                return 0;
            case 11:
                i1Var.f401239p = aVar3.k(iIntValue);
                return 0;
            case 12:
                i1Var.f401240q = aVar3.g(iIntValue);
                return 0;
            case 13:
                i1Var.f401241r = aVar3.k(iIntValue);
                return 0;
            case 14:
                i1Var.f401242s = aVar3.k(iIntValue);
                return 0;
            case 15:
                i1Var.f401243t = aVar3.g(iIntValue);
                return 0;
            case 16:
                i1Var.f401244u = aVar3.k(iIntValue);
                return 0;
            case 17:
                i1Var.f401245v = aVar3.k(iIntValue);
                return 0;
            case 18:
                i1Var.f401246w = aVar3.g(iIntValue);
                return 0;
            case 19:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    c47 c47Var3 = new c47();
                    if (bArr != null && bArr.length > 0) {
                        c47Var3.parseFrom(bArr);
                    }
                    i1Var.f401247x = c47Var3;
                }
                return 0;
            case 20:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    z37 z37Var3 = new z37();
                    if (bArr2 != null && bArr2.length > 0) {
                        z37Var3.parseFrom(bArr2);
                    }
                    i1Var.f401248y = z37Var3;
                }
                return 0;
        }
    }
}
