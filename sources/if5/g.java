package if5;

/* loaded from: classes13.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f269833d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f269834e = "";

    /* renamed from: f, reason: collision with root package name */
    public h f269835f = h.Weixin;

    /* renamed from: g, reason: collision with root package name */
    public String f269836g = "";

    static {
        new g();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g parseFrom(byte[] bArr) {
        return (g) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(this.f269833d, gVar.f269833d) && oy0.f.a(this.f269834e, gVar.f269834e) && oy0.f.a(this.f269835f, gVar.f269835f) && oy0.f.a(this.f269836g, gVar.f269836g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f269833d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f269834e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f269835f.f269842d);
            String str3 = this.f269836g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f269833d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f269834e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f269835f.f269842d);
            String str6 = this.f269836g;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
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
            this.f269833d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f269834e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            int iG = aVar3.g(iIntValue);
            this.f269835f = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? null : h.Fake : h.Finder : h.MP : h.Weixin;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f269836g = aVar3.k(iIntValue);
        return 0;
    }
}
