package gf5;

/* loaded from: classes2.dex */
public class l10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241819d;

    /* renamed from: e, reason: collision with root package name */
    public int f241820e;

    /* renamed from: f, reason: collision with root package name */
    public int f241821f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241822g = new boolean[4];

    static {
        new l10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l10 parseFrom(byte[] bArr) {
        return (l10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l10)) {
            return false;
        }
        l10 l10Var = (l10) fVar;
        return oy0.f.a(Integer.valueOf(this.f241819d), Integer.valueOf(l10Var.f241819d)) && oy0.f.a(Integer.valueOf(this.f241820e), Integer.valueOf(l10Var.f241820e)) && oy0.f.a(Integer.valueOf(this.f241821f), Integer.valueOf(l10Var.f241821f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241822g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241819d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241820e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241821f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241819d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241820e);
            }
            return zArr[3] ? iE + gl5.a.e(3, this.f241821f) : iE;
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
            this.f241819d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241820e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f241821f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
