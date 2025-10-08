package gf5;

/* loaded from: classes4.dex */
public class bt extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f238682d;

    /* renamed from: e, reason: collision with root package name */
    public int f238683e;

    /* renamed from: f, reason: collision with root package name */
    public int f238684f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f238685g = new boolean[4];

    static {
        new bt();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt parseFrom(byte[] bArr) {
        return (bt) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bt)) {
            return false;
        }
        bt btVar = (bt) fVar;
        return oy0.f.a(Integer.valueOf(this.f238682d), Integer.valueOf(btVar.f238682d)) && oy0.f.a(Integer.valueOf(this.f238683e), Integer.valueOf(btVar.f238683e)) && oy0.f.a(Integer.valueOf(this.f238684f), Integer.valueOf(btVar.f238684f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bt();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238685g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238682d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f238683e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238684f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f238682d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f238683e);
            }
            return zArr[3] ? iE + gl5.a.e(3, this.f238684f) : iE;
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
            this.f238682d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238683e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f238684f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
