package gf5;

/* loaded from: classes4.dex */
public class d4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239195d;

    /* renamed from: e, reason: collision with root package name */
    public String f239196e;

    /* renamed from: f, reason: collision with root package name */
    public int f239197f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239198g = new boolean[4];

    static {
        new d4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d4 parseFrom(byte[] bArr) {
        return (d4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d4)) {
            return false;
        }
        d4 d4Var = (d4) fVar;
        return oy0.f.a(this.f239195d, d4Var.f239195d) && oy0.f.a(this.f239196e, d4Var.f239196e) && oy0.f.a(Integer.valueOf(this.f239197f), Integer.valueOf(d4Var.f239197f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239198g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239195d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239196e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239197f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f239195d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f239196e;
            if (str4 != null && zArr[2]) {
                iJ += gl5.a.j(2, str4);
            }
            return zArr[3] ? iJ + gl5.a.e(3, this.f239197f) : iJ;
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
            this.f239195d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239196e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f239197f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
