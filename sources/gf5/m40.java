package gf5;

/* loaded from: classes8.dex */
public class m40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f242210d;

    /* renamed from: e */
    public int f242211e;

    /* renamed from: f */
    public int f242212f;

    /* renamed from: g */
    public final boolean[] f242213g = new boolean[4];

    static {
        new m40();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public m40 parseFrom(byte[] bArr) {
        return (m40) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m40)) {
            return false;
        }
        m40 m40Var = (m40) fVar;
        return oy0.f.a(this.f242210d, m40Var.f242210d) && oy0.f.a(Integer.valueOf(this.f242211e), Integer.valueOf(m40Var.f242211e)) && oy0.f.a(Integer.valueOf(this.f242212f), Integer.valueOf(m40Var.f242212f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242213g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242210d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242211e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242212f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f242210d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f242211e);
            }
            return zArr[3] ? iE + gl5.a.e(3, this.f242212f) : iE;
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
            this.f242210d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242211e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f242212f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
