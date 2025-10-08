package wq4;

/* loaded from: classes7.dex */
public class wj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413465d;

    /* renamed from: e, reason: collision with root package name */
    public int f413466e;

    /* renamed from: f, reason: collision with root package name */
    public String f413467f;

    /* renamed from: g, reason: collision with root package name */
    public String f413468g;

    /* renamed from: h, reason: collision with root package name */
    public int f413469h;

    /* renamed from: i, reason: collision with root package name */
    public String f413470i;

    /* renamed from: m, reason: collision with root package name */
    public String f413471m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wj)) {
            return false;
        }
        wj wjVar = (wj) fVar;
        return oy0.f.a(this.f413465d, wjVar.f413465d) && oy0.f.a(Integer.valueOf(this.f413466e), Integer.valueOf(wjVar.f413466e)) && oy0.f.a(this.f413467f, wjVar.f413467f) && oy0.f.a(this.f413468g, wjVar.f413468g) && oy0.f.a(Integer.valueOf(this.f413469h), Integer.valueOf(wjVar.f413469h)) && oy0.f.a(this.f413470i, wjVar.f413470i) && oy0.f.a(this.f413471m, wjVar.f413471m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413465d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f413466e);
            String str2 = this.f413467f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f413468g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f413469h);
            String str4 = this.f413470i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f413471m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f413465d;
            int iJ = (str6 != null ? 0 + gl5.a.j(1, str6) : 0) + gl5.a.e(2, this.f413466e);
            String str7 = this.f413467f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f413468g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            int iE = iJ + gl5.a.e(5, this.f413469h);
            String str9 = this.f413470i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f413471m;
            return str10 != null ? iE + gl5.a.j(7, str10) : iE;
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
        wj wjVar = (wj) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wjVar.f413465d = aVar3.k(iIntValue);
                return 0;
            case 2:
                wjVar.f413466e = aVar3.g(iIntValue);
                return 0;
            case 3:
                wjVar.f413467f = aVar3.k(iIntValue);
                return 0;
            case 4:
                wjVar.f413468g = aVar3.k(iIntValue);
                return 0;
            case 5:
                wjVar.f413469h = aVar3.g(iIntValue);
                return 0;
            case 6:
                wjVar.f413470i = aVar3.k(iIntValue);
                return 0;
            case 7:
                wjVar.f413471m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
