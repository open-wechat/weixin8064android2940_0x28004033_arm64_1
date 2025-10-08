package gf5;

/* loaded from: classes2.dex */
public class pl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243386d;

    /* renamed from: e, reason: collision with root package name */
    public String f243387e;

    /* renamed from: f, reason: collision with root package name */
    public int f243388f;

    /* renamed from: g, reason: collision with root package name */
    public int f243389g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f243390h;

    /* renamed from: i, reason: collision with root package name */
    public int f243391i;

    /* renamed from: m, reason: collision with root package name */
    public long f243392m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f243393n;

    /* renamed from: o, reason: collision with root package name */
    public String f243394o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f243395p = new boolean[10];

    static {
        new pl();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pl parseFrom(byte[] bArr) {
        return (pl) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pl)) {
            return false;
        }
        pl plVar = (pl) fVar;
        return oy0.f.a(Long.valueOf(this.f243386d), Long.valueOf(plVar.f243386d)) && oy0.f.a(this.f243387e, plVar.f243387e) && oy0.f.a(Integer.valueOf(this.f243388f), Integer.valueOf(plVar.f243388f)) && oy0.f.a(Integer.valueOf(this.f243389g), Integer.valueOf(plVar.f243389g)) && oy0.f.a(Boolean.valueOf(this.f243390h), Boolean.valueOf(plVar.f243390h)) && oy0.f.a(Integer.valueOf(this.f243391i), Integer.valueOf(plVar.f243391i)) && oy0.f.a(Long.valueOf(this.f243392m), Long.valueOf(plVar.f243392m)) && oy0.f.a(Boolean.valueOf(this.f243393n), Boolean.valueOf(plVar.f243393n)) && oy0.f.a(this.f243394o, plVar.f243394o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pl();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243395p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243386d);
            }
            String str = this.f243387e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243388f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243389g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f243390h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f243391i);
            }
            if (zArr[7]) {
                aVar.h(7, this.f243392m);
            }
            if (zArr[8]) {
                aVar.a(8, this.f243393n);
            }
            String str2 = this.f243394o;
            if (str2 != null && zArr[9]) {
                aVar.j(9, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f243386d) : 0;
            String str3 = this.f243387e;
            if (str3 != null && zArr[2]) {
                iH += gl5.a.j(2, str3);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f243388f);
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f243389g);
            }
            if (zArr[5]) {
                iH += gl5.a.a(5, this.f243390h);
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f243391i);
            }
            if (zArr[7]) {
                iH += gl5.a.h(7, this.f243392m);
            }
            if (zArr[8]) {
                iH += gl5.a.a(8, this.f243393n);
            }
            String str4 = this.f243394o;
            return (str4 == null || !zArr[9]) ? iH : iH + gl5.a.j(9, str4);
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
                this.f243386d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243387e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243388f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243389g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243390h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243391i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243392m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243393n = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243394o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
