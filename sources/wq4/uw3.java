package wq4;

/* loaded from: classes8.dex */
public class uw3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412035d;

    /* renamed from: e, reason: collision with root package name */
    public String f412036e;

    /* renamed from: f, reason: collision with root package name */
    public int f412037f;

    /* renamed from: g, reason: collision with root package name */
    public String f412038g;

    /* renamed from: h, reason: collision with root package name */
    public String f412039h;

    /* renamed from: i, reason: collision with root package name */
    public String f412040i;

    /* renamed from: m, reason: collision with root package name */
    public String f412041m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uw3)) {
            return false;
        }
        uw3 uw3Var = (uw3) fVar;
        return oy0.f.a(this.f412035d, uw3Var.f412035d) && oy0.f.a(this.f412036e, uw3Var.f412036e) && oy0.f.a(Integer.valueOf(this.f412037f), Integer.valueOf(uw3Var.f412037f)) && oy0.f.a(this.f412038g, uw3Var.f412038g) && oy0.f.a(this.f412039h, uw3Var.f412039h) && oy0.f.a(this.f412040i, uw3Var.f412040i) && oy0.f.a(this.f412041m, uw3Var.f412041m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412035d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f412036e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f412037f);
            String str3 = this.f412038g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f412039h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f412040i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f412041m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f412035d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f412036e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            int iE = iJ + gl5.a.e(3, this.f412037f);
            String str9 = this.f412038g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f412039h;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f412040i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f412041m;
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
        uw3 uw3Var = (uw3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                uw3Var.f412035d = aVar3.k(iIntValue);
                return 0;
            case 2:
                uw3Var.f412036e = aVar3.k(iIntValue);
                return 0;
            case 3:
                uw3Var.f412037f = aVar3.g(iIntValue);
                return 0;
            case 4:
                uw3Var.f412038g = aVar3.k(iIntValue);
                return 0;
            case 5:
                uw3Var.f412039h = aVar3.k(iIntValue);
                return 0;
            case 6:
                uw3Var.f412040i = aVar3.k(iIntValue);
                return 0;
            case 7:
                uw3Var.f412041m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
