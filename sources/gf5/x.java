package gf5;

/* loaded from: classes7.dex */
public class x extends com.tencent.mm.protobuf.f {

    /* renamed from: n, reason: collision with root package name */
    public static final x f245953n = new x();

    /* renamed from: d, reason: collision with root package name */
    public long f245954d;

    /* renamed from: e, reason: collision with root package name */
    public long f245955e;

    /* renamed from: f, reason: collision with root package name */
    public float f245956f;

    /* renamed from: g, reason: collision with root package name */
    public long f245957g;

    /* renamed from: h, reason: collision with root package name */
    public long f245958h;

    /* renamed from: i, reason: collision with root package name */
    public long f245959i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f245960m = new boolean[7];

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x parseFrom(byte[] bArr) {
        return (x) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x)) {
            return false;
        }
        x xVar = (x) fVar;
        return oy0.f.a(Long.valueOf(this.f245954d), Long.valueOf(xVar.f245954d)) && oy0.f.a(Long.valueOf(this.f245955e), Long.valueOf(xVar.f245955e)) && oy0.f.a(Float.valueOf(this.f245956f), Float.valueOf(xVar.f245956f)) && oy0.f.a(Long.valueOf(this.f245957g), Long.valueOf(xVar.f245957g)) && oy0.f.a(Long.valueOf(this.f245958h), Long.valueOf(xVar.f245958h)) && oy0.f.a(Long.valueOf(this.f245959i), Long.valueOf(xVar.f245959i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245960m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f245954d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f245955e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f245956f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f245957g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f245958h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f245959i);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f245954d) : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f245955e);
            }
            if (zArr[3]) {
                iH += gl5.a.d(3, this.f245956f);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f245957g);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f245958h);
            }
            return zArr[6] ? iH + gl5.a.h(6, this.f245959i) : iH;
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
                this.f245954d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245955e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245956f = aVar3.f(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245957g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245958h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245959i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
