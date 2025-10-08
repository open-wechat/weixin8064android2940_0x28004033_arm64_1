package gf5;

/* loaded from: classes4.dex */
public class eb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239606d;

    /* renamed from: e, reason: collision with root package name */
    public String f239607e;

    /* renamed from: f, reason: collision with root package name */
    public String f239608f;

    /* renamed from: g, reason: collision with root package name */
    public int f239609g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239610h = new boolean[5];

    static {
        new eb0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public eb0 parseFrom(byte[] bArr) {
        return (eb0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eb0)) {
            return false;
        }
        eb0 eb0Var = (eb0) fVar;
        return oy0.f.a(this.f239606d, eb0Var.f239606d) && oy0.f.a(this.f239607e, eb0Var.f239607e) && oy0.f.a(this.f239608f, eb0Var.f239608f) && oy0.f.a(Integer.valueOf(this.f239609g), Integer.valueOf(eb0Var.f239609g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new eb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f239610h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239606d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239607e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239608f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239609g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f239606d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f239607e;
            if (str5 != null && zArr[2]) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f239608f;
            if (str6 != null && zArr[3]) {
                iJ += gl5.a.j(3, str6);
            }
            return zArr[4] ? iJ + gl5.a.e(4, this.f239609g) : iJ;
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
            this.f239606d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239607e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239608f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f239609g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
