package o73;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o extends com.tencent.mm.protobuf.f {
    public String A;
    public com.tencent.mm.protobuf.g B;
    public final LinkedList C = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public long f317177d;

    /* renamed from: e, reason: collision with root package name */
    public int f317178e;

    /* renamed from: f, reason: collision with root package name */
    public int f317179f;

    /* renamed from: g, reason: collision with root package name */
    public long f317180g;

    /* renamed from: h, reason: collision with root package name */
    public String f317181h;

    /* renamed from: i, reason: collision with root package name */
    public String f317182i;

    /* renamed from: m, reason: collision with root package name */
    public String f317183m;

    /* renamed from: n, reason: collision with root package name */
    public String f317184n;

    /* renamed from: o, reason: collision with root package name */
    public String f317185o;

    /* renamed from: p, reason: collision with root package name */
    public long f317186p;

    /* renamed from: q, reason: collision with root package name */
    public int f317187q;

    /* renamed from: r, reason: collision with root package name */
    public int f317188r;

    /* renamed from: s, reason: collision with root package name */
    public String f317189s;

    /* renamed from: t, reason: collision with root package name */
    public int f317190t;

    /* renamed from: u, reason: collision with root package name */
    public int f317191u;

    /* renamed from: v, reason: collision with root package name */
    public int f317192v;

    /* renamed from: w, reason: collision with root package name */
    public String f317193w;

    /* renamed from: x, reason: collision with root package name */
    public String f317194x;

    /* renamed from: y, reason: collision with root package name */
    public String f317195y;

    /* renamed from: z, reason: collision with root package name */
    public int f317196z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o)) {
            return false;
        }
        o oVar = (o) fVar;
        return oy0.f.a(Long.valueOf(this.f317177d), Long.valueOf(oVar.f317177d)) && oy0.f.a(Integer.valueOf(this.f317178e), Integer.valueOf(oVar.f317178e)) && oy0.f.a(Integer.valueOf(this.f317179f), Integer.valueOf(oVar.f317179f)) && oy0.f.a(Long.valueOf(this.f317180g), Long.valueOf(oVar.f317180g)) && oy0.f.a(this.f317181h, oVar.f317181h) && oy0.f.a(this.f317182i, oVar.f317182i) && oy0.f.a(this.f317183m, oVar.f317183m) && oy0.f.a(this.f317184n, oVar.f317184n) && oy0.f.a(this.f317185o, oVar.f317185o) && oy0.f.a(Long.valueOf(this.f317186p), Long.valueOf(oVar.f317186p)) && oy0.f.a(Integer.valueOf(this.f317187q), Integer.valueOf(oVar.f317187q)) && oy0.f.a(Integer.valueOf(this.f317188r), Integer.valueOf(oVar.f317188r)) && oy0.f.a(this.f317189s, oVar.f317189s) && oy0.f.a(Integer.valueOf(this.f317190t), Integer.valueOf(oVar.f317190t)) && oy0.f.a(Integer.valueOf(this.f317191u), Integer.valueOf(oVar.f317191u)) && oy0.f.a(Integer.valueOf(this.f317192v), Integer.valueOf(oVar.f317192v)) && oy0.f.a(this.f317193w, oVar.f317193w) && oy0.f.a(this.f317194x, oVar.f317194x) && oy0.f.a(this.f317195y, oVar.f317195y) && oy0.f.a(Integer.valueOf(this.f317196z), Integer.valueOf(oVar.f317196z)) && oy0.f.a(this.A, oVar.A) && oy0.f.a(this.B, oVar.B) && oy0.f.a(this.C, oVar.C);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.C;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f317177d);
            aVar.e(2, this.f317178e);
            aVar.e(3, this.f317179f);
            aVar.h(4, this.f317180g);
            String str = this.f317181h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f317182i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f317183m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f317184n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f317185o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.h(10, this.f317186p);
            aVar.e(11, this.f317187q);
            aVar.e(12, this.f317188r);
            String str6 = this.f317189s;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            aVar.e(14, this.f317190t);
            aVar.e(15, this.f317191u);
            aVar.e(16, this.f317192v);
            String str7 = this.f317193w;
            if (str7 != null) {
                aVar.j(17, str7);
            }
            String str8 = this.f317194x;
            if (str8 != null) {
                aVar.j(18, str8);
            }
            String str9 = this.f317195y;
            if (str9 != null) {
                aVar.j(19, str9);
            }
            aVar.e(20, this.f317196z);
            String str10 = this.A;
            if (str10 != null) {
                aVar.j(21, str10);
            }
            com.tencent.mm.protobuf.g gVar = this.B;
            if (gVar != null) {
                aVar.b(22, gVar);
            }
            aVar.g(23, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f317177d) + 0 + gl5.a.e(2, this.f317178e) + gl5.a.e(3, this.f317179f) + gl5.a.h(4, this.f317180g);
            String str11 = this.f317181h;
            if (str11 != null) {
                iH += gl5.a.j(5, str11);
            }
            String str12 = this.f317182i;
            if (str12 != null) {
                iH += gl5.a.j(6, str12);
            }
            String str13 = this.f317183m;
            if (str13 != null) {
                iH += gl5.a.j(7, str13);
            }
            String str14 = this.f317184n;
            if (str14 != null) {
                iH += gl5.a.j(8, str14);
            }
            String str15 = this.f317185o;
            if (str15 != null) {
                iH += gl5.a.j(9, str15);
            }
            int iH2 = iH + gl5.a.h(10, this.f317186p) + gl5.a.e(11, this.f317187q) + gl5.a.e(12, this.f317188r);
            String str16 = this.f317189s;
            if (str16 != null) {
                iH2 += gl5.a.j(13, str16);
            }
            int iE = iH2 + gl5.a.e(14, this.f317190t) + gl5.a.e(15, this.f317191u) + gl5.a.e(16, this.f317192v);
            String str17 = this.f317193w;
            if (str17 != null) {
                iE += gl5.a.j(17, str17);
            }
            String str18 = this.f317194x;
            if (str18 != null) {
                iE += gl5.a.j(18, str18);
            }
            String str19 = this.f317195y;
            if (str19 != null) {
                iE += gl5.a.j(19, str19);
            }
            int iE2 = iE + gl5.a.e(20, this.f317196z);
            String str20 = this.A;
            if (str20 != null) {
                iE2 += gl5.a.j(21, str20);
            }
            com.tencent.mm.protobuf.g gVar2 = this.B;
            if (gVar2 != null) {
                iE2 += gl5.a.b(22, gVar2);
            }
            return iE2 + gl5.a.g(23, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        o oVar = (o) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                oVar.f317177d = aVar3.i(iIntValue);
                return 0;
            case 2:
                oVar.f317178e = aVar3.g(iIntValue);
                return 0;
            case 3:
                oVar.f317179f = aVar3.g(iIntValue);
                return 0;
            case 4:
                oVar.f317180g = aVar3.i(iIntValue);
                return 0;
            case 5:
                oVar.f317181h = aVar3.k(iIntValue);
                return 0;
            case 6:
                oVar.f317182i = aVar3.k(iIntValue);
                return 0;
            case 7:
                oVar.f317183m = aVar3.k(iIntValue);
                return 0;
            case 8:
                oVar.f317184n = aVar3.k(iIntValue);
                return 0;
            case 9:
                oVar.f317185o = aVar3.k(iIntValue);
                return 0;
            case 10:
                oVar.f317186p = aVar3.i(iIntValue);
                return 0;
            case 11:
                oVar.f317187q = aVar3.g(iIntValue);
                return 0;
            case 12:
                oVar.f317188r = aVar3.g(iIntValue);
                return 0;
            case 13:
                oVar.f317189s = aVar3.k(iIntValue);
                return 0;
            case 14:
                oVar.f317190t = aVar3.g(iIntValue);
                return 0;
            case 15:
                oVar.f317191u = aVar3.g(iIntValue);
                return 0;
            case 16:
                oVar.f317192v = aVar3.g(iIntValue);
                return 0;
            case 17:
                oVar.f317193w = aVar3.k(iIntValue);
                return 0;
            case 18:
                oVar.f317194x = aVar3.k(iIntValue);
                return 0;
            case 19:
                oVar.f317195y = aVar3.k(iIntValue);
                return 0;
            case 20:
                oVar.f317196z = aVar3.g(iIntValue);
                return 0;
            case 21:
                oVar.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                oVar.B = aVar3.d(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    a aVar4 = new a();
                    if (bArr2 != null && bArr2.length > 0) {
                        aVar4.parseFrom(bArr2);
                    }
                    oVar.C.add(aVar4);
                }
                return 0;
            default:
                return -1;
        }
    }
}
