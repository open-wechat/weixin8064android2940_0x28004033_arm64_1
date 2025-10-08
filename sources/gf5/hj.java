package gf5;

/* loaded from: classes2.dex */
public class hj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240737d;

    /* renamed from: e, reason: collision with root package name */
    public int f240738e;

    /* renamed from: f, reason: collision with root package name */
    public int f240739f;

    /* renamed from: g, reason: collision with root package name */
    public int f240740g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240741h = new boolean[5];

    static {
        new hj();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hj parseFrom(byte[] bArr) {
        return (hj) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hj)) {
            return false;
        }
        hj hjVar = (hj) fVar;
        return oy0.f.a(this.f240737d, hjVar.f240737d) && oy0.f.a(Integer.valueOf(this.f240738e), Integer.valueOf(hjVar.f240738e)) && oy0.f.a(Integer.valueOf(this.f240739f), Integer.valueOf(hjVar.f240739f)) && oy0.f.a(Integer.valueOf(this.f240740g), Integer.valueOf(hjVar.f240740g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f240741h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240737d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240738e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240739f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240740g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f240737d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f240738e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f240739f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f240740g) : iE;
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
            this.f240737d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240738e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240739f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f240740g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
