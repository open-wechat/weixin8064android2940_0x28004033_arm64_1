package wq4;

/* loaded from: classes10.dex */
public class qz5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408599d;

    /* renamed from: e, reason: collision with root package name */
    public String f408600e;

    /* renamed from: f, reason: collision with root package name */
    public String f408601f;

    /* renamed from: g, reason: collision with root package name */
    public String f408602g;

    /* renamed from: h, reason: collision with root package name */
    public String f408603h;

    /* renamed from: i, reason: collision with root package name */
    public String f408604i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qz5)) {
            return false;
        }
        qz5 qz5Var = (qz5) fVar;
        return oy0.f.a(this.f408599d, qz5Var.f408599d) && oy0.f.a(this.f408600e, qz5Var.f408600e) && oy0.f.a(this.f408601f, qz5Var.f408601f) && oy0.f.a(this.f408602g, qz5Var.f408602g) && oy0.f.a(this.f408603h, qz5Var.f408603h) && oy0.f.a(this.f408604i, qz5Var.f408604i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408599d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408600e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f408601f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f408602g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f408603h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f408604i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f408599d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f408600e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f408601f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f408602g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f408603h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f408604i;
            return str12 != null ? iJ + gl5.a.j(6, str12) : iJ;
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
        qz5 qz5Var = (qz5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qz5Var.f408599d = aVar3.k(iIntValue);
                return 0;
            case 2:
                qz5Var.f408600e = aVar3.k(iIntValue);
                return 0;
            case 3:
                qz5Var.f408601f = aVar3.k(iIntValue);
                return 0;
            case 4:
                qz5Var.f408602g = aVar3.k(iIntValue);
                return 0;
            case 5:
                qz5Var.f408603h = aVar3.k(iIntValue);
                return 0;
            case 6:
                qz5Var.f408604i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
