package wq4;

/* loaded from: classes3.dex */
public class za4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415891d;

    /* renamed from: e, reason: collision with root package name */
    public String f415892e;

    /* renamed from: f, reason: collision with root package name */
    public String f415893f;

    /* renamed from: g, reason: collision with root package name */
    public String f415894g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f415895h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof za4)) {
            return false;
        }
        za4 za4Var = (za4) fVar;
        return oy0.f.a(this.f415891d, za4Var.f415891d) && oy0.f.a(this.f415892e, za4Var.f415892e) && oy0.f.a(this.f415893f, za4Var.f415893f) && oy0.f.a(this.f415894g, za4Var.f415894g) && oy0.f.a(this.f415895h, za4Var.f415895h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415891d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415892e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f415893f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f415894g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f415895h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f415891d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f415892e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f415893f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f415894g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f415895h;
            return gVar2 != null ? iJ + gl5.a.b(5, gVar2) : iJ;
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
        za4 za4Var = (za4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            za4Var.f415891d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            za4Var.f415892e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            za4Var.f415893f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            za4Var.f415894g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        za4Var.f415895h = aVar3.d(iIntValue);
        return 0;
    }
}
