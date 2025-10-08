package vv2;

/* loaded from: classes8.dex */
public class q extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386682d;

    /* renamed from: e, reason: collision with root package name */
    public String f386683e;

    /* renamed from: f, reason: collision with root package name */
    public String f386684f;

    /* renamed from: g, reason: collision with root package name */
    public String f386685g;

    /* renamed from: h, reason: collision with root package name */
    public int f386686h;

    /* renamed from: i, reason: collision with root package name */
    public String f386687i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q)) {
            return false;
        }
        q qVar = (q) fVar;
        return oy0.f.a(this.f386682d, qVar.f386682d) && oy0.f.a(this.f386683e, qVar.f386683e) && oy0.f.a(this.f386684f, qVar.f386684f) && oy0.f.a(this.f386685g, qVar.f386685g) && oy0.f.a(Integer.valueOf(this.f386686h), Integer.valueOf(qVar.f386686h)) && oy0.f.a(this.f386687i, qVar.f386687i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386682d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386683e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386684f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386685g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f386686h);
            String str5 = this.f386687i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f386682d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f386683e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f386684f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f386685g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f386686h);
            String str10 = this.f386687i;
            return str10 != null ? iE + gl5.a.j(6, str10) : iE;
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
        q qVar = (q) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qVar.f386682d = aVar3.k(iIntValue);
                return 0;
            case 2:
                qVar.f386683e = aVar3.k(iIntValue);
                return 0;
            case 3:
                qVar.f386684f = aVar3.k(iIntValue);
                return 0;
            case 4:
                qVar.f386685g = aVar3.k(iIntValue);
                return 0;
            case 5:
                qVar.f386686h = aVar3.g(iIntValue);
                return 0;
            case 6:
                qVar.f386687i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
