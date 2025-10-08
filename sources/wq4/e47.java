package wq4;

/* loaded from: classes9.dex */
public class e47 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f397922d;

    /* renamed from: e, reason: collision with root package name */
    public String f397923e;

    /* renamed from: f, reason: collision with root package name */
    public String f397924f;

    /* renamed from: g, reason: collision with root package name */
    public String f397925g;

    /* renamed from: h, reason: collision with root package name */
    public String f397926h;

    /* renamed from: i, reason: collision with root package name */
    public String f397927i;

    /* renamed from: m, reason: collision with root package name */
    public int f397928m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e47)) {
            return false;
        }
        e47 e47Var = (e47) fVar;
        return oy0.f.a(Integer.valueOf(this.f397922d), Integer.valueOf(e47Var.f397922d)) && oy0.f.a(this.f397923e, e47Var.f397923e) && oy0.f.a(this.f397924f, e47Var.f397924f) && oy0.f.a(this.f397925g, e47Var.f397925g) && oy0.f.a(this.f397926h, e47Var.f397926h) && oy0.f.a(this.f397927i, e47Var.f397927i) && oy0.f.a(Integer.valueOf(this.f397928m), Integer.valueOf(e47Var.f397928m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397922d);
            String str = this.f397923e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f397924f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f397925g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f397926h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f397927i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f397928m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397922d) + 0;
            String str6 = this.f397923e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f397924f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f397925g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f397926h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f397927i;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            return iE + gl5.a.e(7, this.f397928m);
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
        e47 e47Var = (e47) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                e47Var.f397922d = aVar3.g(iIntValue);
                return 0;
            case 2:
                e47Var.f397923e = aVar3.k(iIntValue);
                return 0;
            case 3:
                e47Var.f397924f = aVar3.k(iIntValue);
                return 0;
            case 4:
                e47Var.f397925g = aVar3.k(iIntValue);
                return 0;
            case 5:
                e47Var.f397926h = aVar3.k(iIntValue);
                return 0;
            case 6:
                e47Var.f397927i = aVar3.k(iIntValue);
                return 0;
            case 7:
                e47Var.f397928m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
