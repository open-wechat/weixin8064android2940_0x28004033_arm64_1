package gf5;

/* loaded from: classes4.dex */
public class y00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246255d;

    /* renamed from: e, reason: collision with root package name */
    public int f246256e;

    /* renamed from: f, reason: collision with root package name */
    public int f246257f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f246258g = new boolean[4];

    static {
        new y00();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y00 parseFrom(byte[] bArr) {
        return (y00) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y00)) {
            return false;
        }
        y00 y00Var = (y00) fVar;
        return oy0.f.a(this.f246255d, y00Var.f246255d) && oy0.f.a(Integer.valueOf(this.f246256e), Integer.valueOf(y00Var.f246256e)) && oy0.f.a(Integer.valueOf(this.f246257f), Integer.valueOf(y00Var.f246257f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246258g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246255d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246256e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246257f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f246255d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f246256e);
            }
            return zArr[3] ? iE + gl5.a.e(3, this.f246257f) : iE;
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
            this.f246255d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246256e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f246257f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
