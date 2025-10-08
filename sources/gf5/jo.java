package gf5;

/* loaded from: classes2.dex */
public class jo extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241391d;

    /* renamed from: e, reason: collision with root package name */
    public int f241392e;

    /* renamed from: f, reason: collision with root package name */
    public int f241393f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241394g = new boolean[4];

    static {
        new jo();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public jo parseFrom(byte[] bArr) {
        return (jo) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jo)) {
            return false;
        }
        jo joVar = (jo) fVar;
        return oy0.f.a(Integer.valueOf(this.f241391d), Integer.valueOf(joVar.f241391d)) && oy0.f.a(Integer.valueOf(this.f241392e), Integer.valueOf(joVar.f241392e)) && oy0.f.a(Integer.valueOf(this.f241393f), Integer.valueOf(joVar.f241393f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241394g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241391d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241392e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241393f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241391d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241392e);
            }
            return zArr[3] ? iE + gl5.a.e(3, this.f241393f) : iE;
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
            this.f241391d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241392e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f241393f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
