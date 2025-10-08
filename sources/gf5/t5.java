package gf5;

/* loaded from: classes4.dex */
public class t5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f244527d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f244528e;

    /* renamed from: f, reason: collision with root package name */
    public double f244529f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244530g = new boolean[4];

    static {
        new t5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public t5 parseFrom(byte[] bArr) {
        return (t5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t5)) {
            return false;
        }
        t5 t5Var = (t5) fVar;
        return oy0.f.a(Boolean.valueOf(this.f244527d), Boolean.valueOf(t5Var.f244527d)) && oy0.f.a(Boolean.valueOf(this.f244528e), Boolean.valueOf(t5Var.f244528e)) && oy0.f.a(Double.valueOf(this.f244529f), Double.valueOf(t5Var.f244529f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244530g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f244527d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f244528e);
            }
            if (zArr[3]) {
                aVar.c(3, this.f244529f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f244527d) : 0;
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f244528e);
            }
            return zArr[3] ? iA + gl5.a.c(3, this.f244529f) : iA;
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
            this.f244527d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244528e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f244529f = aVar3.e(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
