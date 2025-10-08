package gf5;

/* loaded from: classes2.dex */
public class s9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244210d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f244211e;

    /* renamed from: f, reason: collision with root package name */
    public int f244212f;

    /* renamed from: g, reason: collision with root package name */
    public float f244213g;

    /* renamed from: h, reason: collision with root package name */
    public float f244214h;

    /* renamed from: i, reason: collision with root package name */
    public float f244215i;

    /* renamed from: m, reason: collision with root package name */
    public float f244216m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f244217n = new boolean[8];

    static {
        new s9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public s9 parseFrom(byte[] bArr) {
        return (s9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s9)) {
            return false;
        }
        s9 s9Var = (s9) fVar;
        return oy0.f.a(this.f244210d, s9Var.f244210d) && oy0.f.a(Boolean.valueOf(this.f244211e), Boolean.valueOf(s9Var.f244211e)) && oy0.f.a(Integer.valueOf(this.f244212f), Integer.valueOf(s9Var.f244212f)) && oy0.f.a(Float.valueOf(this.f244213g), Float.valueOf(s9Var.f244213g)) && oy0.f.a(Float.valueOf(this.f244214h), Float.valueOf(s9Var.f244214h)) && oy0.f.a(Float.valueOf(this.f244215i), Float.valueOf(s9Var.f244215i)) && oy0.f.a(Float.valueOf(this.f244216m), Float.valueOf(s9Var.f244216m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iD = 0;
        boolean[] zArr = this.f244217n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244210d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.a(2, this.f244211e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244212f);
            }
            if (zArr[4]) {
                aVar.d(4, this.f244213g);
            }
            if (zArr[5]) {
                aVar.d(5, this.f244214h);
            }
            if (zArr[6]) {
                aVar.d(6, this.f244215i);
            }
            if (zArr[7]) {
                aVar.d(7, this.f244216m);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f244210d;
            if (str2 != null && zArr[1]) {
                iD = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iD += gl5.a.a(2, this.f244211e);
            }
            if (zArr[3]) {
                iD += gl5.a.e(3, this.f244212f);
            }
            if (zArr[4]) {
                iD += gl5.a.d(4, this.f244213g);
            }
            if (zArr[5]) {
                iD += gl5.a.d(5, this.f244214h);
            }
            if (zArr[6]) {
                iD += gl5.a.d(6, this.f244215i);
            }
            return zArr[7] ? iD + gl5.a.d(7, this.f244216m) : iD;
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
                this.f244210d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244211e = aVar3.c(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244212f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244213g = aVar3.f(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244214h = aVar3.f(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244215i = aVar3.f(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244216m = aVar3.f(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
