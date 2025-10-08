package gf5;

/* loaded from: classes2.dex */
public class so extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244363d;

    /* renamed from: e, reason: collision with root package name */
    public String f244364e;

    /* renamed from: f, reason: collision with root package name */
    public String f244365f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244366g = new boolean[4];

    static {
        new so();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public so parseFrom(byte[] bArr) {
        return (so) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof so)) {
            return false;
        }
        so soVar = (so) fVar;
        return oy0.f.a(this.f244363d, soVar.f244363d) && oy0.f.a(this.f244364e, soVar.f244364e) && oy0.f.a(this.f244365f, soVar.f244365f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new so();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244366g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244363d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244364e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f244365f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f244363d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f244364e;
            if (str5 != null && zArr[2]) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f244365f;
            return (str6 == null || !zArr[3]) ? iJ : iJ + gl5.a.j(3, str6);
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
            this.f244363d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244364e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f244365f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
