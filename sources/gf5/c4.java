package gf5;

/* loaded from: classes4.dex */
public class c4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238785d;

    /* renamed from: e, reason: collision with root package name */
    public String f238786e;

    /* renamed from: f, reason: collision with root package name */
    public long f238787f;

    /* renamed from: g, reason: collision with root package name */
    public String f238788g;

    /* renamed from: h, reason: collision with root package name */
    public long f238789h;

    /* renamed from: i, reason: collision with root package name */
    public String f238790i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f238791m = new boolean[7];

    static {
        new c4();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c4)) {
            return false;
        }
        c4 c4Var = (c4) fVar;
        return oy0.f.a(this.f238785d, c4Var.f238785d) && oy0.f.a(this.f238786e, c4Var.f238786e) && oy0.f.a(Long.valueOf(this.f238787f), Long.valueOf(c4Var.f238787f)) && oy0.f.a(this.f238788g, c4Var.f238788g) && oy0.f.a(Long.valueOf(this.f238789h), Long.valueOf(c4Var.f238789h)) && oy0.f.a(this.f238790i, c4Var.f238790i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        boolean[] zArr = this.f238791m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238785d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f238786e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.h(3, this.f238787f);
            }
            String str3 = this.f238788g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.h(5, this.f238789h);
            }
            String str4 = this.f238790i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f238785d;
            if (str5 != null && zArr[1]) {
                iH = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f238786e;
            if (str6 != null && zArr[2]) {
                iH += gl5.a.j(2, str6);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f238787f);
            }
            String str7 = this.f238788g;
            if (str7 != null && zArr[4]) {
                iH += gl5.a.j(4, str7);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f238789h);
            }
            String str8 = this.f238790i;
            return (str8 == null || !zArr[6]) ? iH : iH + gl5.a.j(6, str8);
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
                this.f238785d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238786e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238787f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238788g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238789h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238790i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (c4) super.parseFrom(bArr);
    }
}
