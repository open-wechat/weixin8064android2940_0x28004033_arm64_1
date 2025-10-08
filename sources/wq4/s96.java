package wq4;

/* loaded from: classes7.dex */
public class s96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409739d;

    /* renamed from: e, reason: collision with root package name */
    public String f409740e;

    /* renamed from: f, reason: collision with root package name */
    public long f409741f;

    /* renamed from: g, reason: collision with root package name */
    public int f409742g;

    /* renamed from: h, reason: collision with root package name */
    public String f409743h;

    /* renamed from: i, reason: collision with root package name */
    public String f409744i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f409745m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s96)) {
            return false;
        }
        s96 s96Var = (s96) fVar;
        return oy0.f.a(Integer.valueOf(this.f409739d), Integer.valueOf(s96Var.f409739d)) && oy0.f.a(this.f409740e, s96Var.f409740e) && oy0.f.a(Long.valueOf(this.f409741f), Long.valueOf(s96Var.f409741f)) && oy0.f.a(Integer.valueOf(this.f409742g), Integer.valueOf(s96Var.f409742g)) && oy0.f.a(this.f409743h, s96Var.f409743h) && oy0.f.a(this.f409744i, s96Var.f409744i) && oy0.f.a(this.f409745m, s96Var.f409745m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409739d);
            String str = this.f409740e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f409741f);
            aVar.e(4, this.f409742g);
            String str2 = this.f409743h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f409744i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f409745m;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409739d) + 0;
            String str4 = this.f409740e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            int iH = iE + gl5.a.h(3, this.f409741f) + gl5.a.e(4, this.f409742g);
            String str5 = this.f409743h;
            if (str5 != null) {
                iH += gl5.a.j(5, str5);
            }
            String str6 = this.f409744i;
            if (str6 != null) {
                iH += gl5.a.j(6, str6);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f409745m;
            return gVar2 != null ? iH + gl5.a.b(7, gVar2) : iH;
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
        s96 s96Var = (s96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                s96Var.f409739d = aVar3.g(iIntValue);
                return 0;
            case 2:
                s96Var.f409740e = aVar3.k(iIntValue);
                return 0;
            case 3:
                s96Var.f409741f = aVar3.i(iIntValue);
                return 0;
            case 4:
                s96Var.f409742g = aVar3.g(iIntValue);
                return 0;
            case 5:
                s96Var.f409743h = aVar3.k(iIntValue);
                return 0;
            case 6:
                s96Var.f409744i = aVar3.k(iIntValue);
                return 0;
            case 7:
                s96Var.f409745m = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
