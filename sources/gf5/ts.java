package gf5;

/* loaded from: classes2.dex */
public class ts extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244766d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f244767e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f244768f;

    /* renamed from: g, reason: collision with root package name */
    public int f244769g;

    /* renamed from: h, reason: collision with root package name */
    public int f244770h;

    /* renamed from: i, reason: collision with root package name */
    public int f244771i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f244772m = new boolean[7];

    static {
        new ts();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ts parseFrom(byte[] bArr) {
        return (ts) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ts)) {
            return false;
        }
        ts tsVar = (ts) fVar;
        return oy0.f.a(this.f244766d, tsVar.f244766d) && oy0.f.a(Boolean.valueOf(this.f244767e), Boolean.valueOf(tsVar.f244767e)) && oy0.f.a(Boolean.valueOf(this.f244768f), Boolean.valueOf(tsVar.f244768f)) && oy0.f.a(Integer.valueOf(this.f244769g), Integer.valueOf(tsVar.f244769g)) && oy0.f.a(Integer.valueOf(this.f244770h), Integer.valueOf(tsVar.f244770h)) && oy0.f.a(Integer.valueOf(this.f244771i), Integer.valueOf(tsVar.f244771i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ts();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f244772m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244766d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.a(2, this.f244767e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f244768f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f244769g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f244770h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f244771i);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f244766d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.a(2, this.f244767e);
            }
            if (zArr[3]) {
                iE += gl5.a.a(3, this.f244768f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f244769g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f244770h);
            }
            return zArr[6] ? iE + gl5.a.e(6, this.f244771i) : iE;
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
                this.f244766d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244767e = aVar3.c(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244768f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244769g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244770h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244771i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
