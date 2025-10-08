package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class kx6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403573d;

    /* renamed from: e, reason: collision with root package name */
    public long f403574e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f403575f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f403576g;

    /* renamed from: h, reason: collision with root package name */
    public String f403577h;

    /* renamed from: i, reason: collision with root package name */
    public String f403578i;

    /* renamed from: m, reason: collision with root package name */
    public String f403579m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f403580n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f403581o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public int f403582p;

    /* renamed from: q, reason: collision with root package name */
    public int f403583q;

    /* renamed from: r, reason: collision with root package name */
    public String f403584r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f403585s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403586t;

    /* renamed from: u, reason: collision with root package name */
    public String f403587u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403588v;

    /* renamed from: w, reason: collision with root package name */
    public String f403589w;

    /* renamed from: x, reason: collision with root package name */
    public int f403590x;

    /* renamed from: y, reason: collision with root package name */
    public String f403591y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kx6)) {
            return false;
        }
        kx6 kx6Var = (kx6) fVar;
        return oy0.f.a(this.f403573d, kx6Var.f403573d) && oy0.f.a(Long.valueOf(this.f403574e), Long.valueOf(kx6Var.f403574e)) && oy0.f.a(Boolean.valueOf(this.f403575f), Boolean.valueOf(kx6Var.f403575f)) && oy0.f.a(Boolean.valueOf(this.f403576g), Boolean.valueOf(kx6Var.f403576g)) && oy0.f.a(this.f403577h, kx6Var.f403577h) && oy0.f.a(this.f403578i, kx6Var.f403578i) && oy0.f.a(this.f403579m, kx6Var.f403579m) && oy0.f.a(Boolean.valueOf(this.f403580n), Boolean.valueOf(kx6Var.f403580n)) && oy0.f.a(this.f403581o, kx6Var.f403581o) && oy0.f.a(Integer.valueOf(this.f403582p), Integer.valueOf(kx6Var.f403582p)) && oy0.f.a(Integer.valueOf(this.f403583q), Integer.valueOf(kx6Var.f403583q)) && oy0.f.a(this.f403584r, kx6Var.f403584r) && oy0.f.a(Boolean.valueOf(this.f403585s), Boolean.valueOf(kx6Var.f403585s)) && oy0.f.a(this.f403586t, kx6Var.f403586t) && oy0.f.a(this.f403587u, kx6Var.f403587u) && oy0.f.a(this.f403588v, kx6Var.f403588v) && oy0.f.a(this.f403589w, kx6Var.f403589w) && oy0.f.a(Integer.valueOf(this.f403590x), Integer.valueOf(kx6Var.f403590x)) && oy0.f.a(this.f403591y, kx6Var.f403591y);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403581o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403573d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f403574e);
            aVar.a(3, this.f403575f);
            aVar.a(4, this.f403576g);
            String str2 = this.f403577h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f403578i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f403579m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.a(8, this.f403580n);
            aVar.g(9, 8, linkedList);
            aVar.e(10, this.f403582p);
            aVar.e(11, this.f403583q);
            String str5 = this.f403584r;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            aVar.a(13, this.f403585s);
            com.tencent.mm.protobuf.g gVar = this.f403586t;
            if (gVar != null) {
                aVar.b(14, gVar);
            }
            String str6 = this.f403587u;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f403588v;
            if (gVar2 != null) {
                aVar.b(16, gVar2);
            }
            String str7 = this.f403589w;
            if (str7 != null) {
                aVar.j(17, str7);
            }
            aVar.e(18, this.f403590x);
            String str8 = this.f403591y;
            if (str8 != null) {
                aVar.j(19, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f403573d;
            int iJ = (str9 != null ? gl5.a.j(1, str9) + 0 : 0) + gl5.a.h(2, this.f403574e) + gl5.a.a(3, this.f403575f) + gl5.a.a(4, this.f403576g);
            String str10 = this.f403577h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            String str11 = this.f403578i;
            if (str11 != null) {
                iJ += gl5.a.j(6, str11);
            }
            String str12 = this.f403579m;
            if (str12 != null) {
                iJ += gl5.a.j(7, str12);
            }
            int iA = iJ + gl5.a.a(8, this.f403580n) + gl5.a.g(9, 8, linkedList) + gl5.a.e(10, this.f403582p) + gl5.a.e(11, this.f403583q);
            String str13 = this.f403584r;
            if (str13 != null) {
                iA += gl5.a.j(12, str13);
            }
            int iA2 = iA + gl5.a.a(13, this.f403585s);
            com.tencent.mm.protobuf.g gVar3 = this.f403586t;
            if (gVar3 != null) {
                iA2 += gl5.a.b(14, gVar3);
            }
            String str14 = this.f403587u;
            if (str14 != null) {
                iA2 += gl5.a.j(15, str14);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f403588v;
            if (gVar4 != null) {
                iA2 += gl5.a.b(16, gVar4);
            }
            String str15 = this.f403589w;
            if (str15 != null) {
                iA2 += gl5.a.j(17, str15);
            }
            int iE = iA2 + gl5.a.e(18, this.f403590x);
            String str16 = this.f403591y;
            return str16 != null ? iE + gl5.a.j(19, str16) : iE;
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
        kx6 kx6Var = (kx6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                kx6Var.f403573d = aVar3.k(iIntValue);
                return 0;
            case 2:
                kx6Var.f403574e = aVar3.i(iIntValue);
                return 0;
            case 3:
                kx6Var.f403575f = aVar3.c(iIntValue);
                return 0;
            case 4:
                kx6Var.f403576g = aVar3.c(iIntValue);
                return 0;
            case 5:
                kx6Var.f403577h = aVar3.k(iIntValue);
                return 0;
            case 6:
                kx6Var.f403578i = aVar3.k(iIntValue);
                return 0;
            case 7:
                kx6Var.f403579m = aVar3.k(iIntValue);
                return 0;
            case 8:
                kx6Var.f403580n = aVar3.c(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ix6 ix6Var = new ix6();
                    if (bArr2 != null && bArr2.length > 0) {
                        ix6Var.parseFrom(bArr2);
                    }
                    kx6Var.f403581o.add(ix6Var);
                }
                return 0;
            case 10:
                kx6Var.f403582p = aVar3.g(iIntValue);
                return 0;
            case 11:
                kx6Var.f403583q = aVar3.g(iIntValue);
                return 0;
            case 12:
                kx6Var.f403584r = aVar3.k(iIntValue);
                return 0;
            case 13:
                kx6Var.f403585s = aVar3.c(iIntValue);
                return 0;
            case 14:
                kx6Var.f403586t = aVar3.d(iIntValue);
                return 0;
            case 15:
                kx6Var.f403587u = aVar3.k(iIntValue);
                return 0;
            case 16:
                kx6Var.f403588v = aVar3.d(iIntValue);
                return 0;
            case 17:
                kx6Var.f403589w = aVar3.k(iIntValue);
                return 0;
            case 18:
                kx6Var.f403590x = aVar3.g(iIntValue);
                return 0;
            case 19:
                kx6Var.f403591y = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
