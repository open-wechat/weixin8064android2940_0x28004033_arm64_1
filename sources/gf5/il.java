package gf5;

/* loaded from: classes2.dex */
public class il extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f241042d;

    /* renamed from: e, reason: collision with root package name */
    public String f241043e;

    /* renamed from: f, reason: collision with root package name */
    public String f241044f;

    /* renamed from: g, reason: collision with root package name */
    public int f241045g;

    /* renamed from: h, reason: collision with root package name */
    public int f241046h;

    /* renamed from: i, reason: collision with root package name */
    public long f241047i;

    /* renamed from: m, reason: collision with root package name */
    public String f241048m;

    /* renamed from: n, reason: collision with root package name */
    public String f241049n;

    /* renamed from: o, reason: collision with root package name */
    public int f241050o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f241051p = new boolean[10];

    static {
        new il();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public il parseFrom(byte[] bArr) {
        return (il) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof il)) {
            return false;
        }
        il ilVar = (il) fVar;
        return oy0.f.a(Long.valueOf(this.f241042d), Long.valueOf(ilVar.f241042d)) && oy0.f.a(this.f241043e, ilVar.f241043e) && oy0.f.a(this.f241044f, ilVar.f241044f) && oy0.f.a(Integer.valueOf(this.f241045g), Integer.valueOf(ilVar.f241045g)) && oy0.f.a(Integer.valueOf(this.f241046h), Integer.valueOf(ilVar.f241046h)) && oy0.f.a(Long.valueOf(this.f241047i), Long.valueOf(ilVar.f241047i)) && oy0.f.a(this.f241048m, ilVar.f241048m) && oy0.f.a(this.f241049n, ilVar.f241049n) && oy0.f.a(Integer.valueOf(this.f241050o), Integer.valueOf(ilVar.f241050o));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new il();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241051p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f241042d);
            }
            String str = this.f241043e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f241044f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f241045g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f241046h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f241047i);
            }
            String str3 = this.f241048m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            String str4 = this.f241049n;
            if (str4 != null && zArr[8]) {
                aVar.j(8, str4);
            }
            if (zArr[9]) {
                aVar.e(9, this.f241050o);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f241042d) : 0;
            String str5 = this.f241043e;
            if (str5 != null && zArr[2]) {
                iH += gl5.a.j(2, str5);
            }
            String str6 = this.f241044f;
            if (str6 != null && zArr[3]) {
                iH += gl5.a.j(3, str6);
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f241045g);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f241046h);
            }
            if (zArr[6]) {
                iH += gl5.a.h(6, this.f241047i);
            }
            String str7 = this.f241048m;
            if (str7 != null && zArr[7]) {
                iH += gl5.a.j(7, str7);
            }
            String str8 = this.f241049n;
            if (str8 != null && zArr[8]) {
                iH += gl5.a.j(8, str8);
            }
            return zArr[9] ? iH + gl5.a.e(9, this.f241050o) : iH;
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
                this.f241042d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241043e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241044f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241045g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241046h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241047i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241048m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241049n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f241050o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
