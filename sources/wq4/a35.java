package wq4;

/* loaded from: classes8.dex */
public class a35 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f394413d;

    /* renamed from: e, reason: collision with root package name */
    public String f394414e;

    /* renamed from: f, reason: collision with root package name */
    public String f394415f;

    /* renamed from: g, reason: collision with root package name */
    public int f394416g;

    /* renamed from: h, reason: collision with root package name */
    public int f394417h;

    /* renamed from: i, reason: collision with root package name */
    public String f394418i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f394419m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a35)) {
            return false;
        }
        a35 a35Var = (a35) fVar;
        return oy0.f.a(Boolean.valueOf(this.f394413d), Boolean.valueOf(a35Var.f394413d)) && oy0.f.a(this.f394414e, a35Var.f394414e) && oy0.f.a(this.f394415f, a35Var.f394415f) && oy0.f.a(Integer.valueOf(this.f394416g), Integer.valueOf(a35Var.f394416g)) && oy0.f.a(Integer.valueOf(this.f394417h), Integer.valueOf(a35Var.f394417h)) && oy0.f.a(this.f394418i, a35Var.f394418i) && oy0.f.a(Boolean.valueOf(this.f394419m), Boolean.valueOf(a35Var.f394419m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f394413d);
            String str = this.f394414e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f394415f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f394416g);
            aVar.e(5, this.f394417h);
            String str3 = this.f394418i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.a(7, this.f394419m);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f394413d) + 0;
            String str4 = this.f394414e;
            if (str4 != null) {
                iA += gl5.a.j(2, str4);
            }
            String str5 = this.f394415f;
            if (str5 != null) {
                iA += gl5.a.j(3, str5);
            }
            int iE = iA + gl5.a.e(4, this.f394416g) + gl5.a.e(5, this.f394417h);
            String str6 = this.f394418i;
            if (str6 != null) {
                iE += gl5.a.j(6, str6);
            }
            return iE + gl5.a.a(7, this.f394419m);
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
        a35 a35Var = (a35) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                a35Var.f394413d = aVar3.c(iIntValue);
                return 0;
            case 2:
                a35Var.f394414e = aVar3.k(iIntValue);
                return 0;
            case 3:
                a35Var.f394415f = aVar3.k(iIntValue);
                return 0;
            case 4:
                a35Var.f394416g = aVar3.g(iIntValue);
                return 0;
            case 5:
                a35Var.f394417h = aVar3.g(iIntValue);
                return 0;
            case 6:
                a35Var.f394418i = aVar3.k(iIntValue);
                return 0;
            case 7:
                a35Var.f394419m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
