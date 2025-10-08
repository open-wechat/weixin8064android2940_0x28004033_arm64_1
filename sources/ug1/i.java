package ug1;

/* loaded from: classes2.dex */
public class i extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f372792d;

    /* renamed from: e, reason: collision with root package name */
    public String f372793e;

    /* renamed from: f, reason: collision with root package name */
    public String f372794f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(this.f372792d, iVar.f372792d) && oy0.f.a(this.f372793e, iVar.f372793e) && oy0.f.a(this.f372794f, iVar.f372794f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f372792d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f372793e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f372794f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f372792d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f372793e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f372794f;
            return str6 != null ? iJ + gl5.a.j(3, str6) : iJ;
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
        if (iIntValue == 1) {
            iVar.f372792d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            iVar.f372793e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        iVar.f372794f = aVar3.k(iIntValue);
        return 0;
    }
}
