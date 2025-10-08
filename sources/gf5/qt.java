package gf5;

/* loaded from: classes2.dex */
public class qt extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f243794d;

    /* renamed from: e, reason: collision with root package name */
    public String f243795e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f243796f;

    /* renamed from: g, reason: collision with root package name */
    public String f243797g;

    /* renamed from: h, reason: collision with root package name */
    public int f243798h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f243799i = new boolean[6];

    static {
        new qt();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qt parseFrom(byte[] bArr) {
        return (qt) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qt)) {
            return false;
        }
        qt qtVar = (qt) fVar;
        return oy0.f.a(Boolean.valueOf(this.f243794d), Boolean.valueOf(qtVar.f243794d)) && oy0.f.a(this.f243795e, qtVar.f243795e) && oy0.f.a(Boolean.valueOf(this.f243796f), Boolean.valueOf(qtVar.f243796f)) && oy0.f.a(this.f243797g, qtVar.f243797g) && oy0.f.a(Integer.valueOf(this.f243798h), Integer.valueOf(qtVar.f243798h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qt();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243799i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f243794d);
            }
            String str = this.f243795e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.a(3, this.f243796f);
            }
            String str2 = this.f243797g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243798h);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f243794d) : 0;
            String str3 = this.f243795e;
            if (str3 != null && zArr[2]) {
                iA += gl5.a.j(2, str3);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f243796f);
            }
            String str4 = this.f243797g;
            if (str4 != null && zArr[4]) {
                iA += gl5.a.j(4, str4);
            }
            return zArr[5] ? iA + gl5.a.e(5, this.f243798h) : iA;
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
            this.f243794d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243795e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243796f = aVar3.c(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f243797g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f243798h = aVar3.g(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
