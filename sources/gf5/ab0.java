package gf5;

/* loaded from: classes4.dex */
public class ab0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f238261d;

    /* renamed from: e, reason: collision with root package name */
    public float f238262e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f238263f = new boolean[3];

    static {
        new ab0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ab0 parseFrom(byte[] bArr) {
        return (ab0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ab0)) {
            return false;
        }
        ab0 ab0Var = (ab0) fVar;
        return oy0.f.a(Float.valueOf(this.f238261d), Float.valueOf(ab0Var.f238261d)) && oy0.f.a(Float.valueOf(this.f238262e), Float.valueOf(ab0Var.f238262e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ab0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238263f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f238261d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f238262e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? 0 + gl5.a.d(1, this.f238261d) : 0;
            return zArr[2] ? iD + gl5.a.d(2, this.f238262e) : iD;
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
            this.f238261d = aVar3.f(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f238262e = aVar3.f(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
