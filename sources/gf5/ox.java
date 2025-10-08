package gf5;

/* loaded from: classes4.dex */
public class ox extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243165d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243166e;

    /* renamed from: f, reason: collision with root package name */
    public String f243167f;

    /* renamed from: g, reason: collision with root package name */
    public String f243168g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243169h = new boolean[5];

    static {
        new ox();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ox parseFrom(byte[] bArr) {
        return (ox) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ox)) {
            return false;
        }
        ox oxVar = (ox) fVar;
        return oy0.f.a(this.f243165d, oxVar.f243165d) && oy0.f.a(this.f243166e, oxVar.f243166e) && oy0.f.a(this.f243167f, oxVar.f243167f) && oy0.f.a(this.f243168g, oxVar.f243168g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ox();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f243169h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243165d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f243166e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            String str2 = this.f243167f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f243168g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f243165d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f243166e;
            if (gVar2 != null && zArr[2]) {
                iJ += gl5.a.b(2, gVar2);
            }
            String str5 = this.f243167f;
            if (str5 != null && zArr[3]) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f243168g;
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
            this.f243165d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243166e = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243167f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f243168g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
