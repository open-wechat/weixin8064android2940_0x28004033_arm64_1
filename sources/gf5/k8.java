package gf5;

/* loaded from: classes2.dex */
public class k8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241557d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f241558e;

    /* renamed from: f, reason: collision with root package name */
    public long f241559f;

    /* renamed from: g, reason: collision with root package name */
    public long f241560g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f241561h = new boolean[5];

    static {
        new k8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k8 parseFrom(byte[] bArr) {
        return (k8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k8)) {
            return false;
        }
        k8 k8Var = (k8) fVar;
        return oy0.f.a(Integer.valueOf(this.f241557d), Integer.valueOf(k8Var.f241557d)) && oy0.f.a(Boolean.valueOf(this.f241558e), Boolean.valueOf(k8Var.f241558e)) && oy0.f.a(Long.valueOf(this.f241559f), Long.valueOf(k8Var.f241559f)) && oy0.f.a(Long.valueOf(this.f241560g), Long.valueOf(k8Var.f241560g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241561h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241557d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f241558e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f241559f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f241560g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241557d) : 0;
            if (zArr[2]) {
                iE += gl5.a.a(2, this.f241558e);
            }
            if (zArr[3]) {
                iE += gl5.a.h(3, this.f241559f);
            }
            return zArr[4] ? iE + gl5.a.h(4, this.f241560g) : iE;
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
            this.f241557d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241558e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241559f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f241560g = aVar3.i(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
