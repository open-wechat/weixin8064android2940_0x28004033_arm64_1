package gf5;

/* loaded from: classes2.dex */
public class ty extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244799d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f244800e;

    /* renamed from: f, reason: collision with root package name */
    public int f244801f;

    /* renamed from: g, reason: collision with root package name */
    public float f244802g;

    /* renamed from: h, reason: collision with root package name */
    public float f244803h;

    /* renamed from: i, reason: collision with root package name */
    public float f244804i;

    /* renamed from: m, reason: collision with root package name */
    public float f244805m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f244806n = new boolean[8];

    static {
        new ty();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ty parseFrom(byte[] bArr) {
        return (ty) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ty)) {
            return false;
        }
        ty tyVar = (ty) fVar;
        return oy0.f.a(this.f244799d, tyVar.f244799d) && oy0.f.a(Boolean.valueOf(this.f244800e), Boolean.valueOf(tyVar.f244800e)) && oy0.f.a(Integer.valueOf(this.f244801f), Integer.valueOf(tyVar.f244801f)) && oy0.f.a(Float.valueOf(this.f244802g), Float.valueOf(tyVar.f244802g)) && oy0.f.a(Float.valueOf(this.f244803h), Float.valueOf(tyVar.f244803h)) && oy0.f.a(Float.valueOf(this.f244804i), Float.valueOf(tyVar.f244804i)) && oy0.f.a(Float.valueOf(this.f244805m), Float.valueOf(tyVar.f244805m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ty();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iD = 0;
        boolean[] zArr = this.f244806n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244799d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.a(2, this.f244800e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244801f);
            }
            if (zArr[4]) {
                aVar.d(4, this.f244802g);
            }
            if (zArr[5]) {
                aVar.d(5, this.f244803h);
            }
            if (zArr[6]) {
                aVar.d(6, this.f244804i);
            }
            if (zArr[7]) {
                aVar.d(7, this.f244805m);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f244799d;
            if (str2 != null && zArr[1]) {
                iD = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iD += gl5.a.a(2, this.f244800e);
            }
            if (zArr[3]) {
                iD += gl5.a.e(3, this.f244801f);
            }
            if (zArr[4]) {
                iD += gl5.a.d(4, this.f244802g);
            }
            if (zArr[5]) {
                iD += gl5.a.d(5, this.f244803h);
            }
            if (zArr[6]) {
                iD += gl5.a.d(6, this.f244804i);
            }
            return zArr[7] ? iD + gl5.a.d(7, this.f244805m) : iD;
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
                this.f244799d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244800e = aVar3.c(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244801f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244802g = aVar3.f(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244803h = aVar3.f(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244804i = aVar3.f(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244805m = aVar3.f(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
