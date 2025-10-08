package com.tencent.mm.plugin.luckymoney.model;

/* loaded from: classes7.dex */
public class k extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f136725d;

    /* renamed from: e, reason: collision with root package name */
    public String f136726e;

    /* renamed from: f, reason: collision with root package name */
    public String f136727f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k)) {
            return false;
        }
        k kVar = (k) fVar;
        return oy0.f.a(this.f136725d, kVar.f136725d) && oy0.f.a(this.f136726e, kVar.f136726e) && oy0.f.a(this.f136727f, kVar.f136727f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f136725d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f136726e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f136727f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f136725d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f136726e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f136727f;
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
        k kVar = (k) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kVar.f136725d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kVar.f136726e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        kVar.f136727f = aVar3.k(iIntValue);
        return 0;
    }
}
