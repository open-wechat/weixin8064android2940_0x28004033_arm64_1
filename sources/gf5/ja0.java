package gf5;

/* loaded from: classes4.dex */
public class ja0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public p70 f241276d;

    /* renamed from: e, reason: collision with root package name */
    public String f241277e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f241278f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241279g = new boolean[4];

    static {
        new ja0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ja0)) {
            return false;
        }
        ja0 ja0Var = (ja0) fVar;
        return oy0.f.a(this.f241276d, ja0Var.f241276d) && oy0.f.a(this.f241277e, ja0Var.f241277e) && oy0.f.a(Boolean.valueOf(this.f241278f), Boolean.valueOf(ja0Var.f241278f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ja0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241279g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            p70 p70Var = this.f241276d;
            if (p70Var != null && zArr[1]) {
                aVar.e(1, p70Var.f243304d);
            }
            String str = this.f241277e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.a(3, this.f241278f);
            }
            return 0;
        }
        if (i16 == 1) {
            p70 p70Var2 = this.f241276d;
            if (p70Var2 != null && zArr[1]) {
                iJ = 0 + gl5.a.e(1, p70Var2.f243304d);
            }
            String str2 = this.f241277e;
            if (str2 != null && zArr[2]) {
                iJ += gl5.a.j(2, str2);
            }
            return zArr[3] ? iJ + gl5.a.a(3, this.f241278f) : iJ;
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
            this.f241276d = iG != 0 ? iG != 1 ? iG != 2 ? null : p70.CLUSTER_CREATETIME_DESC : p70.CLUSTER_CONTENT_DESC : p70.ONLY_CREATETIME_DESC;
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241277e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f241278f = aVar3.c(iIntValue);
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ja0) super.parseFrom(bArr);
    }
}
