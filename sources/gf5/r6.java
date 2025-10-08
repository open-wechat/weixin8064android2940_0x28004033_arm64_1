package gf5;

/* loaded from: classes8.dex */
public class r6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243914d;

    /* renamed from: e, reason: collision with root package name */
    public long f243915e;

    /* renamed from: f, reason: collision with root package name */
    public int f243916f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243917g = new boolean[4];

    static {
        new r6();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r6 parseFrom(byte[] bArr) {
        return (r6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r6)) {
            return false;
        }
        r6 r6Var = (r6) fVar;
        return oy0.f.a(Integer.valueOf(this.f243914d), Integer.valueOf(r6Var.f243914d)) && oy0.f.a(Long.valueOf(this.f243915e), Long.valueOf(r6Var.f243915e)) && oy0.f.a(Integer.valueOf(this.f243916f), Integer.valueOf(r6Var.f243916f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243917g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243914d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f243915e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243916f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243914d) : 0;
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f243915e);
            }
            return zArr[3] ? iE + gl5.a.e(3, this.f243916f) : iE;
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
            this.f243914d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243915e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f243916f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
