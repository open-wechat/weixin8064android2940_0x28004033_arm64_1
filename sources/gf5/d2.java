package gf5;

/* loaded from: classes4.dex */
public class d2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239173d;

    /* renamed from: e, reason: collision with root package name */
    public int f239174e;

    /* renamed from: f, reason: collision with root package name */
    public String f239175f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239176g = new boolean[5];

    static {
        new d2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d2 parseFrom(byte[] bArr) {
        return (d2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) fVar;
        return oy0.f.a(this.f239173d, d2Var.f239173d) && oy0.f.a(Integer.valueOf(this.f239174e), Integer.valueOf(d2Var.f239174e)) && oy0.f.a(this.f239175f, d2Var.f239175f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239176g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239173d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239174e);
            }
            String str2 = this.f239175f;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f239173d;
            if (str3 != null && zArr[2]) {
                iE = 0 + gl5.a.j(2, str3);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f239174e);
            }
            String str4 = this.f239175f;
            return (str4 == null || !zArr[4]) ? iE : iE + gl5.a.j(4, str4);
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
        if (iIntValue == 2) {
            this.f239173d = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239174e = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f239175f = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
