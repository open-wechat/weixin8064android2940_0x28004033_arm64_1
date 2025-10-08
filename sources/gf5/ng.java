package gf5;

/* loaded from: classes2.dex */
public class ng extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242774d;

    /* renamed from: e, reason: collision with root package name */
    public String f242775e;

    /* renamed from: f, reason: collision with root package name */
    public int f242776f;

    /* renamed from: g, reason: collision with root package name */
    public float f242777g;

    /* renamed from: h, reason: collision with root package name */
    public float f242778h;

    /* renamed from: i, reason: collision with root package name */
    public mg f242779i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f242780m = new boolean[7];

    static {
        new ng();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ng parseFrom(byte[] bArr) {
        return (ng) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ng)) {
            return false;
        }
        ng ngVar = (ng) fVar;
        return oy0.f.a(this.f242774d, ngVar.f242774d) && oy0.f.a(this.f242775e, ngVar.f242775e) && oy0.f.a(Integer.valueOf(this.f242776f), Integer.valueOf(ngVar.f242776f)) && oy0.f.a(Float.valueOf(this.f242777g), Float.valueOf(ngVar.f242777g)) && oy0.f.a(Float.valueOf(this.f242778h), Float.valueOf(ngVar.f242778h)) && oy0.f.a(this.f242779i, ngVar.f242779i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ng();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iD = 0;
        boolean[] zArr = this.f242780m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242774d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f242775e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242776f);
            }
            if (zArr[4]) {
                aVar.d(4, this.f242777g);
            }
            if (zArr[5]) {
                aVar.d(5, this.f242778h);
            }
            mg mgVar = this.f242779i;
            if (mgVar != null && zArr[6]) {
                aVar.e(6, mgVar.f242476d);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f242774d;
            if (str3 != null && zArr[1]) {
                iD = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f242775e;
            if (str4 != null && zArr[2]) {
                iD += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iD += gl5.a.e(3, this.f242776f);
            }
            if (zArr[4]) {
                iD += gl5.a.d(4, this.f242777g);
            }
            if (zArr[5]) {
                iD += gl5.a.d(5, this.f242778h);
            }
            mg mgVar2 = this.f242779i;
            return (mgVar2 == null || !zArr[6]) ? iD : iD + gl5.a.e(6, mgVar2.f242476d);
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
                this.f242774d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242775e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242776f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242777g = aVar3.f(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242778h = aVar3.f(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                int iG = aVar3.g(iIntValue);
                this.f242779i = iG != 0 ? iG != 1 ? iG != 2 ? null : mg.FinderLiveImgRatio_4vs3 : mg.FinderLiveImgRatio_16vs9 : mg.FinderLiveImgRatio_Default;
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
