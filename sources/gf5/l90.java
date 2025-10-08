package gf5;

/* loaded from: classes4.dex */
public class l90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241931d;

    /* renamed from: e, reason: collision with root package name */
    public int f241932e;

    /* renamed from: f, reason: collision with root package name */
    public int f241933f;

    /* renamed from: g, reason: collision with root package name */
    public long f241934g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f241935h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f241936i = new boolean[6];

    static {
        new l90();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l90)) {
            return false;
        }
        l90 l90Var = (l90) fVar;
        return oy0.f.a(this.f241931d, l90Var.f241931d) && oy0.f.a(Integer.valueOf(this.f241932e), Integer.valueOf(l90Var.f241932e)) && oy0.f.a(Integer.valueOf(this.f241933f), Integer.valueOf(l90Var.f241933f)) && oy0.f.a(Long.valueOf(this.f241934g), Long.valueOf(l90Var.f241934g)) && oy0.f.a(Boolean.valueOf(this.f241935h), Boolean.valueOf(l90Var.f241935h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        boolean[] zArr = this.f241936i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241931d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241932e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241933f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f241934g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f241935h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f241931d;
            if (str2 != null && zArr[1]) {
                iH = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f241932e);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f241933f);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f241934g);
            }
            return zArr[5] ? iH + gl5.a.a(5, this.f241935h) : iH;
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
            this.f241931d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241932e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241933f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f241934g = aVar3.i(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f241935h = aVar3.c(iIntValue);
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (l90) super.parseFrom(bArr);
    }
}
