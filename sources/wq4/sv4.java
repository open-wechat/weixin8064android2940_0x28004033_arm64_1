package wq4;

/* loaded from: classes4.dex */
public class sv4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410230d;

    /* renamed from: e, reason: collision with root package name */
    public String f410231e;

    /* renamed from: f, reason: collision with root package name */
    public String f410232f;

    /* renamed from: g, reason: collision with root package name */
    public String f410233g;

    /* renamed from: h, reason: collision with root package name */
    public String f410234h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f410235i;

    /* renamed from: m, reason: collision with root package name */
    public String f410236m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sv4)) {
            return false;
        }
        sv4 sv4Var = (sv4) fVar;
        return oy0.f.a(this.f410230d, sv4Var.f410230d) && oy0.f.a(this.f410231e, sv4Var.f410231e) && oy0.f.a(this.f410232f, sv4Var.f410232f) && oy0.f.a(this.f410233g, sv4Var.f410233g) && oy0.f.a(this.f410234h, sv4Var.f410234h) && oy0.f.a(Boolean.valueOf(this.f410235i), Boolean.valueOf(sv4Var.f410235i)) && oy0.f.a(this.f410236m, sv4Var.f410236m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410230d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410231e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f410232f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f410233g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f410234h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.a(6, this.f410235i);
            String str6 = this.f410236m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f410230d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f410231e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f410232f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f410233g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f410234h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            int iA = iJ + gl5.a.a(6, this.f410235i);
            String str12 = this.f410236m;
            return str12 != null ? iA + gl5.a.j(7, str12) : iA;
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
        sv4 sv4Var = (sv4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                sv4Var.f410230d = aVar3.k(iIntValue);
                return 0;
            case 2:
                sv4Var.f410231e = aVar3.k(iIntValue);
                return 0;
            case 3:
                sv4Var.f410232f = aVar3.k(iIntValue);
                return 0;
            case 4:
                sv4Var.f410233g = aVar3.k(iIntValue);
                return 0;
            case 5:
                sv4Var.f410234h = aVar3.k(iIntValue);
                return 0;
            case 6:
                sv4Var.f410235i = aVar3.c(iIntValue);
                return 0;
            case 7:
                sv4Var.f410236m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
