package if5;

/* loaded from: classes12.dex */
public class a extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f269787d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f269788e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f269789f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f269790g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f269791h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f269792i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f269793m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f269794n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f269795o = false;

    /* renamed from: p, reason: collision with root package name */
    public int f269796p = 0;

    static {
        new a();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(Boolean.valueOf(this.f269787d), Boolean.valueOf(aVar.f269787d)) && oy0.f.a(Boolean.valueOf(this.f269788e), Boolean.valueOf(aVar.f269788e)) && oy0.f.a(Boolean.valueOf(this.f269789f), Boolean.valueOf(aVar.f269789f)) && oy0.f.a(Boolean.valueOf(this.f269790g), Boolean.valueOf(aVar.f269790g)) && oy0.f.a(Boolean.valueOf(this.f269791h), Boolean.valueOf(aVar.f269791h)) && oy0.f.a(Boolean.valueOf(this.f269792i), Boolean.valueOf(aVar.f269792i)) && oy0.f.a(Boolean.valueOf(this.f269793m), Boolean.valueOf(aVar.f269793m)) && oy0.f.a(Boolean.valueOf(this.f269794n), Boolean.valueOf(aVar.f269794n)) && oy0.f.a(Boolean.valueOf(this.f269795o), Boolean.valueOf(aVar.f269795o)) && oy0.f.a(Integer.valueOf(this.f269796p), Integer.valueOf(aVar.f269796p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f269787d);
            aVar.a(2, this.f269788e);
            aVar.a(3, this.f269789f);
            aVar.a(4, this.f269790g);
            aVar.a(5, this.f269791h);
            aVar.a(6, this.f269792i);
            aVar.a(7, this.f269793m);
            aVar.a(8, this.f269794n);
            aVar.a(9, this.f269795o);
            aVar.e(10, this.f269796p);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f269787d) + 0 + gl5.a.a(2, this.f269788e) + gl5.a.a(3, this.f269789f) + gl5.a.a(4, this.f269790g) + gl5.a.a(5, this.f269791h) + gl5.a.a(6, this.f269792i) + gl5.a.a(7, this.f269793m) + gl5.a.a(8, this.f269794n) + gl5.a.a(9, this.f269795o) + gl5.a.e(10, this.f269796p);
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
                this.f269787d = aVar3.c(iIntValue);
                return 0;
            case 2:
                this.f269788e = aVar3.c(iIntValue);
                return 0;
            case 3:
                this.f269789f = aVar3.c(iIntValue);
                return 0;
            case 4:
                this.f269790g = aVar3.c(iIntValue);
                return 0;
            case 5:
                this.f269791h = aVar3.c(iIntValue);
                return 0;
            case 6:
                this.f269792i = aVar3.c(iIntValue);
                return 0;
            case 7:
                this.f269793m = aVar3.c(iIntValue);
                return 0;
            case 8:
                this.f269794n = aVar3.c(iIntValue);
                return 0;
            case 9:
                this.f269795o = aVar3.c(iIntValue);
                return 0;
            case 10:
                this.f269796p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (a) super.parseFrom(bArr);
    }
}
