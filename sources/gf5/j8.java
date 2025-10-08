package gf5;

/* loaded from: classes4.dex */
public class j8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f241248d;

    /* renamed from: e, reason: collision with root package name */
    public float f241249e;

    /* renamed from: f, reason: collision with root package name */
    public float f241250f;

    /* renamed from: g, reason: collision with root package name */
    public float f241251g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f241252h = new boolean[5];

    static {
        new j8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j8 parseFrom(byte[] bArr) {
        return (j8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j8)) {
            return false;
        }
        j8 j8Var = (j8) fVar;
        return oy0.f.a(Float.valueOf(this.f241248d), Float.valueOf(j8Var.f241248d)) && oy0.f.a(Float.valueOf(this.f241249e), Float.valueOf(j8Var.f241249e)) && oy0.f.a(Float.valueOf(this.f241250f), Float.valueOf(j8Var.f241250f)) && oy0.f.a(Float.valueOf(this.f241251g), Float.valueOf(j8Var.f241251g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241252h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f241248d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f241249e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f241250f);
            }
            if (zArr[4]) {
                aVar.d(4, this.f241251g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? 0 + gl5.a.d(1, this.f241248d) : 0;
            if (zArr[2]) {
                iD += gl5.a.d(2, this.f241249e);
            }
            if (zArr[3]) {
                iD += gl5.a.d(3, this.f241250f);
            }
            return zArr[4] ? iD + gl5.a.d(4, this.f241251g) : iD;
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
            this.f241248d = aVar3.f(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241249e = aVar3.f(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241250f = aVar3.f(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f241251g = aVar3.f(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
