package gf5;

/* loaded from: classes2.dex */
public class q50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243578d;

    /* renamed from: e, reason: collision with root package name */
    public long f243579e;

    /* renamed from: f, reason: collision with root package name */
    public String f243580f;

    /* renamed from: g, reason: collision with root package name */
    public String f243581g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243582h = new boolean[5];

    static {
        new q50();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q50 parseFrom(byte[] bArr) {
        return (q50) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q50)) {
            return false;
        }
        q50 q50Var = (q50) fVar;
        return oy0.f.a(this.f243578d, q50Var.f243578d) && oy0.f.a(Long.valueOf(this.f243579e), Long.valueOf(q50Var.f243579e)) && oy0.f.a(this.f243580f, q50Var.f243580f) && oy0.f.a(this.f243581g, q50Var.f243581g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q50();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f243582h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243578d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f243579e);
            }
            String str2 = this.f243580f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f243581g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f243578d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            if (zArr[2]) {
                iJ += gl5.a.h(2, this.f243579e);
            }
            String str5 = this.f243580f;
            if (str5 != null && zArr[3]) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f243581g;
            return (str6 == null || !zArr[4]) ? iJ : iJ + gl5.a.j(4, str6);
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
            this.f243578d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243579e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243580f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f243581g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
