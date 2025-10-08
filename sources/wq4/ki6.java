package wq4;

/* loaded from: classes4.dex */
public class ki6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403167d;

    /* renamed from: e, reason: collision with root package name */
    public String f403168e;

    /* renamed from: f, reason: collision with root package name */
    public String f403169f;

    /* renamed from: g, reason: collision with root package name */
    public int f403170g;

    /* renamed from: h, reason: collision with root package name */
    public int f403171h;

    /* renamed from: i, reason: collision with root package name */
    public String f403172i;

    /* renamed from: m, reason: collision with root package name */
    public int f403173m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ki6)) {
            return false;
        }
        ki6 ki6Var = (ki6) fVar;
        return oy0.f.a(this.f403167d, ki6Var.f403167d) && oy0.f.a(this.f403168e, ki6Var.f403168e) && oy0.f.a(this.f403169f, ki6Var.f403169f) && oy0.f.a(Integer.valueOf(this.f403170g), Integer.valueOf(ki6Var.f403170g)) && oy0.f.a(Integer.valueOf(this.f403171h), Integer.valueOf(ki6Var.f403171h)) && oy0.f.a(this.f403172i, ki6Var.f403172i) && oy0.f.a(Integer.valueOf(this.f403173m), Integer.valueOf(ki6Var.f403173m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403167d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403168e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f403169f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f403170g);
            aVar.e(5, this.f403171h);
            String str4 = this.f403172i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f403173m);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f403167d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f403168e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f403169f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iE = iJ + gl5.a.e(4, this.f403170g) + gl5.a.e(5, this.f403171h);
            String str8 = this.f403172i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            return iE + gl5.a.e(7, this.f403173m);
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
        ki6 ki6Var = (ki6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ki6Var.f403167d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ki6Var.f403168e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ki6Var.f403169f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ki6Var.f403170g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ki6Var.f403171h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ki6Var.f403172i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ki6Var.f403173m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
