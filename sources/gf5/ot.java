package gf5;

/* loaded from: classes2.dex */
public class ot extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243146d;

    /* renamed from: e, reason: collision with root package name */
    public long f243147e;

    /* renamed from: f, reason: collision with root package name */
    public int f243148f;

    /* renamed from: g, reason: collision with root package name */
    public int f243149g;

    /* renamed from: h, reason: collision with root package name */
    public long f243150h;

    /* renamed from: i, reason: collision with root package name */
    public int f243151i;

    /* renamed from: m, reason: collision with root package name */
    public int f243152m;

    /* renamed from: n, reason: collision with root package name */
    public String f243153n;

    /* renamed from: o, reason: collision with root package name */
    public String f243154o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f243155p = new boolean[10];

    static {
        new ot();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ot parseFrom(byte[] bArr) {
        return (ot) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ot)) {
            return false;
        }
        ot otVar = (ot) fVar;
        return oy0.f.a(Long.valueOf(this.f243146d), Long.valueOf(otVar.f243146d)) && oy0.f.a(Long.valueOf(this.f243147e), Long.valueOf(otVar.f243147e)) && oy0.f.a(Integer.valueOf(this.f243148f), Integer.valueOf(otVar.f243148f)) && oy0.f.a(Integer.valueOf(this.f243149g), Integer.valueOf(otVar.f243149g)) && oy0.f.a(Long.valueOf(this.f243150h), Long.valueOf(otVar.f243150h)) && oy0.f.a(Integer.valueOf(this.f243151i), Integer.valueOf(otVar.f243151i)) && oy0.f.a(Integer.valueOf(this.f243152m), Integer.valueOf(otVar.f243152m)) && oy0.f.a(this.f243153n, otVar.f243153n) && oy0.f.a(this.f243154o, otVar.f243154o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ot();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243155p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243146d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f243147e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243148f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243149g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f243150h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f243151i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f243152m);
            }
            String str = this.f243153n;
            if (str != null && zArr[8]) {
                aVar.j(8, str);
            }
            String str2 = this.f243154o;
            if (str2 != null && zArr[9]) {
                aVar.j(9, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f243146d) : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f243147e);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f243148f);
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f243149g);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f243150h);
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f243151i);
            }
            if (zArr[7]) {
                iH += gl5.a.e(7, this.f243152m);
            }
            String str3 = this.f243153n;
            if (str3 != null && zArr[8]) {
                iH += gl5.a.j(8, str3);
            }
            String str4 = this.f243154o;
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
                this.f243146d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243147e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243148f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243149g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243150h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243151i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243152m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243153n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243154o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
