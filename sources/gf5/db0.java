package gf5;

/* loaded from: classes9.dex */
public class db0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f239278d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f239279e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f239280f = new boolean[3];

    static {
        new db0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public db0 parseFrom(byte[] bArr) {
        return (db0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof db0)) {
            return false;
        }
        db0 db0Var = (db0) fVar;
        return oy0.f.a(Integer.valueOf(this.f239278d), Integer.valueOf(db0Var.f239278d)) && oy0.f.a(this.f239279e, db0Var.f239279e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new db0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239280f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239278d);
            }
            com.tencent.mm.protobuf.g gVar = this.f239279e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f239278d) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f239279e;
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
            this.f239278d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f239279e = aVar3.d(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
