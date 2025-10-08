package wq4;

/* loaded from: classes7.dex */
public class ll extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404191d;

    /* renamed from: e, reason: collision with root package name */
    public String f404192e;

    /* renamed from: f, reason: collision with root package name */
    public String f404193f;

    /* renamed from: g, reason: collision with root package name */
    public int f404194g;

    /* renamed from: h, reason: collision with root package name */
    public int f404195h;

    /* renamed from: i, reason: collision with root package name */
    public String f404196i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f404197m;

    /* renamed from: n, reason: collision with root package name */
    public int f404198n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ll)) {
            return false;
        }
        ll llVar = (ll) fVar;
        return oy0.f.a(this.f404191d, llVar.f404191d) && oy0.f.a(this.f404192e, llVar.f404192e) && oy0.f.a(this.f404193f, llVar.f404193f) && oy0.f.a(Integer.valueOf(this.f404194g), Integer.valueOf(llVar.f404194g)) && oy0.f.a(Integer.valueOf(this.f404195h), Integer.valueOf(llVar.f404195h)) && oy0.f.a(this.f404196i, llVar.f404196i) && oy0.f.a(this.f404197m, llVar.f404197m) && oy0.f.a(Integer.valueOf(this.f404198n), Integer.valueOf(llVar.f404198n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404191d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404192e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f404193f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f404194g);
            aVar.e(5, this.f404195h);
            String str4 = this.f404196i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f404197m;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.e(8, this.f404198n);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f404191d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f404192e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f404193f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iE = iJ + gl5.a.e(4, this.f404194g) + gl5.a.e(5, this.f404195h);
            String str8 = this.f404196i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f404197m;
            if (gVar2 != null) {
                iE += gl5.a.b(7, gVar2);
            }
            return iE + gl5.a.e(8, this.f404198n);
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
        ll llVar = (ll) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                llVar.f404191d = aVar3.k(iIntValue);
                return 0;
            case 2:
                llVar.f404192e = aVar3.k(iIntValue);
                return 0;
            case 3:
                llVar.f404193f = aVar3.k(iIntValue);
                return 0;
            case 4:
                llVar.f404194g = aVar3.g(iIntValue);
                return 0;
            case 5:
                llVar.f404195h = aVar3.g(iIntValue);
                return 0;
            case 6:
                llVar.f404196i = aVar3.k(iIntValue);
                return 0;
            case 7:
                llVar.f404197m = aVar3.d(iIntValue);
                return 0;
            case 8:
                llVar.f404198n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
