package wq4;

/* loaded from: classes13.dex */
public class vw2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public boolean f412918d;

    /* renamed from: e */
    public boolean f412919e;

    /* renamed from: f */
    public boolean f412920f;

    /* renamed from: g */
    public String f412921g;

    /* renamed from: h */
    public String f412922h;

    /* renamed from: i */
    public String f412923i;

    /* renamed from: m */
    public String f412924m;

    /* renamed from: n */
    public String f412925n;

    /* renamed from: o */
    public String f412926o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vw2)) {
            return false;
        }
        vw2 vw2Var = (vw2) fVar;
        return oy0.f.a(Boolean.valueOf(this.f412918d), Boolean.valueOf(vw2Var.f412918d)) && oy0.f.a(Boolean.valueOf(this.f412919e), Boolean.valueOf(vw2Var.f412919e)) && oy0.f.a(Boolean.valueOf(this.f412920f), Boolean.valueOf(vw2Var.f412920f)) && oy0.f.a(this.f412921g, vw2Var.f412921g) && oy0.f.a(this.f412922h, vw2Var.f412922h) && oy0.f.a(this.f412923i, vw2Var.f412923i) && oy0.f.a(this.f412924m, vw2Var.f412924m) && oy0.f.a(this.f412925n, vw2Var.f412925n) && oy0.f.a(this.f412926o, vw2Var.f412926o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f412918d);
            aVar.a(2, this.f412919e);
            aVar.a(3, this.f412920f);
            String str = this.f412921g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f412922h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f412923i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f412924m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f412925n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f412926o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f412918d) + 0 + gl5.a.a(2, this.f412919e) + gl5.a.a(3, this.f412920f);
            String str7 = this.f412921g;
            if (str7 != null) {
                iA += gl5.a.j(4, str7);
            }
            String str8 = this.f412922h;
            if (str8 != null) {
                iA += gl5.a.j(5, str8);
            }
            String str9 = this.f412923i;
            if (str9 != null) {
                iA += gl5.a.j(6, str9);
            }
            String str10 = this.f412924m;
            if (str10 != null) {
                iA += gl5.a.j(7, str10);
            }
            String str11 = this.f412925n;
            if (str11 != null) {
                iA += gl5.a.j(8, str11);
            }
            String str12 = this.f412926o;
            return str12 != null ? iA + gl5.a.j(9, str12) : iA;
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
        vw2 vw2Var = (vw2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vw2Var.f412918d = aVar3.c(iIntValue);
                return 0;
            case 2:
                vw2Var.f412919e = aVar3.c(iIntValue);
                return 0;
            case 3:
                vw2Var.f412920f = aVar3.c(iIntValue);
                return 0;
            case 4:
                vw2Var.f412921g = aVar3.k(iIntValue);
                return 0;
            case 5:
                vw2Var.f412922h = aVar3.k(iIntValue);
                return 0;
            case 6:
                vw2Var.f412923i = aVar3.k(iIntValue);
                return 0;
            case 7:
                vw2Var.f412924m = aVar3.k(iIntValue);
                return 0;
            case 8:
                vw2Var.f412925n = aVar3.k(iIntValue);
                return 0;
            case 9:
                vw2Var.f412926o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
