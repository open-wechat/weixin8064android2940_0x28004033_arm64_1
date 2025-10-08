package gf5;

/* loaded from: classes15.dex */
public class y extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public static final y f246246h = new y();

    /* renamed from: d, reason: collision with root package name */
    public v f246247d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f246248e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f246249f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f246250g = new boolean[4];

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y parseFrom(byte[] bArr) {
        return (y) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y)) {
            return false;
        }
        y yVar = (y) fVar;
        return oy0.f.a(this.f246247d, yVar.f246247d) && oy0.f.a(Boolean.valueOf(this.f246248e), Boolean.valueOf(yVar.f246248e)) && oy0.f.a(Boolean.valueOf(this.f246249f), Boolean.valueOf(yVar.f246249f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246250g;
        int iA = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            v vVar = this.f246247d;
            if (vVar != null && zArr[1]) {
                aVar.e(1, vVar.f245178d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f246248e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f246249f);
            }
            return 0;
        }
        if (i16 == 1) {
            v vVar2 = this.f246247d;
            if (vVar2 != null && zArr[1]) {
                iA = 0 + gl5.a.e(1, vVar2.f245178d);
            }
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f246248e);
            }
            return zArr[3] ? iA + gl5.a.a(3, this.f246249f) : iA;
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
            int iG = aVar3.g(iIntValue);
            this.f246247d = iG != 0 ? iG != 1 ? null : v.AFFMIG_PC : v.AFFMIG_PHONE;
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246248e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f246249f = aVar3.c(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
