package wq4;

/* loaded from: classes4.dex */
public class d8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397209d;

    /* renamed from: e, reason: collision with root package name */
    public String f397210e;

    /* renamed from: f, reason: collision with root package name */
    public String f397211f;

    /* renamed from: g, reason: collision with root package name */
    public String f397212g;

    /* renamed from: h, reason: collision with root package name */
    public String f397213h;

    /* renamed from: i, reason: collision with root package name */
    public int f397214i;

    /* renamed from: m, reason: collision with root package name */
    public int f397215m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d8)) {
            return false;
        }
        d8 d8Var = (d8) fVar;
        return oy0.f.a(this.f397209d, d8Var.f397209d) && oy0.f.a(this.f397210e, d8Var.f397210e) && oy0.f.a(this.f397211f, d8Var.f397211f) && oy0.f.a(this.f397212g, d8Var.f397212g) && oy0.f.a(this.f397213h, d8Var.f397213h) && oy0.f.a(Integer.valueOf(this.f397214i), Integer.valueOf(d8Var.f397214i)) && oy0.f.a(Integer.valueOf(this.f397215m), Integer.valueOf(d8Var.f397215m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397209d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f397210e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f397211f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f397212g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f397213h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f397214i);
            aVar.e(7, this.f397215m);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f397209d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f397210e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f397211f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f397212g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f397213h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            return iJ + gl5.a.e(6, this.f397214i) + gl5.a.e(7, this.f397215m);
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
        d8 d8Var = (d8) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                d8Var.f397209d = aVar3.k(iIntValue);
                return 0;
            case 2:
                d8Var.f397210e = aVar3.k(iIntValue);
                return 0;
            case 3:
                d8Var.f397211f = aVar3.k(iIntValue);
                return 0;
            case 4:
                d8Var.f397212g = aVar3.k(iIntValue);
                return 0;
            case 5:
                d8Var.f397213h = aVar3.k(iIntValue);
                return 0;
            case 6:
                d8Var.f397214i = aVar3.g(iIntValue);
                return 0;
            case 7:
                d8Var.f397215m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
