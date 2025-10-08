package of3;

/* loaded from: classes2.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f319337d;

    /* renamed from: e, reason: collision with root package name */
    public String f319338e;

    /* renamed from: f, reason: collision with root package name */
    public String f319339f;

    /* renamed from: g, reason: collision with root package name */
    public String f319340g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(this.f319337d, gVar.f319337d) && oy0.f.a(this.f319338e, gVar.f319338e) && oy0.f.a(this.f319339f, gVar.f319339f) && oy0.f.a(this.f319340g, gVar.f319340g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f319337d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f319338e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f319339f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f319340g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f319337d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f319338e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f319339f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f319340g;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
        g gVar = (g) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gVar.f319337d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            gVar.f319338e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            gVar.f319339f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        gVar.f319340g = aVar3.k(iIntValue);
        return 0;
    }
}
