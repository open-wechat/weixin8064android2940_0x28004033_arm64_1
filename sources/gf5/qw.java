package gf5;

/* loaded from: classes2.dex */
public class qw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243812d;

    /* renamed from: e, reason: collision with root package name */
    public String f243813e;

    /* renamed from: f, reason: collision with root package name */
    public long f243814f;

    /* renamed from: g, reason: collision with root package name */
    public String f243815g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243816h = new boolean[5];

    static {
        new qw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qw parseFrom(byte[] bArr) {
        return (qw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qw)) {
            return false;
        }
        qw qwVar = (qw) fVar;
        return oy0.f.a(this.f243812d, qwVar.f243812d) && oy0.f.a(this.f243813e, qwVar.f243813e) && oy0.f.a(Long.valueOf(this.f243814f), Long.valueOf(qwVar.f243814f)) && oy0.f.a(this.f243815g, qwVar.f243815g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        boolean[] zArr = this.f243816h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243812d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243813e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.h(3, this.f243814f);
            }
            String str3 = this.f243815g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f243812d;
            if (str4 != null && zArr[1]) {
                iH = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f243813e;
            if (str5 != null && zArr[2]) {
                iH += gl5.a.j(2, str5);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f243814f);
            }
            String str6 = this.f243815g;
            return (str6 == null || !zArr[4]) ? iH : iH + gl5.a.j(4, str6);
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
            this.f243812d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243813e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243814f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f243815g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
