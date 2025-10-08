package gf5;

/* loaded from: classes2.dex */
public class ed0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f239639d;

    /* renamed from: e, reason: collision with root package name */
    public int f239640e;

    /* renamed from: f, reason: collision with root package name */
    public int f239641f;

    /* renamed from: g, reason: collision with root package name */
    public int f239642g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239643h = new boolean[5];

    static {
        new ed0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ed0 parseFrom(byte[] bArr) {
        return (ed0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ed0)) {
            return false;
        }
        ed0 ed0Var = (ed0) fVar;
        return oy0.f.a(Integer.valueOf(this.f239639d), Integer.valueOf(ed0Var.f239639d)) && oy0.f.a(Integer.valueOf(this.f239640e), Integer.valueOf(ed0Var.f239640e)) && oy0.f.a(Integer.valueOf(this.f239641f), Integer.valueOf(ed0Var.f239641f)) && oy0.f.a(Integer.valueOf(this.f239642g), Integer.valueOf(ed0Var.f239642g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ed0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239643h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239639d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239640e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239641f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239642g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f239639d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f239640e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f239641f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f239642g) : iE;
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
            this.f239639d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239640e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239641f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f239642g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
