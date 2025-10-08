package fl5;

/* loaded from: classes10.dex */
public class i extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f231614d;

    /* renamed from: e, reason: collision with root package name */
    public String f231615e;

    /* renamed from: f, reason: collision with root package name */
    public String f231616f;

    /* renamed from: g, reason: collision with root package name */
    public String f231617g;

    /* renamed from: h, reason: collision with root package name */
    public String f231618h;

    /* renamed from: i, reason: collision with root package name */
    public String f231619i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(this.f231614d, iVar.f231614d) && oy0.f.a(this.f231615e, iVar.f231615e) && oy0.f.a(this.f231616f, iVar.f231616f) && oy0.f.a(this.f231617g, iVar.f231617g) && oy0.f.a(this.f231618h, iVar.f231618h) && oy0.f.a(this.f231619i, iVar.f231619i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f231614d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f231615e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f231616f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f231617g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f231618h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f231619i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f231614d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f231615e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f231616f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f231617g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f231618h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f231619i;
            return str12 != null ? iJ + gl5.a.j(6, str12) : iJ;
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
        i iVar = (i) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                iVar.f231614d = aVar3.k(iIntValue);
                return 0;
            case 2:
                iVar.f231615e = aVar3.k(iIntValue);
                return 0;
            case 3:
                iVar.f231616f = aVar3.k(iIntValue);
                return 0;
            case 4:
                iVar.f231617g = aVar3.k(iIntValue);
                return 0;
            case 5:
                iVar.f231618h = aVar3.k(iIntValue);
                return 0;
            case 6:
                iVar.f231619i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
