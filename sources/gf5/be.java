package gf5;

/* loaded from: classes8.dex */
public class be extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f238596d;

    /* renamed from: e, reason: collision with root package name */
    public float f238597e;

    /* renamed from: f, reason: collision with root package name */
    public int f238598f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f238599g = new boolean[4];

    static {
        new be();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof be)) {
            return false;
        }
        be beVar = (be) fVar;
        return oy0.f.a(Float.valueOf(this.f238596d), Float.valueOf(beVar.f238596d)) && oy0.f.a(Float.valueOf(this.f238597e), Float.valueOf(beVar.f238597e)) && oy0.f.a(Integer.valueOf(this.f238598f), Integer.valueOf(beVar.f238598f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new be();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238599g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f238596d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f238597e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238598f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? 0 + gl5.a.d(1, this.f238596d) : 0;
            if (zArr[2]) {
                iD += gl5.a.d(2, this.f238597e);
            }
            return zArr[3] ? iD + gl5.a.e(3, this.f238598f) : iD;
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
            this.f238596d = aVar3.f(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238597e = aVar3.f(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f238598f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (be) super.parseFrom(bArr);
    }
}
