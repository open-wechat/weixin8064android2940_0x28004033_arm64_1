package wq4;

/* loaded from: classes8.dex */
public class n5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f405388d;

    /* renamed from: e */
    public int f405389e;

    /* renamed from: f */
    public int f405390f;

    /* renamed from: g */
    public int f405391g;

    /* renamed from: h */
    public int f405392h;

    /* renamed from: i */
    public String f405393i;

    static {
        new n5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public n5 parseFrom(byte[] bArr) {
        return (n5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n5)) {
            return false;
        }
        n5 n5Var = (n5) fVar;
        return oy0.f.a(Integer.valueOf(this.f405388d), Integer.valueOf(n5Var.f405388d)) && oy0.f.a(Integer.valueOf(this.f405389e), Integer.valueOf(n5Var.f405389e)) && oy0.f.a(Integer.valueOf(this.f405390f), Integer.valueOf(n5Var.f405390f)) && oy0.f.a(Integer.valueOf(this.f405391g), Integer.valueOf(n5Var.f405391g)) && oy0.f.a(Integer.valueOf(this.f405392h), Integer.valueOf(n5Var.f405392h)) && oy0.f.a(this.f405393i, n5Var.f405393i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405388d);
            aVar.e(2, this.f405389e);
            aVar.e(3, this.f405390f);
            aVar.e(4, this.f405391g);
            aVar.e(5, this.f405392h);
            String str = this.f405393i;
            if (str != null) {
                aVar.j(6, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405388d) + 0 + gl5.a.e(2, this.f405389e) + gl5.a.e(3, this.f405390f) + gl5.a.e(4, this.f405391g) + gl5.a.e(5, this.f405392h);
            String str2 = this.f405393i;
            return str2 != null ? iE + gl5.a.j(6, str2) : iE;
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
        switch (iIntValue) {
            case 1:
                this.f405388d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f405389e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f405390f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f405391g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f405392h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f405393i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
