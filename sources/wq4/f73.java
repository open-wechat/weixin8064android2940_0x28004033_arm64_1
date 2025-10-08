package wq4;

/* loaded from: classes2.dex */
public class f73 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398843d;

    /* renamed from: e, reason: collision with root package name */
    public String f398844e;

    /* renamed from: f, reason: collision with root package name */
    public int f398845f;

    /* renamed from: g, reason: collision with root package name */
    public String f398846g;

    /* renamed from: h, reason: collision with root package name */
    public String f398847h;

    /* renamed from: i, reason: collision with root package name */
    public String f398848i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f73)) {
            return false;
        }
        f73 f73Var = (f73) fVar;
        return oy0.f.a(this.f398843d, f73Var.f398843d) && oy0.f.a(this.f398844e, f73Var.f398844e) && oy0.f.a(Integer.valueOf(this.f398845f), Integer.valueOf(f73Var.f398845f)) && oy0.f.a(this.f398846g, f73Var.f398846g) && oy0.f.a(this.f398847h, f73Var.f398847h) && oy0.f.a(this.f398848i, f73Var.f398848i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398843d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398844e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f398845f);
            String str3 = this.f398846g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f398847h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f398848i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f398843d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f398844e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            int iE = iJ + gl5.a.e(3, this.f398845f);
            String str8 = this.f398846g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f398847h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f398848i;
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
        f73 f73Var = (f73) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                f73Var.f398843d = aVar3.k(iIntValue);
                return 0;
            case 2:
                f73Var.f398844e = aVar3.k(iIntValue);
                return 0;
            case 3:
                f73Var.f398845f = aVar3.g(iIntValue);
                return 0;
            case 4:
                f73Var.f398846g = aVar3.k(iIntValue);
                return 0;
            case 5:
                f73Var.f398847h = aVar3.k(iIntValue);
                return 0;
            case 6:
                f73Var.f398848i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
