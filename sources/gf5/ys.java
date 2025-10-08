package gf5;

/* loaded from: classes2.dex */
public class ys extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246450d;

    /* renamed from: e, reason: collision with root package name */
    public int f246451e;

    /* renamed from: f, reason: collision with root package name */
    public int f246452f;

    /* renamed from: g, reason: collision with root package name */
    public int f246453g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f246454h = new boolean[5];

    static {
        new ys();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ys parseFrom(byte[] bArr) {
        return (ys) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ys)) {
            return false;
        }
        ys ysVar = (ys) fVar;
        return oy0.f.a(Integer.valueOf(this.f246450d), Integer.valueOf(ysVar.f246450d)) && oy0.f.a(Integer.valueOf(this.f246451e), Integer.valueOf(ysVar.f246451e)) && oy0.f.a(Integer.valueOf(this.f246452f), Integer.valueOf(ysVar.f246452f)) && oy0.f.a(Integer.valueOf(this.f246453g), Integer.valueOf(ysVar.f246453g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ys();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246454h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246450d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246451e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246452f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f246453g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246450d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f246451e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f246452f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f246453g) : iE;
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
            this.f246450d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246451e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f246452f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f246453g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
