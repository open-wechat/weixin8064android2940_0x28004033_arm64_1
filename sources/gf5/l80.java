package gf5;

/* loaded from: classes2.dex */
public class l80 extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public static final l80 f241923h = new l80();

    /* renamed from: d, reason: collision with root package name */
    public int f241924d;

    /* renamed from: e, reason: collision with root package name */
    public int f241925e;

    /* renamed from: f, reason: collision with root package name */
    public String f241926f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241927g = new boolean[4];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l80)) {
            return false;
        }
        l80 l80Var = (l80) fVar;
        return oy0.f.a(Integer.valueOf(this.f241924d), Integer.valueOf(l80Var.f241924d)) && oy0.f.a(Integer.valueOf(this.f241925e), Integer.valueOf(l80Var.f241925e)) && oy0.f.a(this.f241926f, l80Var.f241926f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241927g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241924d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241925e);
            }
            String str = this.f241926f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241924d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241925e);
            }
            String str2 = this.f241926f;
            return (str2 == null || !zArr[3]) ? iE : iE + gl5.a.j(3, str2);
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
            this.f241924d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241925e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f241926f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (l80) super.parseFrom(bArr);
    }
}
