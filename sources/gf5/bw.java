package gf5;

/* loaded from: classes2.dex */
public class bw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f238694d;

    /* renamed from: e, reason: collision with root package name */
    public String f238695e;

    /* renamed from: f, reason: collision with root package name */
    public int f238696f;

    /* renamed from: g, reason: collision with root package name */
    public int f238697g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238698h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238699i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238700m;

    /* renamed from: n, reason: collision with root package name */
    public String f238701n;

    /* renamed from: o, reason: collision with root package name */
    public long f238702o;

    /* renamed from: p, reason: collision with root package name */
    public long f238703p;

    /* renamed from: q, reason: collision with root package name */
    public long f238704q;

    /* renamed from: r, reason: collision with root package name */
    public String f238705r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean[] f238706s = new boolean[13];

    static {
        new bw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bw parseFrom(byte[] bArr) {
        return (bw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bw)) {
            return false;
        }
        bw bwVar = (bw) fVar;
        return oy0.f.a(Integer.valueOf(this.f238694d), Integer.valueOf(bwVar.f238694d)) && oy0.f.a(this.f238695e, bwVar.f238695e) && oy0.f.a(Integer.valueOf(this.f238696f), Integer.valueOf(bwVar.f238696f)) && oy0.f.a(Integer.valueOf(this.f238697g), Integer.valueOf(bwVar.f238697g)) && oy0.f.a(this.f238698h, bwVar.f238698h) && oy0.f.a(this.f238699i, bwVar.f238699i) && oy0.f.a(this.f238700m, bwVar.f238700m) && oy0.f.a(this.f238701n, bwVar.f238701n) && oy0.f.a(Long.valueOf(this.f238702o), Long.valueOf(bwVar.f238702o)) && oy0.f.a(Long.valueOf(this.f238703p), Long.valueOf(bwVar.f238703p)) && oy0.f.a(Long.valueOf(this.f238704q), Long.valueOf(bwVar.f238704q)) && oy0.f.a(this.f238705r, bwVar.f238705r);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238706s;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238694d);
            }
            String str = this.f238695e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238696f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238697g);
            }
            com.tencent.mm.protobuf.g gVar = this.f238698h;
            if (gVar != null && zArr[5]) {
                aVar.b(5, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238699i;
            if (gVar2 != null && zArr[6]) {
                aVar.b(6, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f238700m;
            if (gVar3 != null && zArr[7]) {
                aVar.b(7, gVar3);
            }
            String str2 = this.f238701n;
            if (str2 != null && zArr[8]) {
                aVar.j(8, str2);
            }
            if (zArr[9]) {
                aVar.h(9, this.f238702o);
            }
            if (zArr[10]) {
                aVar.h(10, this.f238703p);
            }
            if (zArr[11]) {
                aVar.h(11, this.f238704q);
            }
            String str3 = this.f238705r;
            if (str3 == null || !zArr[12]) {
                return 0;
            }
            aVar.j(12, str3);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f238694d) : 0;
            String str4 = this.f238695e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f238696f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f238697g);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f238698h;
            if (gVar4 != null && zArr[5]) {
                iE += gl5.a.b(5, gVar4);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f238699i;
            if (gVar5 != null && zArr[6]) {
                iE += gl5.a.b(6, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f238700m;
            if (gVar6 != null && zArr[7]) {
                iE += gl5.a.b(7, gVar6);
            }
            String str5 = this.f238701n;
            if (str5 != null && zArr[8]) {
                iE += gl5.a.j(8, str5);
            }
            if (zArr[9]) {
                iE += gl5.a.h(9, this.f238702o);
            }
            if (zArr[10]) {
                iE += gl5.a.h(10, this.f238703p);
            }
            if (zArr[11]) {
                iE += gl5.a.h(11, this.f238704q);
            }
            String str6 = this.f238705r;
            return (str6 == null || !zArr[12]) ? iE : iE + gl5.a.j(12, str6);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f238694d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238695e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238696f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238697g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238698h = aVar3.d(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238699i = aVar3.d(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238700m = aVar3.d(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238701n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238702o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238703p = aVar3.i(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238704q = aVar3.i(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f238705r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            default:
                return -1;
        }
    }
}
