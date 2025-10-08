package wq4;

/* loaded from: classes4.dex */
public class if2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401528d;

    /* renamed from: e, reason: collision with root package name */
    public String f401529e;

    /* renamed from: f, reason: collision with root package name */
    public String f401530f;

    /* renamed from: g, reason: collision with root package name */
    public String f401531g;

    /* renamed from: h, reason: collision with root package name */
    public String f401532h;

    /* renamed from: i, reason: collision with root package name */
    public int f401533i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof if2)) {
            return false;
        }
        if2 if2Var = (if2) fVar;
        return oy0.f.a(this.f401528d, if2Var.f401528d) && oy0.f.a(this.f401529e, if2Var.f401529e) && oy0.f.a(this.f401530f, if2Var.f401530f) && oy0.f.a(this.f401531g, if2Var.f401531g) && oy0.f.a(this.f401532h, if2Var.f401532h) && oy0.f.a(Integer.valueOf(this.f401533i), Integer.valueOf(if2Var.f401533i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401528d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401529e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f401530f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f401531g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f401532h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f401533i);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f401528d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f401529e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f401530f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f401531g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f401532h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            return iJ + gl5.a.e(6, this.f401533i);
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
        if2 if2Var = (if2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                if2Var.f401528d = aVar3.k(iIntValue);
                return 0;
            case 2:
                if2Var.f401529e = aVar3.k(iIntValue);
                return 0;
            case 3:
                if2Var.f401530f = aVar3.k(iIntValue);
                return 0;
            case 4:
                if2Var.f401531g = aVar3.k(iIntValue);
                return 0;
            case 5:
                if2Var.f401532h = aVar3.k(iIntValue);
                return 0;
            case 6:
                if2Var.f401533i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
