package gf5;

/* loaded from: classes10.dex */
public class xa0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246071d;

    /* renamed from: e, reason: collision with root package name */
    public String f246072e;

    /* renamed from: f, reason: collision with root package name */
    public int f246073f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f246074g = new boolean[4];

    static {
        new xa0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xa0)) {
            return false;
        }
        xa0 xa0Var = (xa0) fVar;
        return oy0.f.a(Integer.valueOf(this.f246071d), Integer.valueOf(xa0Var.f246071d)) && oy0.f.a(this.f246072e, xa0Var.f246072e) && oy0.f.a(Integer.valueOf(this.f246073f), Integer.valueOf(xa0Var.f246073f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xa0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246074g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246071d);
            }
            String str = this.f246072e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246073f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246071d) : 0;
            String str2 = this.f246072e;
            if (str2 != null && zArr[2]) {
                iE += gl5.a.j(2, str2);
            }
            return zArr[3] ? iE + gl5.a.e(3, this.f246073f) : iE;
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
            this.f246071d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246072e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f246073f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (xa0) super.parseFrom(bArr);
    }
}
