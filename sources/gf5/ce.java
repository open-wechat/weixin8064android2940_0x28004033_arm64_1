package gf5;

/* loaded from: classes2.dex */
public class ce extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f238962d;

    /* renamed from: e, reason: collision with root package name */
    public float f238963e;

    /* renamed from: f, reason: collision with root package name */
    public int f238964f;

    /* renamed from: g, reason: collision with root package name */
    public String f238965g;

    /* renamed from: h, reason: collision with root package name */
    public String f238966h;

    /* renamed from: i, reason: collision with root package name */
    public int f238967i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f238968m = new boolean[7];

    static {
        new ce();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ce)) {
            return false;
        }
        ce ceVar = (ce) fVar;
        return oy0.f.a(Float.valueOf(this.f238962d), Float.valueOf(ceVar.f238962d)) && oy0.f.a(Float.valueOf(this.f238963e), Float.valueOf(ceVar.f238963e)) && oy0.f.a(Integer.valueOf(this.f238964f), Integer.valueOf(ceVar.f238964f)) && oy0.f.a(this.f238965g, ceVar.f238965g) && oy0.f.a(this.f238966h, ceVar.f238966h) && oy0.f.a(Integer.valueOf(this.f238967i), Integer.valueOf(ceVar.f238967i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ce();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238968m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f238962d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f238963e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238964f);
            }
            String str = this.f238965g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            String str2 = this.f238966h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            if (zArr[6]) {
                aVar.e(6, this.f238967i);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? 0 + gl5.a.d(1, this.f238962d) : 0;
            if (zArr[2]) {
                iD += gl5.a.d(2, this.f238963e);
            }
            if (zArr[3]) {
                iD += gl5.a.e(3, this.f238964f);
            }
            String str3 = this.f238965g;
            if (str3 != null && zArr[4]) {
                iD += gl5.a.j(4, str3);
            }
            String str4 = this.f238966h;
            if (str4 != null && zArr[5]) {
                iD += gl5.a.j(5, str4);
            }
            return zArr[6] ? iD + gl5.a.e(6, this.f238967i) : iD;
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
                this.f238962d = aVar3.f(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238963e = aVar3.f(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238964f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238965g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238966h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238967i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ce) super.parseFrom(bArr);
    }
}
