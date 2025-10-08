package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class zf2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415969d;

    /* renamed from: e, reason: collision with root package name */
    public long f415970e;

    /* renamed from: f, reason: collision with root package name */
    public long f415971f;

    /* renamed from: g, reason: collision with root package name */
    public int f415972g;

    /* renamed from: h, reason: collision with root package name */
    public long f415973h;

    /* renamed from: i, reason: collision with root package name */
    public int f415974i;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f415975m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public int f415976n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f415977o;

    /* renamed from: p, reason: collision with root package name */
    public String f415978p;

    /* renamed from: q, reason: collision with root package name */
    public String f415979q;

    /* renamed from: r, reason: collision with root package name */
    public String f415980r;

    /* renamed from: s, reason: collision with root package name */
    public String f415981s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f415982t;

    /* renamed from: u, reason: collision with root package name */
    public String f415983u;

    /* renamed from: v, reason: collision with root package name */
    public String f415984v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f415985w;

    /* renamed from: x, reason: collision with root package name */
    public int f415986x;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zf2)) {
            return false;
        }
        zf2 zf2Var = (zf2) fVar;
        return oy0.f.a(this.f415969d, zf2Var.f415969d) && oy0.f.a(Long.valueOf(this.f415970e), Long.valueOf(zf2Var.f415970e)) && oy0.f.a(Long.valueOf(this.f415971f), Long.valueOf(zf2Var.f415971f)) && oy0.f.a(Integer.valueOf(this.f415972g), Integer.valueOf(zf2Var.f415972g)) && oy0.f.a(Long.valueOf(this.f415973h), Long.valueOf(zf2Var.f415973h)) && oy0.f.a(Integer.valueOf(this.f415974i), Integer.valueOf(zf2Var.f415974i)) && oy0.f.a(this.f415975m, zf2Var.f415975m) && oy0.f.a(Integer.valueOf(this.f415976n), Integer.valueOf(zf2Var.f415976n)) && oy0.f.a(Boolean.valueOf(this.f415977o), Boolean.valueOf(zf2Var.f415977o)) && oy0.f.a(this.f415978p, zf2Var.f415978p) && oy0.f.a(this.f415979q, zf2Var.f415979q) && oy0.f.a(this.f415980r, zf2Var.f415980r) && oy0.f.a(this.f415981s, zf2Var.f415981s) && oy0.f.a(Boolean.valueOf(this.f415982t), Boolean.valueOf(zf2Var.f415982t)) && oy0.f.a(this.f415983u, zf2Var.f415983u) && oy0.f.a(this.f415984v, zf2Var.f415984v) && oy0.f.a(Boolean.valueOf(this.f415985w), Boolean.valueOf(zf2Var.f415985w)) && oy0.f.a(Integer.valueOf(this.f415986x), Integer.valueOf(zf2Var.f415986x));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415975m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415969d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f415970e);
            aVar.h(3, this.f415971f);
            aVar.e(4, this.f415972g);
            aVar.h(5, this.f415973h);
            aVar.e(6, this.f415974i);
            aVar.g(7, 8, linkedList);
            aVar.e(8, this.f415976n);
            aVar.a(9, this.f415977o);
            String str2 = this.f415978p;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            String str3 = this.f415979q;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            String str4 = this.f415980r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            String str5 = this.f415981s;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            aVar.a(14, this.f415982t);
            String str6 = this.f415983u;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            String str7 = this.f415984v;
            if (str7 != null) {
                aVar.j(16, str7);
            }
            aVar.a(17, this.f415985w);
            aVar.e(18, this.f415986x);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f415969d;
            int iJ = (str8 != null ? gl5.a.j(1, str8) + 0 : 0) + gl5.a.h(2, this.f415970e) + gl5.a.h(3, this.f415971f) + gl5.a.e(4, this.f415972g) + gl5.a.h(5, this.f415973h) + gl5.a.e(6, this.f415974i) + gl5.a.g(7, 8, linkedList) + gl5.a.e(8, this.f415976n) + gl5.a.a(9, this.f415977o);
            String str9 = this.f415978p;
            if (str9 != null) {
                iJ += gl5.a.j(10, str9);
            }
            String str10 = this.f415979q;
            if (str10 != null) {
                iJ += gl5.a.j(11, str10);
            }
            String str11 = this.f415980r;
            if (str11 != null) {
                iJ += gl5.a.j(12, str11);
            }
            String str12 = this.f415981s;
            if (str12 != null) {
                iJ += gl5.a.j(13, str12);
            }
            int iA = iJ + gl5.a.a(14, this.f415982t);
            String str13 = this.f415983u;
            if (str13 != null) {
                iA += gl5.a.j(15, str13);
            }
            String str14 = this.f415984v;
            if (str14 != null) {
                iA += gl5.a.j(16, str14);
            }
            return iA + gl5.a.a(17, this.f415985w) + gl5.a.e(18, this.f415986x);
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
        zf2 zf2Var = (zf2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zf2Var.f415969d = aVar3.k(iIntValue);
                return 0;
            case 2:
                zf2Var.f415970e = aVar3.i(iIntValue);
                return 0;
            case 3:
                zf2Var.f415971f = aVar3.i(iIntValue);
                return 0;
            case 4:
                zf2Var.f415972g = aVar3.g(iIntValue);
                return 0;
            case 5:
                zf2Var.f415973h = aVar3.i(iIntValue);
                return 0;
            case 6:
                zf2Var.f415974i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    zf2 zf2Var2 = new zf2();
                    if (bArr2 != null && bArr2.length > 0) {
                        zf2Var2.parseFrom(bArr2);
                    }
                    zf2Var.f415975m.add(zf2Var2);
                }
                return 0;
            case 8:
                zf2Var.f415976n = aVar3.g(iIntValue);
                return 0;
            case 9:
                zf2Var.f415977o = aVar3.c(iIntValue);
                return 0;
            case 10:
                zf2Var.f415978p = aVar3.k(iIntValue);
                return 0;
            case 11:
                zf2Var.f415979q = aVar3.k(iIntValue);
                return 0;
            case 12:
                zf2Var.f415980r = aVar3.k(iIntValue);
                return 0;
            case 13:
                zf2Var.f415981s = aVar3.k(iIntValue);
                return 0;
            case 14:
                zf2Var.f415982t = aVar3.c(iIntValue);
                return 0;
            case 15:
                zf2Var.f415983u = aVar3.k(iIntValue);
                return 0;
            case 16:
                zf2Var.f415984v = aVar3.k(iIntValue);
                return 0;
            case 17:
                zf2Var.f415985w = aVar3.c(iIntValue);
                return 0;
            case 18:
                zf2Var.f415986x = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
