package wq4;

/* loaded from: classes7.dex */
public class ms6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405128d;

    /* renamed from: e, reason: collision with root package name */
    public String f405129e;

    /* renamed from: f, reason: collision with root package name */
    public String f405130f;

    /* renamed from: g, reason: collision with root package name */
    public String f405131g;

    /* renamed from: h, reason: collision with root package name */
    public String f405132h;

    /* renamed from: i, reason: collision with root package name */
    public int f405133i;

    /* renamed from: m, reason: collision with root package name */
    public String f405134m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ms6)) {
            return false;
        }
        ms6 ms6Var = (ms6) fVar;
        return oy0.f.a(this.f405128d, ms6Var.f405128d) && oy0.f.a(this.f405129e, ms6Var.f405129e) && oy0.f.a(this.f405130f, ms6Var.f405130f) && oy0.f.a(this.f405131g, ms6Var.f405131g) && oy0.f.a(this.f405132h, ms6Var.f405132h) && oy0.f.a(Integer.valueOf(this.f405133i), Integer.valueOf(ms6Var.f405133i)) && oy0.f.a(this.f405134m, ms6Var.f405134m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405128d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405129e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f405130f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f405131g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f405132h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f405133i);
            String str6 = this.f405134m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f405128d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f405129e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f405130f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f405131g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f405132h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            int iE = iJ + gl5.a.e(6, this.f405133i);
            String str12 = this.f405134m;
            return str12 != null ? iE + gl5.a.j(7, str12) : iE;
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
        ms6 ms6Var = (ms6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ms6Var.f405128d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ms6Var.f405129e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ms6Var.f405130f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ms6Var.f405131g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ms6Var.f405132h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ms6Var.f405133i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ms6Var.f405134m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
