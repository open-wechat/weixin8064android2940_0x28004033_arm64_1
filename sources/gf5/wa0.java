package gf5;

/* loaded from: classes9.dex */
public class wa0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f245782d;

    /* renamed from: e, reason: collision with root package name */
    public String f245783e;

    /* renamed from: f, reason: collision with root package name */
    public String f245784f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f245785g = new boolean[4];

    static {
        new wa0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wa0)) {
            return false;
        }
        wa0 wa0Var = (wa0) fVar;
        return oy0.f.a(Integer.valueOf(this.f245782d), Integer.valueOf(wa0Var.f245782d)) && oy0.f.a(this.f245783e, wa0Var.f245783e) && oy0.f.a(this.f245784f, wa0Var.f245784f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wa0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245785g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245782d);
            }
            String str = this.f245783e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f245784f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f245782d) : 0;
            String str3 = this.f245783e;
            if (str3 != null && zArr[2]) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f245784f;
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
            this.f245782d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245783e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f245784f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (wa0) super.parseFrom(bArr);
    }
}
