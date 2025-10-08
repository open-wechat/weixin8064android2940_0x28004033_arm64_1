package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class zr extends com.tencent.mm.protobuf.f {
    public int A;
    public String B;
    public long C;
    public boolean D;

    /* renamed from: d, reason: collision with root package name */
    public String f246737d;

    /* renamed from: e, reason: collision with root package name */
    public String f246738e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f246739f;

    /* renamed from: g, reason: collision with root package name */
    public int f246740g;

    /* renamed from: h, reason: collision with root package name */
    public long f246741h;

    /* renamed from: i, reason: collision with root package name */
    public long f246742i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f246743m;

    /* renamed from: n, reason: collision with root package name */
    public int f246744n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f246745o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f246746p;

    /* renamed from: q, reason: collision with root package name */
    public int f246747q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f246748r;

    /* renamed from: s, reason: collision with root package name */
    public int f246749s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f246750t;

    /* renamed from: u, reason: collision with root package name */
    public int f246751u;

    /* renamed from: v, reason: collision with root package name */
    public int f246752v;

    /* renamed from: x, reason: collision with root package name */
    public String f246754x;

    /* renamed from: y, reason: collision with root package name */
    public float f246755y;

    /* renamed from: z, reason: collision with root package name */
    public String f246756z;

    /* renamed from: w, reason: collision with root package name */
    public final LinkedList f246753w = new LinkedList();
    public final boolean[] E = new boolean[26];

    static {
        new zr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public zr parseFrom(byte[] bArr) {
        return (zr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zr)) {
            return false;
        }
        zr zrVar = (zr) fVar;
        return oy0.f.a(this.f246737d, zrVar.f246737d) && oy0.f.a(this.f246738e, zrVar.f246738e) && oy0.f.a(this.f246739f, zrVar.f246739f) && oy0.f.a(Integer.valueOf(this.f246740g), Integer.valueOf(zrVar.f246740g)) && oy0.f.a(Long.valueOf(this.f246741h), Long.valueOf(zrVar.f246741h)) && oy0.f.a(Long.valueOf(this.f246742i), Long.valueOf(zrVar.f246742i)) && oy0.f.a(Boolean.valueOf(this.f246743m), Boolean.valueOf(zrVar.f246743m)) && oy0.f.a(Integer.valueOf(this.f246744n), Integer.valueOf(zrVar.f246744n)) && oy0.f.a(Boolean.valueOf(this.f246745o), Boolean.valueOf(zrVar.f246745o)) && oy0.f.a(Boolean.valueOf(this.f246746p), Boolean.valueOf(zrVar.f246746p)) && oy0.f.a(Integer.valueOf(this.f246747q), Integer.valueOf(zrVar.f246747q)) && oy0.f.a(Boolean.valueOf(this.f246748r), Boolean.valueOf(zrVar.f246748r)) && oy0.f.a(Integer.valueOf(this.f246749s), Integer.valueOf(zrVar.f246749s)) && oy0.f.a(Boolean.valueOf(this.f246750t), Boolean.valueOf(zrVar.f246750t)) && oy0.f.a(Integer.valueOf(this.f246751u), Integer.valueOf(zrVar.f246751u)) && oy0.f.a(Integer.valueOf(this.f246752v), Integer.valueOf(zrVar.f246752v)) && oy0.f.a(this.f246753w, zrVar.f246753w) && oy0.f.a(this.f246754x, zrVar.f246754x) && oy0.f.a(Float.valueOf(this.f246755y), Float.valueOf(zrVar.f246755y)) && oy0.f.a(this.f246756z, zrVar.f246756z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(zrVar.A)) && oy0.f.a(this.B, zrVar.B) && oy0.f.a(Long.valueOf(this.C), Long.valueOf(zrVar.C)) && oy0.f.a(Boolean.valueOf(this.D), Boolean.valueOf(zrVar.D));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.E;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246737d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f246738e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f246739f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f246740g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f246741h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f246742i);
            }
            if (zArr[7]) {
                aVar.a(7, this.f246743m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f246744n);
            }
            if (zArr[9]) {
                aVar.a(9, this.f246745o);
            }
            if (zArr[10]) {
                aVar.a(10, this.f246746p);
            }
            if (zArr[12]) {
                aVar.e(12, this.f246747q);
            }
            if (zArr[13]) {
                aVar.a(13, this.f246748r);
            }
            if (zArr[14]) {
                aVar.e(14, this.f246749s);
            }
            if (zArr[15]) {
                aVar.a(15, this.f246750t);
            }
            if (zArr[16]) {
                aVar.e(16, this.f246751u);
            }
            if (zArr[17]) {
                aVar.e(17, this.f246752v);
            }
            aVar.g(18, 1, this.f246753w);
            String str3 = this.f246754x;
            if (str3 != null && zArr[19]) {
                aVar.j(19, str3);
            }
            if (zArr[20]) {
                aVar.d(20, this.f246755y);
            }
            String str4 = this.f246756z;
            if (str4 != null && zArr[21]) {
                aVar.j(21, str4);
            }
            if (zArr[22]) {
                aVar.e(22, this.A);
            }
            String str5 = this.B;
            if (str5 != null && zArr[23]) {
                aVar.j(23, str5);
            }
            if (zArr[24]) {
                aVar.h(24, this.C);
            }
            if (zArr[25]) {
                aVar.a(25, this.D);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f246737d;
            if (str6 != null && zArr[1]) {
                iE = gl5.a.j(1, str6) + 0;
            }
            String str7 = this.f246738e;
            if (str7 != null && zArr[2]) {
                iE += gl5.a.j(2, str7);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f246739f;
            if (gVar2 != null && zArr[3]) {
                iE += gl5.a.b(3, gVar2);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f246740g);
            }
            if (zArr[5]) {
                iE += gl5.a.h(5, this.f246741h);
            }
            if (zArr[6]) {
                iE += gl5.a.h(6, this.f246742i);
            }
            if (zArr[7]) {
                iE += gl5.a.a(7, this.f246743m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f246744n);
            }
            if (zArr[9]) {
                iE += gl5.a.a(9, this.f246745o);
            }
            if (zArr[10]) {
                iE += gl5.a.a(10, this.f246746p);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f246747q);
            }
            if (zArr[13]) {
                iE += gl5.a.a(13, this.f246748r);
            }
            if (zArr[14]) {
                iE += gl5.a.e(14, this.f246749s);
            }
            if (zArr[15]) {
                iE += gl5.a.a(15, this.f246750t);
            }
            if (zArr[16]) {
                iE += gl5.a.e(16, this.f246751u);
            }
            if (zArr[17]) {
                iE += gl5.a.e(17, this.f246752v);
            }
            int iG = iE + gl5.a.g(18, 1, this.f246753w);
            String str8 = this.f246754x;
            if (str8 != null && zArr[19]) {
                iG += gl5.a.j(19, str8);
            }
            if (zArr[20]) {
                iG += gl5.a.d(20, this.f246755y);
            }
            String str9 = this.f246756z;
            if (str9 != null && zArr[21]) {
                iG += gl5.a.j(21, str9);
            }
            if (zArr[22]) {
                iG += gl5.a.e(22, this.A);
            }
            String str10 = this.B;
            if (str10 != null && zArr[23]) {
                iG += gl5.a.j(23, str10);
            }
            if (zArr[24]) {
                iG += gl5.a.h(24, this.C);
            }
            return zArr[25] ? iG + gl5.a.a(25, this.D) : iG;
        }
        if (i16 == 2) {
            this.f246753w.clear();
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
                this.f246737d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246738e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246739f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246740g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246741h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246742i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246743m = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f246744n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f246745o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f246746p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
            default:
                return -1;
            case 12:
                this.f246747q = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f246748r = aVar3.c(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f246749s = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f246750t = aVar3.c(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f246751u = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f246752v = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f246753w.add(aVar3.k(iIntValue));
                zArr[18] = true;
                return 0;
            case 19:
                this.f246754x = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f246755y = aVar3.f(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.f246756z = aVar3.k(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.A = aVar3.g(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.B = aVar3.k(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.C = aVar3.i(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.D = aVar3.c(iIntValue);
                zArr[25] = true;
                return 0;
        }
    }
}
