package gf5;

/* loaded from: classes2.dex */
public class tx extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244794d;

    /* renamed from: e, reason: collision with root package name */
    public String f244795e;

    /* renamed from: f, reason: collision with root package name */
    public int f244796f;

    /* renamed from: g, reason: collision with root package name */
    public int f244797g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244798h = new boolean[5];

    static {
        new tx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tx parseFrom(byte[] bArr) {
        return (tx) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tx)) {
            return false;
        }
        tx txVar = (tx) fVar;
        return oy0.f.a(this.f244794d, txVar.f244794d) && oy0.f.a(this.f244795e, txVar.f244795e) && oy0.f.a(Integer.valueOf(this.f244796f), Integer.valueOf(txVar.f244796f)) && oy0.f.a(Integer.valueOf(this.f244797g), Integer.valueOf(txVar.f244797g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f244798h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244794d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244795e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244796f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f244797g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f244794d;
            if (str3 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f244795e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f244796f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f244797g) : iE;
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
            this.f244794d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244795e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244796f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f244797g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
