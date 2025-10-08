package gf5;

/* loaded from: classes2.dex */
public class di extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f239337d;

    /* renamed from: e, reason: collision with root package name */
    public String f239338e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f239339f = new boolean[3];

    static {
        new di();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public di parseFrom(byte[] bArr) {
        return (di) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof di)) {
            return false;
        }
        di diVar = (di) fVar;
        return oy0.f.a(Integer.valueOf(this.f239337d), Integer.valueOf(diVar.f239337d)) && oy0.f.a(this.f239338e, diVar.f239338e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new di();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239339f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239337d);
            }
            String str = this.f239338e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f239337d) : 0;
            String str2 = this.f239338e;
            return (str2 == null || !zArr[2]) ? iE : iE + gl5.a.j(2, str2);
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
            this.f239337d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f239338e = aVar3.k(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
