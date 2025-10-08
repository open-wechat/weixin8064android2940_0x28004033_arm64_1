package gf5;

/* loaded from: classes15.dex */
public class g0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240168d;

    /* renamed from: e, reason: collision with root package name */
    public String f240169e;

    /* renamed from: f, reason: collision with root package name */
    public String f240170f;

    /* renamed from: g, reason: collision with root package name */
    public long f240171g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240172h = new boolean[5];

    static {
        new g0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g0 parseFrom(byte[] bArr) {
        return (g0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) fVar;
        return oy0.f.a(this.f240168d, g0Var.f240168d) && oy0.f.a(this.f240169e, g0Var.f240169e) && oy0.f.a(this.f240170f, g0Var.f240170f) && oy0.f.a(Long.valueOf(this.f240171g), Long.valueOf(g0Var.f240171g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f240172h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240168d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240169e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f240170f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.h(4, this.f240171g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f240168d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f240169e;
            if (str5 != null && zArr[2]) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f240170f;
            if (str6 != null && zArr[3]) {
                iJ += gl5.a.j(3, str6);
            }
            return zArr[4] ? iJ + gl5.a.h(4, this.f240171g) : iJ;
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
            this.f240168d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240169e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240170f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f240171g = aVar3.i(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
