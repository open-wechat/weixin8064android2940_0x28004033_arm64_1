package wq4;

/* loaded from: classes8.dex */
public class kc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403026d;

    /* renamed from: e, reason: collision with root package name */
    public int f403027e;

    /* renamed from: f, reason: collision with root package name */
    public String f403028f;

    /* renamed from: g, reason: collision with root package name */
    public String f403029g;

    /* renamed from: h, reason: collision with root package name */
    public String f403030h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kc)) {
            return false;
        }
        kc kcVar = (kc) fVar;
        return oy0.f.a(this.f403026d, kcVar.f403026d) && oy0.f.a(Integer.valueOf(this.f403027e), Integer.valueOf(kcVar.f403027e)) && oy0.f.a(this.f403028f, kcVar.f403028f) && oy0.f.a(this.f403029g, kcVar.f403029g) && oy0.f.a(this.f403030h, kcVar.f403030h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403026d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f403027e);
            String str2 = this.f403028f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f403029g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f403030h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f403026d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.e(2, this.f403027e);
            String str6 = this.f403028f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            String str7 = this.f403029g;
            if (str7 != null) {
                iJ += gl5.a.j(4, str7);
            }
            String str8 = this.f403030h;
            return str8 != null ? iJ + gl5.a.j(5, str8) : iJ;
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
        kc kcVar = (kc) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kcVar.f403026d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kcVar.f403027e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            kcVar.f403028f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            kcVar.f403029g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        kcVar.f403030h = aVar3.k(iIntValue);
        return 0;
    }
}
