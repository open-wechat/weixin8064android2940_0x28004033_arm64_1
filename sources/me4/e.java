package me4;

/* loaded from: classes13.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f304508d;

    /* renamed from: e, reason: collision with root package name */
    public String f304509e;

    /* renamed from: f, reason: collision with root package name */
    public String f304510f;

    /* renamed from: g, reason: collision with root package name */
    public String f304511g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.f304508d, eVar.f304508d) && oy0.f.a(this.f304509e, eVar.f304509e) && oy0.f.a(this.f304510f, eVar.f304510f) && oy0.f.a(this.f304511g, eVar.f304511g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f304508d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f304509e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f304510f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f304511g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f304508d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f304509e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f304510f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f304511g;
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
        e eVar = (e) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            eVar.f304508d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            eVar.f304509e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            eVar.f304510f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        eVar.f304511g = aVar3.k(iIntValue);
        return 0;
    }
}
