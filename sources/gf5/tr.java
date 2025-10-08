package gf5;

/* loaded from: classes2.dex */
public class tr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f244758d;

    /* renamed from: e, reason: collision with root package name */
    public String f244759e;

    /* renamed from: f, reason: collision with root package name */
    public String f244760f;

    /* renamed from: g, reason: collision with root package name */
    public int f244761g;

    /* renamed from: h, reason: collision with root package name */
    public String f244762h;

    /* renamed from: i, reason: collision with root package name */
    public String f244763i;

    /* renamed from: m, reason: collision with root package name */
    public int f244764m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f244765n = new boolean[8];

    static {
        new tr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tr parseFrom(byte[] bArr) {
        return (tr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tr)) {
            return false;
        }
        tr trVar = (tr) fVar;
        return oy0.f.a(Long.valueOf(this.f244758d), Long.valueOf(trVar.f244758d)) && oy0.f.a(this.f244759e, trVar.f244759e) && oy0.f.a(this.f244760f, trVar.f244760f) && oy0.f.a(Integer.valueOf(this.f244761g), Integer.valueOf(trVar.f244761g)) && oy0.f.a(this.f244762h, trVar.f244762h) && oy0.f.a(this.f244763i, trVar.f244763i) && oy0.f.a(Integer.valueOf(this.f244764m), Integer.valueOf(trVar.f244764m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244765n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f244758d);
            }
            String str = this.f244759e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f244760f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f244761g);
            }
            String str3 = this.f244762h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            String str4 = this.f244763i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            if (zArr[7]) {
                aVar.e(7, this.f244764m);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f244758d) : 0;
            String str5 = this.f244759e;
            if (str5 != null && zArr[2]) {
                iH += gl5.a.j(2, str5);
            }
            String str6 = this.f244760f;
            if (str6 != null && zArr[3]) {
                iH += gl5.a.j(3, str6);
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f244761g);
            }
            String str7 = this.f244762h;
            if (str7 != null && zArr[5]) {
                iH += gl5.a.j(5, str7);
            }
            String str8 = this.f244763i;
            if (str8 != null && zArr[6]) {
                iH += gl5.a.j(6, str8);
            }
            return zArr[7] ? iH + gl5.a.e(7, this.f244764m) : iH;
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
                this.f244758d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244759e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244760f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244761g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244762h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244763i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244764m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
