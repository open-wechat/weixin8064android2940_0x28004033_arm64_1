package of3;

/* loaded from: classes12.dex */
public class n extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f319359d;

    /* renamed from: e, reason: collision with root package name */
    public String f319360e;

    /* renamed from: f, reason: collision with root package name */
    public String f319361f;

    /* renamed from: g, reason: collision with root package name */
    public String f319362g;

    /* renamed from: h, reason: collision with root package name */
    public int f319363h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n)) {
            return false;
        }
        n nVar = (n) fVar;
        return oy0.f.a(this.f319359d, nVar.f319359d) && oy0.f.a(this.f319360e, nVar.f319360e) && oy0.f.a(this.f319361f, nVar.f319361f) && oy0.f.a(this.f319362g, nVar.f319362g) && oy0.f.a(Integer.valueOf(this.f319363h), Integer.valueOf(nVar.f319363h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f319359d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f319360e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f319361f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f319362g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f319363h);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f319359d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f319360e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f319361f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f319362g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.e(5, this.f319363h);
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
        n nVar = (n) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            nVar.f319359d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            nVar.f319360e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            nVar.f319361f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            nVar.f319362g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        nVar.f319363h = aVar3.g(iIntValue);
        return 0;
    }
}
