package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class pz2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407800d;

    /* renamed from: e, reason: collision with root package name */
    public String f407801e;

    /* renamed from: f, reason: collision with root package name */
    public String f407802f;

    /* renamed from: g, reason: collision with root package name */
    public int f407803g;

    /* renamed from: h, reason: collision with root package name */
    public String f407804h;

    /* renamed from: i, reason: collision with root package name */
    public String f407805i;

    /* renamed from: m, reason: collision with root package name */
    public String f407806m;

    /* renamed from: n, reason: collision with root package name */
    public String f407807n;

    /* renamed from: o, reason: collision with root package name */
    public String f407808o;

    /* renamed from: p, reason: collision with root package name */
    public String f407809p;

    /* renamed from: q, reason: collision with root package name */
    public String f407810q;

    /* renamed from: r, reason: collision with root package name */
    public int f407811r;

    /* renamed from: s, reason: collision with root package name */
    public int f407812s;

    /* renamed from: t, reason: collision with root package name */
    public int f407813t;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f407814u;

    /* renamed from: v, reason: collision with root package name */
    public final LinkedList f407815v = new LinkedList();

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f407816w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pz2)) {
            return false;
        }
        pz2 pz2Var = (pz2) fVar;
        return oy0.f.a(Integer.valueOf(this.f407800d), Integer.valueOf(pz2Var.f407800d)) && oy0.f.a(this.f407801e, pz2Var.f407801e) && oy0.f.a(this.f407802f, pz2Var.f407802f) && oy0.f.a(Integer.valueOf(this.f407803g), Integer.valueOf(pz2Var.f407803g)) && oy0.f.a(this.f407804h, pz2Var.f407804h) && oy0.f.a(this.f407805i, pz2Var.f407805i) && oy0.f.a(this.f407806m, pz2Var.f407806m) && oy0.f.a(this.f407807n, pz2Var.f407807n) && oy0.f.a(this.f407808o, pz2Var.f407808o) && oy0.f.a(this.f407809p, pz2Var.f407809p) && oy0.f.a(this.f407810q, pz2Var.f407810q) && oy0.f.a(Integer.valueOf(this.f407811r), Integer.valueOf(pz2Var.f407811r)) && oy0.f.a(Integer.valueOf(this.f407812s), Integer.valueOf(pz2Var.f407812s)) && oy0.f.a(Integer.valueOf(this.f407813t), Integer.valueOf(pz2Var.f407813t)) && oy0.f.a(this.f407814u, pz2Var.f407814u) && oy0.f.a(this.f407815v, pz2Var.f407815v) && oy0.f.a(this.f407816w, pz2Var.f407816w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407815v;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407800d);
            String str = this.f407801e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f407802f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f407803g);
            String str3 = this.f407804h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f407805i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f407806m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f407807n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f407808o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f407809p;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f407810q;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            aVar.e(13, this.f407811r);
            aVar.e(14, this.f407812s);
            aVar.e(15, this.f407813t);
            com.tencent.mm.protobuf.g gVar = this.f407814u;
            if (gVar != null) {
                aVar.b(16, gVar);
            }
            aVar.g(17, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f407816w;
            if (gVar2 != null) {
                aVar.b(18, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f407800d) + 0;
            String str10 = this.f407801e;
            if (str10 != null) {
                iE += gl5.a.j(2, str10);
            }
            String str11 = this.f407802f;
            if (str11 != null) {
                iE += gl5.a.j(3, str11);
            }
            int iE2 = iE + gl5.a.e(4, this.f407803g);
            String str12 = this.f407804h;
            if (str12 != null) {
                iE2 += gl5.a.j(5, str12);
            }
            String str13 = this.f407805i;
            if (str13 != null) {
                iE2 += gl5.a.j(6, str13);
            }
            String str14 = this.f407806m;
            if (str14 != null) {
                iE2 += gl5.a.j(7, str14);
            }
            String str15 = this.f407807n;
            if (str15 != null) {
                iE2 += gl5.a.j(8, str15);
            }
            String str16 = this.f407808o;
            if (str16 != null) {
                iE2 += gl5.a.j(10, str16);
            }
            String str17 = this.f407809p;
            if (str17 != null) {
                iE2 += gl5.a.j(11, str17);
            }
            String str18 = this.f407810q;
            if (str18 != null) {
                iE2 += gl5.a.j(12, str18);
            }
            int iE3 = iE2 + gl5.a.e(13, this.f407811r) + gl5.a.e(14, this.f407812s) + gl5.a.e(15, this.f407813t);
            com.tencent.mm.protobuf.g gVar3 = this.f407814u;
            if (gVar3 != null) {
                iE3 += gl5.a.b(16, gVar3);
            }
            int iG = iE3 + gl5.a.g(17, 8, linkedList);
            com.tencent.mm.protobuf.g gVar4 = this.f407816w;
            return gVar4 != null ? iG + gl5.a.b(18, gVar4) : iG;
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
        pz2 pz2Var = (pz2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                pz2Var.f407800d = aVar3.g(iIntValue);
                return 0;
            case 2:
                pz2Var.f407801e = aVar3.k(iIntValue);
                return 0;
            case 3:
                pz2Var.f407802f = aVar3.k(iIntValue);
                return 0;
            case 4:
                pz2Var.f407803g = aVar3.g(iIntValue);
                return 0;
            case 5:
                pz2Var.f407804h = aVar3.k(iIntValue);
                return 0;
            case 6:
                pz2Var.f407805i = aVar3.k(iIntValue);
                return 0;
            case 7:
                pz2Var.f407806m = aVar3.k(iIntValue);
                return 0;
            case 8:
                pz2Var.f407807n = aVar3.k(iIntValue);
                return 0;
            case 9:
            default:
                return -1;
            case 10:
                pz2Var.f407808o = aVar3.k(iIntValue);
                return 0;
            case 11:
                pz2Var.f407809p = aVar3.k(iIntValue);
                return 0;
            case 12:
                pz2Var.f407810q = aVar3.k(iIntValue);
                return 0;
            case 13:
                pz2Var.f407811r = aVar3.g(iIntValue);
                return 0;
            case 14:
                pz2Var.f407812s = aVar3.g(iIntValue);
                return 0;
            case 15:
                pz2Var.f407813t = aVar3.g(iIntValue);
                return 0;
            case 16:
                pz2Var.f407814u = aVar3.d(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    wn3 wn3Var = new wn3();
                    if (bArr2 != null && bArr2.length > 0) {
                        wn3Var.parseFrom(bArr2);
                    }
                    pz2Var.f407815v.add(wn3Var);
                }
                return 0;
            case 18:
                pz2Var.f407816w = aVar3.d(iIntValue);
                return 0;
        }
    }
}
