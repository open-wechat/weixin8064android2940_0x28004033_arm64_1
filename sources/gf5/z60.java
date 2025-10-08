package gf5;

/* loaded from: classes2.dex */
public class z60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f246571d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f246572e;

    /* renamed from: f, reason: collision with root package name */
    public String f246573f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f246574g = new boolean[4];

    static {
        new z60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public z60 parseFrom(byte[] bArr) {
        return (z60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z60)) {
            return false;
        }
        z60 z60Var = (z60) fVar;
        return oy0.f.a(Boolean.valueOf(this.f246571d), Boolean.valueOf(z60Var.f246571d)) && oy0.f.a(Boolean.valueOf(this.f246572e), Boolean.valueOf(z60Var.f246572e)) && oy0.f.a(this.f246573f, z60Var.f246573f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246574g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f246571d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f246572e);
            }
            String str = this.f246573f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f246571d) : 0;
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f246572e);
            }
            String str2 = this.f246573f;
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
            this.f246571d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246572e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f246573f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
