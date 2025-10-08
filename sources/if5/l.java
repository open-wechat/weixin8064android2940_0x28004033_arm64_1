package if5;

/* loaded from: classes12.dex */
public class l extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f269858d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f269859e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f269860f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f269861g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f269862h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f269863i = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f269864m = 0;

    static {
        new l();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l)) {
            return false;
        }
        l lVar = (l) fVar;
        return oy0.f.a(Integer.valueOf(this.f269858d), Integer.valueOf(lVar.f269858d)) && oy0.f.a(Integer.valueOf(this.f269859e), Integer.valueOf(lVar.f269859e)) && oy0.f.a(this.f269860f, lVar.f269860f) && oy0.f.a(Long.valueOf(this.f269861g), Long.valueOf(lVar.f269861g)) && oy0.f.a(Integer.valueOf(this.f269862h), Integer.valueOf(lVar.f269862h)) && oy0.f.a(Integer.valueOf(this.f269863i), Integer.valueOf(lVar.f269863i)) && oy0.f.a(Integer.valueOf(this.f269864m), Integer.valueOf(lVar.f269864m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f269858d);
            aVar.e(2, this.f269859e);
            String str = this.f269860f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f269861g);
            aVar.e(5, this.f269862h);
            aVar.e(6, this.f269863i);
            aVar.e(7, this.f269864m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f269858d) + 0 + gl5.a.e(2, this.f269859e);
            String str2 = this.f269860f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            return iE + gl5.a.h(4, this.f269861g) + gl5.a.e(5, this.f269862h) + gl5.a.e(6, this.f269863i) + gl5.a.e(7, this.f269864m);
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
                this.f269858d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f269859e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f269860f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f269861g = aVar3.i(iIntValue);
                return 0;
            case 5:
                this.f269862h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f269863i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f269864m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (l) super.parseFrom(bArr);
    }
}
