package gf5;

/* loaded from: classes2.dex */
public class e9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f239576d;

    /* renamed from: e, reason: collision with root package name */
    public String f239577e;

    /* renamed from: f, reason: collision with root package name */
    public String f239578f;

    /* renamed from: g, reason: collision with root package name */
    public double f239579g;

    /* renamed from: h, reason: collision with root package name */
    public String f239580h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f239581i = new boolean[6];

    static {
        new e9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e9 parseFrom(byte[] bArr) {
        return (e9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e9)) {
            return false;
        }
        e9 e9Var = (e9) fVar;
        return oy0.f.a(Long.valueOf(this.f239576d), Long.valueOf(e9Var.f239576d)) && oy0.f.a(this.f239577e, e9Var.f239577e) && oy0.f.a(this.f239578f, e9Var.f239578f) && oy0.f.a(Double.valueOf(this.f239579g), Double.valueOf(e9Var.f239579g)) && oy0.f.a(this.f239580h, e9Var.f239580h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239581i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f239576d);
            }
            String str = this.f239577e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f239578f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.c(4, this.f239579g);
            }
            String str3 = this.f239580h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f239576d) : 0;
            String str4 = this.f239577e;
            if (str4 != null && zArr[2]) {
                iH += gl5.a.j(2, str4);
            }
            String str5 = this.f239578f;
            if (str5 != null && zArr[3]) {
                iH += gl5.a.j(3, str5);
            }
            if (zArr[4]) {
                iH += gl5.a.c(4, this.f239579g);
            }
            String str6 = this.f239580h;
            return (str6 == null || !zArr[5]) ? iH : iH + gl5.a.j(5, str6);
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
            this.f239576d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239577e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239578f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f239579g = aVar3.e(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f239580h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
