package wq4;

/* loaded from: classes10.dex */
public class x30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f413967d;

    /* renamed from: e */
    public String f413968e;

    /* renamed from: f */
    public int f413969f;

    /* renamed from: g */
    public String f413970g;

    /* renamed from: h */
    public String f413971h;

    /* renamed from: i */
    public int f413972i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x30)) {
            return false;
        }
        x30 x30Var = (x30) fVar;
        return oy0.f.a(this.f413967d, x30Var.f413967d) && oy0.f.a(this.f413968e, x30Var.f413968e) && oy0.f.a(Integer.valueOf(this.f413969f), Integer.valueOf(x30Var.f413969f)) && oy0.f.a(this.f413970g, x30Var.f413970g) && oy0.f.a(this.f413971h, x30Var.f413971h) && oy0.f.a(Integer.valueOf(this.f413972i), Integer.valueOf(x30Var.f413972i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413967d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f413968e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f413969f);
            String str3 = this.f413970g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f413971h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f413972i);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f413967d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f413968e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f413969f);
            String str7 = this.f413970g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f413971h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            return iE + gl5.a.e(6, this.f413972i);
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
        x30 x30Var = (x30) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                x30Var.f413967d = aVar3.k(iIntValue);
                return 0;
            case 2:
                x30Var.f413968e = aVar3.k(iIntValue);
                return 0;
            case 3:
                x30Var.f413969f = aVar3.g(iIntValue);
                return 0;
            case 4:
                x30Var.f413970g = aVar3.k(iIntValue);
                return 0;
            case 5:
                x30Var.f413971h = aVar3.k(iIntValue);
                return 0;
            case 6:
                x30Var.f413972i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
