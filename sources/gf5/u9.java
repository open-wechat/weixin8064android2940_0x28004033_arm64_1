package gf5;

/* loaded from: classes2.dex */
public class u9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f244955d;

    /* renamed from: e, reason: collision with root package name */
    public float f244956e;

    /* renamed from: f, reason: collision with root package name */
    public float f244957f;

    /* renamed from: g, reason: collision with root package name */
    public float f244958g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244959h = new boolean[5];

    static {
        new u9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u9 parseFrom(byte[] bArr) {
        return (u9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u9)) {
            return false;
        }
        u9 u9Var = (u9) fVar;
        return oy0.f.a(Float.valueOf(this.f244955d), Float.valueOf(u9Var.f244955d)) && oy0.f.a(Float.valueOf(this.f244956e), Float.valueOf(u9Var.f244956e)) && oy0.f.a(Float.valueOf(this.f244957f), Float.valueOf(u9Var.f244957f)) && oy0.f.a(Float.valueOf(this.f244958g), Float.valueOf(u9Var.f244958g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244959h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f244955d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f244956e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f244957f);
            }
            if (zArr[4]) {
                aVar.d(4, this.f244958g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? 0 + gl5.a.d(1, this.f244955d) : 0;
            if (zArr[2]) {
                iD += gl5.a.d(2, this.f244956e);
            }
            if (zArr[3]) {
                iD += gl5.a.d(3, this.f244957f);
            }
            return zArr[4] ? iD + gl5.a.d(4, this.f244958g) : iD;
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
            this.f244955d = aVar3.f(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244956e = aVar3.f(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244957f = aVar3.f(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f244958g = aVar3.f(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
