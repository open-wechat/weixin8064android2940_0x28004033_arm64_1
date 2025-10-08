package gf5;

/* loaded from: classes2.dex */
public class yw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f246475d;

    /* renamed from: e, reason: collision with root package name */
    public int f246476e;

    /* renamed from: f, reason: collision with root package name */
    public long f246477f;

    /* renamed from: g, reason: collision with root package name */
    public String f246478g;

    /* renamed from: h, reason: collision with root package name */
    public String f246479h;

    /* renamed from: i, reason: collision with root package name */
    public long f246480i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f246481m = new boolean[7];

    static {
        new yw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public yw parseFrom(byte[] bArr) {
        return (yw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yw)) {
            return false;
        }
        yw ywVar = (yw) fVar;
        return oy0.f.a(Long.valueOf(this.f246475d), Long.valueOf(ywVar.f246475d)) && oy0.f.a(Integer.valueOf(this.f246476e), Integer.valueOf(ywVar.f246476e)) && oy0.f.a(Long.valueOf(this.f246477f), Long.valueOf(ywVar.f246477f)) && oy0.f.a(this.f246478g, ywVar.f246478g) && oy0.f.a(this.f246479h, ywVar.f246479h) && oy0.f.a(Long.valueOf(this.f246480i), Long.valueOf(ywVar.f246480i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246481m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f246475d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246476e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f246477f);
            }
            String str = this.f246478g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            String str2 = this.f246479h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            if (zArr[6]) {
                aVar.h(6, this.f246480i);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f246475d) : 0;
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f246476e);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f246477f);
            }
            String str3 = this.f246478g;
            if (str3 != null && zArr[4]) {
                iH += gl5.a.j(4, str3);
            }
            String str4 = this.f246479h;
            if (str4 != null && zArr[5]) {
                iH += gl5.a.j(5, str4);
            }
            return zArr[6] ? iH + gl5.a.h(6, this.f246480i) : iH;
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
                this.f246475d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246476e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246477f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246478g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246479h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246480i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
