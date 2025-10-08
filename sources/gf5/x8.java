package gf5;

/* loaded from: classes2.dex */
public class x8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246049d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f246050e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f246051f = new boolean[3];

    static {
        new x8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8 parseFrom(byte[] bArr) {
        return (x8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x8)) {
            return false;
        }
        x8 x8Var = (x8) fVar;
        return oy0.f.a(Integer.valueOf(this.f246049d), Integer.valueOf(x8Var.f246049d)) && oy0.f.a(this.f246050e, x8Var.f246050e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246051f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246049d);
            }
            com.tencent.mm.protobuf.g gVar = this.f246050e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246049d) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f246050e;
            return (gVar2 == null || !zArr[2]) ? iE : iE + gl5.a.b(2, gVar2);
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
            this.f246049d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f246050e = aVar3.d(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
