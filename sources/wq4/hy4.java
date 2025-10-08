package wq4;

/* loaded from: classes10.dex */
public class hy4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401146d;

    /* renamed from: e, reason: collision with root package name */
    public int f401147e;

    /* renamed from: f, reason: collision with root package name */
    public String f401148f;

    /* renamed from: g, reason: collision with root package name */
    public String f401149g;

    /* renamed from: h, reason: collision with root package name */
    public String f401150h;

    /* renamed from: i, reason: collision with root package name */
    public String f401151i;

    /* renamed from: m, reason: collision with root package name */
    public String f401152m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hy4)) {
            return false;
        }
        hy4 hy4Var = (hy4) fVar;
        return oy0.f.a(this.f401146d, hy4Var.f401146d) && oy0.f.a(Integer.valueOf(this.f401147e), Integer.valueOf(hy4Var.f401147e)) && oy0.f.a(this.f401148f, hy4Var.f401148f) && oy0.f.a(this.f401149g, hy4Var.f401149g) && oy0.f.a(this.f401150h, hy4Var.f401150h) && oy0.f.a(this.f401151i, hy4Var.f401151i) && oy0.f.a(this.f401152m, hy4Var.f401152m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401146d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f401147e);
            String str2 = this.f401148f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f401149g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f401150h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f401151i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f401152m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f401146d;
            int iJ = (str7 != null ? 0 + gl5.a.j(1, str7) : 0) + gl5.a.e(2, this.f401147e);
            String str8 = this.f401148f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f401149g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f401150h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            String str11 = this.f401151i;
            if (str11 != null) {
                iJ += gl5.a.j(6, str11);
            }
            String str12 = this.f401152m;
            return str12 != null ? iJ + gl5.a.j(7, str12) : iJ;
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
        hy4 hy4Var = (hy4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                hy4Var.f401146d = aVar3.k(iIntValue);
                return 0;
            case 2:
                hy4Var.f401147e = aVar3.g(iIntValue);
                return 0;
            case 3:
                hy4Var.f401148f = aVar3.k(iIntValue);
                return 0;
            case 4:
                hy4Var.f401149g = aVar3.k(iIntValue);
                return 0;
            case 5:
                hy4Var.f401150h = aVar3.k(iIntValue);
                return 0;
            case 6:
                hy4Var.f401151i = aVar3.k(iIntValue);
                return 0;
            case 7:
                hy4Var.f401152m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
