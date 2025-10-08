package wq4;

/* loaded from: classes8.dex */
public class a86 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394535d;

    /* renamed from: e, reason: collision with root package name */
    public String f394536e;

    /* renamed from: f, reason: collision with root package name */
    public String f394537f;

    /* renamed from: g, reason: collision with root package name */
    public float f394538g;

    /* renamed from: h, reason: collision with root package name */
    public float f394539h;

    /* renamed from: i, reason: collision with root package name */
    public String f394540i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a86)) {
            return false;
        }
        a86 a86Var = (a86) fVar;
        return oy0.f.a(this.f394535d, a86Var.f394535d) && oy0.f.a(this.f394536e, a86Var.f394536e) && oy0.f.a(this.f394537f, a86Var.f394537f) && oy0.f.a(Float.valueOf(this.f394538g), Float.valueOf(a86Var.f394538g)) && oy0.f.a(Float.valueOf(this.f394539h), Float.valueOf(a86Var.f394539h)) && oy0.f.a(this.f394540i, a86Var.f394540i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394535d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f394536e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f394537f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.d(4, this.f394538g);
            aVar.d(5, this.f394539h);
            String str4 = this.f394540i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f394535d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f394536e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f394537f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iD = iJ + gl5.a.d(4, this.f394538g) + gl5.a.d(5, this.f394539h);
            String str8 = this.f394540i;
            return str8 != null ? iD + gl5.a.j(6, str8) : iD;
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
        a86 a86Var = (a86) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                a86Var.f394535d = aVar3.k(iIntValue);
                return 0;
            case 2:
                a86Var.f394536e = aVar3.k(iIntValue);
                return 0;
            case 3:
                a86Var.f394537f = aVar3.k(iIntValue);
                return 0;
            case 4:
                a86Var.f394538g = aVar3.f(iIntValue);
                return 0;
            case 5:
                a86Var.f394539h = aVar3.f(iIntValue);
                return 0;
            case 6:
                a86Var.f394540i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
