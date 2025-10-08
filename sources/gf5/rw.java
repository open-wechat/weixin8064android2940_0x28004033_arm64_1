package gf5;

/* loaded from: classes2.dex */
public class rw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244100d;

    /* renamed from: e, reason: collision with root package name */
    public int f244101e;

    /* renamed from: f, reason: collision with root package name */
    public int f244102f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244103g = new boolean[4];

    static {
        new rw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public rw parseFrom(byte[] bArr) {
        return (rw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rw)) {
            return false;
        }
        rw rwVar = (rw) fVar;
        return oy0.f.a(Integer.valueOf(this.f244100d), Integer.valueOf(rwVar.f244100d)) && oy0.f.a(Integer.valueOf(this.f244101e), Integer.valueOf(rwVar.f244101e)) && oy0.f.a(Integer.valueOf(this.f244102f), Integer.valueOf(rwVar.f244102f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244103g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244100d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244101e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244102f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244100d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f244101e);
            }
            return zArr[3] ? iE + gl5.a.e(3, this.f244102f) : iE;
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
            this.f244100d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244101e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f244102f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
