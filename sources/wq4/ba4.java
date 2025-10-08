package wq4;

/* loaded from: classes10.dex */
public class ba4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f395389d;

    /* renamed from: e, reason: collision with root package name */
    public String f395390e;

    /* renamed from: f, reason: collision with root package name */
    public String f395391f;

    /* renamed from: g, reason: collision with root package name */
    public String f395392g;

    /* renamed from: h, reason: collision with root package name */
    public String f395393h;

    /* renamed from: i, reason: collision with root package name */
    public String f395394i;

    /* renamed from: m, reason: collision with root package name */
    public int f395395m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ba4)) {
            return false;
        }
        ba4 ba4Var = (ba4) fVar;
        return oy0.f.a(Integer.valueOf(this.f395389d), Integer.valueOf(ba4Var.f395389d)) && oy0.f.a(this.f395390e, ba4Var.f395390e) && oy0.f.a(this.f395391f, ba4Var.f395391f) && oy0.f.a(this.f395392g, ba4Var.f395392g) && oy0.f.a(this.f395393h, ba4Var.f395393h) && oy0.f.a(this.f395394i, ba4Var.f395394i) && oy0.f.a(Integer.valueOf(this.f395395m), Integer.valueOf(ba4Var.f395395m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395389d);
            String str = this.f395390e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f395391f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f395392g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f395393h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f395394i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f395395m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f395389d) + 0;
            String str6 = this.f395390e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f395391f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f395392g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f395393h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f395394i;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            return iE + gl5.a.e(7, this.f395395m);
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
        ba4 ba4Var = (ba4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ba4Var.f395389d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ba4Var.f395390e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ba4Var.f395391f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ba4Var.f395392g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ba4Var.f395393h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ba4Var.f395394i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ba4Var.f395395m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
