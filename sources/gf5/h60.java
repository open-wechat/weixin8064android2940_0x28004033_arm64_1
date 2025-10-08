package gf5;

/* loaded from: classes2.dex */
public class h60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240573d;

    /* renamed from: e, reason: collision with root package name */
    public int f240574e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f240575f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f240576g = new boolean[4];

    static {
        new h60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h60 parseFrom(byte[] bArr) {
        return (h60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h60)) {
            return false;
        }
        h60 h60Var = (h60) fVar;
        return oy0.f.a(Integer.valueOf(this.f240573d), Integer.valueOf(h60Var.f240573d)) && oy0.f.a(Integer.valueOf(this.f240574e), Integer.valueOf(h60Var.f240574e)) && oy0.f.a(Boolean.valueOf(this.f240575f), Boolean.valueOf(h60Var.f240575f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240576g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240573d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240574e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f240575f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f240573d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f240574e);
            }
            return zArr[3] ? iE + gl5.a.a(3, this.f240575f) : iE;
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
            this.f240573d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240574e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f240575f = aVar3.c(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
