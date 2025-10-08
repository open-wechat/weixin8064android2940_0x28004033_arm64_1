package vv2;

/* loaded from: classes9.dex */
public class w extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f386847d;

    /* renamed from: e */
    public String f386848e;

    /* renamed from: f */
    public String f386849f;

    /* renamed from: g */
    public String f386850g;

    /* renamed from: h */
    public int f386851h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w)) {
            return false;
        }
        w wVar = (w) fVar;
        return oy0.f.a(this.f386847d, wVar.f386847d) && oy0.f.a(this.f386848e, wVar.f386848e) && oy0.f.a(this.f386849f, wVar.f386849f) && oy0.f.a(this.f386850g, wVar.f386850g) && oy0.f.a(Integer.valueOf(this.f386851h), Integer.valueOf(wVar.f386851h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386847d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386848e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386849f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386850g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f386851h);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f386847d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f386848e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f386849f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f386850g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.e(5, this.f386851h);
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
        w wVar = (w) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wVar.f386847d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            wVar.f386848e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            wVar.f386849f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            wVar.f386850g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        wVar.f386851h = aVar3.g(iIntValue);
        return 0;
    }
}
