package gf5;

/* loaded from: classes2.dex */
public class s3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f244142d;

    /* renamed from: e, reason: collision with root package name */
    public int f244143e;

    /* renamed from: f, reason: collision with root package name */
    public float f244144f;

    /* renamed from: g, reason: collision with root package name */
    public String f244145g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f244146h;

    /* renamed from: i, reason: collision with root package name */
    public String f244147i;

    /* renamed from: m, reason: collision with root package name */
    public String f244148m;

    /* renamed from: n, reason: collision with root package name */
    public String f244149n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f244150o = new boolean[9];

    static {
        new s3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public s3 parseFrom(byte[] bArr) {
        return (s3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s3)) {
            return false;
        }
        s3 s3Var = (s3) fVar;
        return oy0.f.a(Boolean.valueOf(this.f244142d), Boolean.valueOf(s3Var.f244142d)) && oy0.f.a(Integer.valueOf(this.f244143e), Integer.valueOf(s3Var.f244143e)) && oy0.f.a(Float.valueOf(this.f244144f), Float.valueOf(s3Var.f244144f)) && oy0.f.a(this.f244145g, s3Var.f244145g) && oy0.f.a(Boolean.valueOf(this.f244146h), Boolean.valueOf(s3Var.f244146h)) && oy0.f.a(this.f244147i, s3Var.f244147i) && oy0.f.a(this.f244148m, s3Var.f244148m) && oy0.f.a(this.f244149n, s3Var.f244149n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244150o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f244142d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244143e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f244144f);
            }
            String str = this.f244145g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            if (zArr[5]) {
                aVar.a(5, this.f244146h);
            }
            String str2 = this.f244147i;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            String str3 = this.f244148m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            String str4 = this.f244149n;
            if (str4 != null && zArr[8]) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f244142d) : 0;
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f244143e);
            }
            if (zArr[3]) {
                iA += gl5.a.d(3, this.f244144f);
            }
            String str5 = this.f244145g;
            if (str5 != null && zArr[4]) {
                iA += gl5.a.j(4, str5);
            }
            if (zArr[5]) {
                iA += gl5.a.a(5, this.f244146h);
            }
            String str6 = this.f244147i;
            if (str6 != null && zArr[6]) {
                iA += gl5.a.j(6, str6);
            }
            String str7 = this.f244148m;
            if (str7 != null && zArr[7]) {
                iA += gl5.a.j(7, str7);
            }
            String str8 = this.f244149n;
            return (str8 == null || !zArr[8]) ? iA : iA + gl5.a.j(8, str8);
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
                this.f244142d = aVar3.c(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244143e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244144f = aVar3.f(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244145g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244146h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244147i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244148m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244149n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
