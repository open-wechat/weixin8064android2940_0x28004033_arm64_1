package gf5;

/* loaded from: classes2.dex */
public class e80 extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public static final e80 f239571h = new e80();

    /* renamed from: d, reason: collision with root package name */
    public boolean f239572d;

    /* renamed from: e, reason: collision with root package name */
    public int f239573e;

    /* renamed from: f, reason: collision with root package name */
    public String f239574f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239575g = new boolean[4];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e80)) {
            return false;
        }
        e80 e80Var = (e80) fVar;
        return oy0.f.a(Boolean.valueOf(this.f239572d), Boolean.valueOf(e80Var.f239572d)) && oy0.f.a(Integer.valueOf(this.f239573e), Integer.valueOf(e80Var.f239573e)) && oy0.f.a(this.f239574f, e80Var.f239574f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239575g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f239572d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239573e);
            }
            String str = this.f239574f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f239572d) : 0;
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f239573e);
            }
            String str2 = this.f239574f;
            return (str2 == null || !zArr[3]) ? iA : iA + gl5.a.j(3, str2);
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
            this.f239572d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239573e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f239574f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (e80) super.parseFrom(bArr);
    }
}
