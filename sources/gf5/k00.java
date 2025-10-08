package gf5;

/* loaded from: classes2.dex */
public class k00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f241477d;

    /* renamed from: e, reason: collision with root package name */
    public String f241478e;

    /* renamed from: f, reason: collision with root package name */
    public String f241479f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241480g = new boolean[4];

    static {
        new k00();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k00 parseFrom(byte[] bArr) {
        return (k00) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k00)) {
            return false;
        }
        k00 k00Var = (k00) fVar;
        return oy0.f.a(Long.valueOf(this.f241477d), Long.valueOf(k00Var.f241477d)) && oy0.f.a(this.f241478e, k00Var.f241478e) && oy0.f.a(this.f241479f, k00Var.f241479f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241480g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f241477d);
            }
            String str = this.f241478e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f241479f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f241477d) : 0;
            String str3 = this.f241478e;
            if (str3 != null && zArr[2]) {
                iH += gl5.a.j(2, str3);
            }
            String str4 = this.f241479f;
            return (str4 == null || !zArr[3]) ? iH : iH + gl5.a.j(3, str4);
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
            this.f241477d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241478e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f241479f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
