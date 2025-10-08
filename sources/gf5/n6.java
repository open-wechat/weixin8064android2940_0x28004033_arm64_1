package gf5;

/* loaded from: classes7.dex */
public class n6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242657d;

    /* renamed from: e, reason: collision with root package name */
    public int f242658e;

    /* renamed from: f, reason: collision with root package name */
    public String f242659f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f242660g = new boolean[4];

    static {
        new n6();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n6 parseFrom(byte[] bArr) {
        return (n6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n6)) {
            return false;
        }
        n6 n6Var = (n6) fVar;
        return oy0.f.a(this.f242657d, n6Var.f242657d) && oy0.f.a(Integer.valueOf(this.f242658e), Integer.valueOf(n6Var.f242658e)) && oy0.f.a(this.f242659f, n6Var.f242659f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242660g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242657d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242658e);
            }
            String str2 = this.f242659f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f242657d;
            if (str3 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f242658e);
            }
            String str4 = this.f242659f;
            return (str4 == null || !zArr[3]) ? iE : iE + gl5.a.j(3, str4);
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
            this.f242657d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242658e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f242659f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
