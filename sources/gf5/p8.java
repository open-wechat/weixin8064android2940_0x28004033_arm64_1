package gf5;

/* loaded from: classes2.dex */
public class p8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243305d;

    /* renamed from: e, reason: collision with root package name */
    public long f243306e;

    /* renamed from: f, reason: collision with root package name */
    public long f243307f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243308g = new boolean[4];

    static {
        new p8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p8 parseFrom(byte[] bArr) {
        return (p8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p8)) {
            return false;
        }
        p8 p8Var = (p8) fVar;
        return oy0.f.a(Integer.valueOf(this.f243305d), Integer.valueOf(p8Var.f243305d)) && oy0.f.a(Long.valueOf(this.f243306e), Long.valueOf(p8Var.f243306e)) && oy0.f.a(Long.valueOf(this.f243307f), Long.valueOf(p8Var.f243307f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243308g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243305d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f243306e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f243307f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243305d) : 0;
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f243306e);
            }
            return zArr[3] ? iE + gl5.a.h(3, this.f243307f) : iE;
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
            this.f243305d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243306e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f243307f = aVar3.i(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
