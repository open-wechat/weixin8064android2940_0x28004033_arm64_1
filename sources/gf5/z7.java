package gf5;

/* loaded from: classes2.dex */
public class z7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246575d;

    /* renamed from: e, reason: collision with root package name */
    public float f246576e;

    /* renamed from: f, reason: collision with root package name */
    public float f246577f;

    /* renamed from: g, reason: collision with root package name */
    public String f246578g;

    /* renamed from: h, reason: collision with root package name */
    public long f246579h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f246580i = new boolean[6];

    static {
        new z7();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public z7 parseFrom(byte[] bArr) {
        return (z7) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z7)) {
            return false;
        }
        z7 z7Var = (z7) fVar;
        return oy0.f.a(this.f246575d, z7Var.f246575d) && oy0.f.a(Float.valueOf(this.f246576e), Float.valueOf(z7Var.f246576e)) && oy0.f.a(Float.valueOf(this.f246577f), Float.valueOf(z7Var.f246577f)) && oy0.f.a(this.f246578g, z7Var.f246578g) && oy0.f.a(Long.valueOf(this.f246579h), Long.valueOf(z7Var.f246579h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f246580i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246575d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.d(2, this.f246576e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f246577f);
            }
            String str2 = this.f246578g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.h(5, this.f246579h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f246575d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iJ += gl5.a.d(2, this.f246576e);
            }
            if (zArr[3]) {
                iJ += gl5.a.d(3, this.f246577f);
            }
            String str4 = this.f246578g;
            if (str4 != null && zArr[4]) {
                iJ += gl5.a.j(4, str4);
            }
            return zArr[5] ? iJ + gl5.a.h(5, this.f246579h) : iJ;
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
        if (iIntValue == 1) {
            this.f246575d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246576e = aVar3.f(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f246577f = aVar3.f(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f246578g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f246579h = aVar3.i(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
