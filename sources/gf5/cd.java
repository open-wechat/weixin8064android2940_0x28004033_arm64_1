package gf5;

/* loaded from: classes2.dex */
public class cd extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238941d;

    /* renamed from: e, reason: collision with root package name */
    public String f238942e;

    /* renamed from: f, reason: collision with root package name */
    public String f238943f;

    /* renamed from: g, reason: collision with root package name */
    public String f238944g;

    /* renamed from: h, reason: collision with root package name */
    public int f238945h;

    /* renamed from: i, reason: collision with root package name */
    public float f238946i;

    /* renamed from: m, reason: collision with root package name */
    public int f238947m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f238948n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f238949o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238950p;

    /* renamed from: q, reason: collision with root package name */
    public String f238951q;

    /* renamed from: r, reason: collision with root package name */
    public int f238952r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f238953s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f238954t = new boolean[14];

    static {
        new cd();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cd parseFrom(byte[] bArr) {
        return (cd) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cd)) {
            return false;
        }
        cd cdVar = (cd) fVar;
        return oy0.f.a(this.f238941d, cdVar.f238941d) && oy0.f.a(this.f238942e, cdVar.f238942e) && oy0.f.a(this.f238943f, cdVar.f238943f) && oy0.f.a(this.f238944g, cdVar.f238944g) && oy0.f.a(Integer.valueOf(this.f238945h), Integer.valueOf(cdVar.f238945h)) && oy0.f.a(Float.valueOf(this.f238946i), Float.valueOf(cdVar.f238946i)) && oy0.f.a(Integer.valueOf(this.f238947m), Integer.valueOf(cdVar.f238947m)) && oy0.f.a(Boolean.valueOf(this.f238948n), Boolean.valueOf(cdVar.f238948n)) && oy0.f.a(Boolean.valueOf(this.f238949o), Boolean.valueOf(cdVar.f238949o)) && oy0.f.a(this.f238950p, cdVar.f238950p) && oy0.f.a(this.f238951q, cdVar.f238951q) && oy0.f.a(Integer.valueOf(this.f238952r), Integer.valueOf(cdVar.f238952r)) && oy0.f.a(Boolean.valueOf(this.f238953s), Boolean.valueOf(cdVar.f238953s));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238954t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238941d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f238942e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f238943f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f238944g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            if (zArr[5]) {
                aVar.e(5, this.f238945h);
            }
            if (zArr[6]) {
                aVar.d(6, this.f238946i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f238947m);
            }
            if (zArr[8]) {
                aVar.a(8, this.f238948n);
            }
            if (zArr[9]) {
                aVar.a(9, this.f238949o);
            }
            com.tencent.mm.protobuf.g gVar = this.f238950p;
            if (gVar != null && zArr[10]) {
                aVar.b(10, gVar);
            }
            String str5 = this.f238951q;
            if (str5 != null && zArr[11]) {
                aVar.j(11, str5);
            }
            if (zArr[12]) {
                aVar.e(12, this.f238952r);
            }
            if (!zArr[13]) {
                return 0;
            }
            aVar.a(13, this.f238953s);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f238941d;
            int iJ = (str6 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str6);
            String str7 = this.f238942e;
            if (str7 != null && zArr[2]) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f238943f;
            if (str8 != null && zArr[3]) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f238944g;
            if (str9 != null && zArr[4]) {
                iJ += gl5.a.j(4, str9);
            }
            if (zArr[5]) {
                iJ += gl5.a.e(5, this.f238945h);
            }
            if (zArr[6]) {
                iJ += gl5.a.d(6, this.f238946i);
            }
            if (zArr[7]) {
                iJ += gl5.a.e(7, this.f238947m);
            }
            if (zArr[8]) {
                iJ += gl5.a.a(8, this.f238948n);
            }
            if (zArr[9]) {
                iJ += gl5.a.a(9, this.f238949o);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238950p;
            if (gVar2 != null && zArr[10]) {
                iJ += gl5.a.b(10, gVar2);
            }
            String str10 = this.f238951q;
            if (str10 != null && zArr[11]) {
                iJ += gl5.a.j(11, str10);
            }
            if (zArr[12]) {
                iJ += gl5.a.e(12, this.f238952r);
            }
            return zArr[13] ? iJ + gl5.a.a(13, this.f238953s) : iJ;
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
                this.f238941d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238942e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238943f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238944g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238945h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238946i = aVar3.f(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238947m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238948n = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238949o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238950p = aVar3.d(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238951q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f238952r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f238953s = aVar3.c(iIntValue);
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
