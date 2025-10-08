package gf5;

/* loaded from: classes2.dex */
public class l00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241802d;

    /* renamed from: e, reason: collision with root package name */
    public String f241803e;

    /* renamed from: f, reason: collision with root package name */
    public String f241804f;

    /* renamed from: g, reason: collision with root package name */
    public int f241805g;

    /* renamed from: h, reason: collision with root package name */
    public int f241806h;

    /* renamed from: i, reason: collision with root package name */
    public String f241807i;

    /* renamed from: m, reason: collision with root package name */
    public String f241808m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f241809n = new boolean[8];

    static {
        new l00();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l00 parseFrom(byte[] bArr) {
        return (l00) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l00)) {
            return false;
        }
        l00 l00Var = (l00) fVar;
        return oy0.f.a(this.f241802d, l00Var.f241802d) && oy0.f.a(this.f241803e, l00Var.f241803e) && oy0.f.a(this.f241804f, l00Var.f241804f) && oy0.f.a(Integer.valueOf(this.f241805g), Integer.valueOf(l00Var.f241805g)) && oy0.f.a(Integer.valueOf(this.f241806h), Integer.valueOf(l00Var.f241806h)) && oy0.f.a(this.f241807i, l00Var.f241807i) && oy0.f.a(this.f241808m, l00Var.f241808m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f241809n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241802d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f241803e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f241804f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.e(4, this.f241805g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f241806h);
            }
            String str4 = this.f241807i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            String str5 = this.f241808m;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f241802d;
            if (str6 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f241803e;
            if (str7 != null && zArr[2]) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f241804f;
            if (str8 != null && zArr[3]) {
                iJ += gl5.a.j(3, str8);
            }
            if (zArr[4]) {
                iJ += gl5.a.e(4, this.f241805g);
            }
            if (zArr[5]) {
                iJ += gl5.a.e(5, this.f241806h);
            }
            String str9 = this.f241807i;
            if (str9 != null && zArr[6]) {
                iJ += gl5.a.j(6, str9);
            }
            String str10 = this.f241808m;
            return (str10 == null || !zArr[7]) ? iJ : iJ + gl5.a.j(7, str10);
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
                this.f241802d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241803e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241804f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241805g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241806h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241807i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241808m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
