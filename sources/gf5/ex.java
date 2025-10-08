package gf5;

/* loaded from: classes2.dex */
public class ex extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239737d;

    /* renamed from: e, reason: collision with root package name */
    public String f239738e;

    /* renamed from: f, reason: collision with root package name */
    public String f239739f;

    /* renamed from: g, reason: collision with root package name */
    public String f239740g;

    /* renamed from: h, reason: collision with root package name */
    public long f239741h;

    /* renamed from: i, reason: collision with root package name */
    public int f239742i;

    /* renamed from: m, reason: collision with root package name */
    public String f239743m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f239744n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f239745o = new boolean[9];

    static {
        new ex();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ex parseFrom(byte[] bArr) {
        return (ex) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ex)) {
            return false;
        }
        ex exVar = (ex) fVar;
        return oy0.f.a(this.f239737d, exVar.f239737d) && oy0.f.a(this.f239738e, exVar.f239738e) && oy0.f.a(this.f239739f, exVar.f239739f) && oy0.f.a(this.f239740g, exVar.f239740g) && oy0.f.a(Long.valueOf(this.f239741h), Long.valueOf(exVar.f239741h)) && oy0.f.a(Integer.valueOf(this.f239742i), Integer.valueOf(exVar.f239742i)) && oy0.f.a(this.f239743m, exVar.f239743m) && oy0.f.a(Boolean.valueOf(this.f239744n), Boolean.valueOf(exVar.f239744n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ex();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f239745o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239737d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239738e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239739f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f239740g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            if (zArr[5]) {
                aVar.h(5, this.f239741h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f239742i);
            }
            String str5 = this.f239743m;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            if (zArr[8]) {
                aVar.a(8, this.f239744n);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f239737d;
            if (str6 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f239738e;
            if (str7 != null && zArr[2]) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f239739f;
            if (str8 != null && zArr[3]) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f239740g;
            if (str9 != null && zArr[4]) {
                iJ += gl5.a.j(4, str9);
            }
            if (zArr[5]) {
                iJ += gl5.a.h(5, this.f239741h);
            }
            if (zArr[6]) {
                iJ += gl5.a.e(6, this.f239742i);
            }
            String str10 = this.f239743m;
            if (str10 != null && zArr[7]) {
                iJ += gl5.a.j(7, str10);
            }
            return zArr[8] ? iJ + gl5.a.a(8, this.f239744n) : iJ;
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
                this.f239737d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239738e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239739f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239740g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239741h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239742i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239743m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239744n = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
