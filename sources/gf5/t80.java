package gf5;

/* loaded from: classes2.dex */
public class t80 extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public static final t80 f244572h = new t80();

    /* renamed from: d, reason: collision with root package name */
    public String f244573d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f244574e;

    /* renamed from: f, reason: collision with root package name */
    public String f244575f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244576g = new boolean[4];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t80)) {
            return false;
        }
        t80 t80Var = (t80) fVar;
        return oy0.f.a(this.f244573d, t80Var.f244573d) && oy0.f.a(Boolean.valueOf(this.f244574e), Boolean.valueOf(t80Var.f244574e)) && oy0.f.a(this.f244575f, t80Var.f244575f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244576g;
        int iA = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244573d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.a(2, this.f244574e);
            }
            String str2 = this.f244575f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f244573d;
            if (str3 != null && zArr[1]) {
                iA = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f244574e);
            }
            String str4 = this.f244575f;
            return (str4 == null || !zArr[3]) ? iA : iA + gl5.a.j(3, str4);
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
            this.f244573d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244574e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f244575f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (t80) super.parseFrom(bArr);
    }
}
