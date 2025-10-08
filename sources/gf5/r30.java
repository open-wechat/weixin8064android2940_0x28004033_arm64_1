package gf5;

/* loaded from: classes2.dex */
public class r30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243884d;

    /* renamed from: e, reason: collision with root package name */
    public int f243885e;

    /* renamed from: f, reason: collision with root package name */
    public int f243886f;

    /* renamed from: g, reason: collision with root package name */
    public String f243887g;

    /* renamed from: h, reason: collision with root package name */
    public int f243888h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f243889i = new boolean[6];

    static {
        new r30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r30 parseFrom(byte[] bArr) {
        return (r30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r30)) {
            return false;
        }
        r30 r30Var = (r30) fVar;
        return oy0.f.a(this.f243884d, r30Var.f243884d) && oy0.f.a(Integer.valueOf(this.f243885e), Integer.valueOf(r30Var.f243885e)) && oy0.f.a(Integer.valueOf(this.f243886f), Integer.valueOf(r30Var.f243886f)) && oy0.f.a(this.f243887g, r30Var.f243887g) && oy0.f.a(Integer.valueOf(this.f243888h), Integer.valueOf(r30Var.f243888h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f243889i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243884d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243885e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243886f);
            }
            String str2 = this.f243887g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243888h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f243884d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iJ += gl5.a.e(2, this.f243885e);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f243886f);
            }
            String str4 = this.f243887g;
            if (str4 != null && zArr[4]) {
                iJ += gl5.a.j(4, str4);
            }
            return zArr[5] ? iJ + gl5.a.e(5, this.f243888h) : iJ;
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
            this.f243884d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243885e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243886f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f243887g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f243888h = aVar3.g(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
