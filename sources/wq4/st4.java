package wq4;

/* loaded from: classes7.dex */
public class st4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410153d;

    /* renamed from: e, reason: collision with root package name */
    public String f410154e;

    /* renamed from: f, reason: collision with root package name */
    public String f410155f;

    /* renamed from: g, reason: collision with root package name */
    public long f410156g;

    /* renamed from: h, reason: collision with root package name */
    public int f410157h;

    /* renamed from: i, reason: collision with root package name */
    public long f410158i;

    /* renamed from: m, reason: collision with root package name */
    public int f410159m;

    /* renamed from: n, reason: collision with root package name */
    public int f410160n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof st4)) {
            return false;
        }
        st4 st4Var = (st4) fVar;
        return oy0.f.a(this.f410153d, st4Var.f410153d) && oy0.f.a(this.f410154e, st4Var.f410154e) && oy0.f.a(this.f410155f, st4Var.f410155f) && oy0.f.a(Long.valueOf(this.f410156g), Long.valueOf(st4Var.f410156g)) && oy0.f.a(Integer.valueOf(this.f410157h), Integer.valueOf(st4Var.f410157h)) && oy0.f.a(Long.valueOf(this.f410158i), Long.valueOf(st4Var.f410158i)) && oy0.f.a(Integer.valueOf(this.f410159m), Integer.valueOf(st4Var.f410159m)) && oy0.f.a(Integer.valueOf(this.f410160n), Integer.valueOf(st4Var.f410160n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410153d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410154e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f410155f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.h(4, this.f410156g);
            aVar.e(5, this.f410157h);
            aVar.h(6, this.f410158i);
            aVar.e(7, this.f410159m);
            aVar.e(8, this.f410160n);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f410153d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f410154e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f410155f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.h(4, this.f410156g) + gl5.a.e(5, this.f410157h) + gl5.a.h(6, this.f410158i) + gl5.a.e(7, this.f410159m) + gl5.a.e(8, this.f410160n);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        st4 st4Var = (st4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                st4Var.f410153d = aVar3.k(iIntValue);
                return 0;
            case 2:
                st4Var.f410154e = aVar3.k(iIntValue);
                return 0;
            case 3:
                st4Var.f410155f = aVar3.k(iIntValue);
                return 0;
            case 4:
                st4Var.f410156g = aVar3.i(iIntValue);
                return 0;
            case 5:
                st4Var.f410157h = aVar3.g(iIntValue);
                return 0;
            case 6:
                st4Var.f410158i = aVar3.i(iIntValue);
                return 0;
            case 7:
                st4Var.f410159m = aVar3.g(iIntValue);
                return 0;
            case 8:
                st4Var.f410160n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
