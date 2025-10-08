package wq4;

/* loaded from: classes11.dex */
public class ir5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401827d;

    /* renamed from: e, reason: collision with root package name */
    public String f401828e;

    /* renamed from: f, reason: collision with root package name */
    public String f401829f;

    /* renamed from: g, reason: collision with root package name */
    public String f401830g;

    /* renamed from: h, reason: collision with root package name */
    public String f401831h;

    /* renamed from: i, reason: collision with root package name */
    public int f401832i;

    /* renamed from: m, reason: collision with root package name */
    public String f401833m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ir5)) {
            return false;
        }
        ir5 ir5Var = (ir5) fVar;
        return oy0.f.a(this.f401827d, ir5Var.f401827d) && oy0.f.a(this.f401828e, ir5Var.f401828e) && oy0.f.a(this.f401829f, ir5Var.f401829f) && oy0.f.a(this.f401830g, ir5Var.f401830g) && oy0.f.a(this.f401831h, ir5Var.f401831h) && oy0.f.a(Integer.valueOf(this.f401832i), Integer.valueOf(ir5Var.f401832i)) && oy0.f.a(this.f401833m, ir5Var.f401833m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401827d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401828e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f401829f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f401830g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f401831h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f401832i);
            String str6 = this.f401833m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f401827d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f401828e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f401829f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f401830g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f401831h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            int iE = iJ + gl5.a.e(6, this.f401832i);
            String str12 = this.f401833m;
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
        ir5 ir5Var = (ir5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ir5Var.f401827d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ir5Var.f401828e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ir5Var.f401829f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ir5Var.f401830g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ir5Var.f401831h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ir5Var.f401832i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ir5Var.f401833m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
