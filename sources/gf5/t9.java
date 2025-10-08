package gf5;

/* loaded from: classes2.dex */
public class t9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f244577d;

    /* renamed from: e, reason: collision with root package name */
    public float f244578e;

    /* renamed from: f, reason: collision with root package name */
    public int f244579f;

    /* renamed from: g, reason: collision with root package name */
    public String f244580g;

    /* renamed from: h, reason: collision with root package name */
    public String f244581h;

    /* renamed from: i, reason: collision with root package name */
    public float f244582i;

    /* renamed from: m, reason: collision with root package name */
    public int f244583m;

    /* renamed from: n, reason: collision with root package name */
    public String f244584n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f244585o = new boolean[9];

    static {
        new t9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public t9 parseFrom(byte[] bArr) {
        return (t9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t9)) {
            return false;
        }
        t9 t9Var = (t9) fVar;
        return oy0.f.a(Float.valueOf(this.f244577d), Float.valueOf(t9Var.f244577d)) && oy0.f.a(Float.valueOf(this.f244578e), Float.valueOf(t9Var.f244578e)) && oy0.f.a(Integer.valueOf(this.f244579f), Integer.valueOf(t9Var.f244579f)) && oy0.f.a(this.f244580g, t9Var.f244580g) && oy0.f.a(this.f244581h, t9Var.f244581h) && oy0.f.a(Float.valueOf(this.f244582i), Float.valueOf(t9Var.f244582i)) && oy0.f.a(Integer.valueOf(this.f244583m), Integer.valueOf(t9Var.f244583m)) && oy0.f.a(this.f244584n, t9Var.f244584n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244585o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f244577d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f244578e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244579f);
            }
            String str = this.f244580g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            String str2 = this.f244581h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            if (zArr[6]) {
                aVar.d(6, this.f244582i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f244583m);
            }
            String str3 = this.f244584n;
            if (str3 != null && zArr[8]) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? 0 + gl5.a.d(1, this.f244577d) : 0;
            if (zArr[2]) {
                iD += gl5.a.d(2, this.f244578e);
            }
            if (zArr[3]) {
                iD += gl5.a.e(3, this.f244579f);
            }
            String str4 = this.f244580g;
            if (str4 != null && zArr[4]) {
                iD += gl5.a.j(4, str4);
            }
            String str5 = this.f244581h;
            if (str5 != null && zArr[5]) {
                iD += gl5.a.j(5, str5);
            }
            if (zArr[6]) {
                iD += gl5.a.d(6, this.f244582i);
            }
            if (zArr[7]) {
                iD += gl5.a.e(7, this.f244583m);
            }
            String str6 = this.f244584n;
            return (str6 == null || !zArr[8]) ? iD : iD + gl5.a.j(8, str6);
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
                this.f244577d = aVar3.f(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244578e = aVar3.f(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244579f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244580g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244581h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244582i = aVar3.f(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244583m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244584n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
