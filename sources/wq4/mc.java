package wq4;

/* loaded from: classes10.dex */
public class mc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404829d;

    /* renamed from: e, reason: collision with root package name */
    public String f404830e;

    /* renamed from: f, reason: collision with root package name */
    public String f404831f;

    /* renamed from: g, reason: collision with root package name */
    public String f404832g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mc)) {
            return false;
        }
        mc mcVar = (mc) fVar;
        return oy0.f.a(this.f404829d, mcVar.f404829d) && oy0.f.a(this.f404830e, mcVar.f404830e) && oy0.f.a(this.f404831f, mcVar.f404831f) && oy0.f.a(this.f404832g, mcVar.f404832g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404829d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404830e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f404831f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f404832g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f404829d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f404830e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f404831f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f404832g;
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
        mc mcVar = (mc) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mcVar.f404829d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            mcVar.f404830e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            mcVar.f404831f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        mcVar.f404832g = aVar3.k(iIntValue);
        return 0;
    }
}
