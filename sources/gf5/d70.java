package gf5;

/* loaded from: classes2.dex */
public class d70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f239236d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f239237e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f239238f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239239g = new boolean[4];

    static {
        new d70();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d70 parseFrom(byte[] bArr) {
        return (d70) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d70)) {
            return false;
        }
        d70 d70Var = (d70) fVar;
        return oy0.f.a(Boolean.valueOf(this.f239236d), Boolean.valueOf(d70Var.f239236d)) && oy0.f.a(Boolean.valueOf(this.f239237e), Boolean.valueOf(d70Var.f239237e)) && oy0.f.a(Boolean.valueOf(this.f239238f), Boolean.valueOf(d70Var.f239238f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d70();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239239g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f239236d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f239237e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f239238f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f239236d) : 0;
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f239237e);
            }
            return zArr[3] ? iA + gl5.a.a(3, this.f239238f) : iA;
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
            this.f239236d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239237e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f239238f = aVar3.c(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
