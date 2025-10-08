package wq4;

/* loaded from: classes4.dex */
public class wa extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413225d;

    /* renamed from: e, reason: collision with root package name */
    public String f413226e;

    /* renamed from: f, reason: collision with root package name */
    public String f413227f;

    /* renamed from: g, reason: collision with root package name */
    public String f413228g;

    /* renamed from: h, reason: collision with root package name */
    public int f413229h;

    /* renamed from: i, reason: collision with root package name */
    public String f413230i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wa)) {
            return false;
        }
        wa waVar = (wa) fVar;
        return oy0.f.a(Integer.valueOf(this.f413225d), Integer.valueOf(waVar.f413225d)) && oy0.f.a(this.f413226e, waVar.f413226e) && oy0.f.a(this.f413227f, waVar.f413227f) && oy0.f.a(this.f413228g, waVar.f413228g) && oy0.f.a(Integer.valueOf(this.f413229h), Integer.valueOf(waVar.f413229h)) && oy0.f.a(this.f413230i, waVar.f413230i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413225d);
            String str = this.f413226e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f413227f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f413228g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f413229h);
            String str4 = this.f413230i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413225d) + 0;
            String str5 = this.f413226e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f413227f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f413228g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            int iE2 = iE + gl5.a.e(5, this.f413229h);
            String str8 = this.f413230i;
            return str8 != null ? iE2 + gl5.a.j(6, str8) : iE2;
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
        wa waVar = (wa) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                waVar.f413225d = aVar3.g(iIntValue);
                return 0;
            case 2:
                waVar.f413226e = aVar3.k(iIntValue);
                return 0;
            case 3:
                waVar.f413227f = aVar3.k(iIntValue);
                return 0;
            case 4:
                waVar.f413228g = aVar3.k(iIntValue);
                return 0;
            case 5:
                waVar.f413229h = aVar3.g(iIntValue);
                return 0;
            case 6:
                waVar.f413230i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
