package wq4;

/* loaded from: classes9.dex */
public class rl0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409148d;

    /* renamed from: e, reason: collision with root package name */
    public String f409149e;

    /* renamed from: f, reason: collision with root package name */
    public int f409150f;

    /* renamed from: g, reason: collision with root package name */
    public String f409151g;

    /* renamed from: h, reason: collision with root package name */
    public String f409152h;

    /* renamed from: i, reason: collision with root package name */
    public int f409153i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rl0)) {
            return false;
        }
        rl0 rl0Var = (rl0) fVar;
        return oy0.f.a(this.f409148d, rl0Var.f409148d) && oy0.f.a(this.f409149e, rl0Var.f409149e) && oy0.f.a(Integer.valueOf(this.f409150f), Integer.valueOf(rl0Var.f409150f)) && oy0.f.a(this.f409151g, rl0Var.f409151g) && oy0.f.a(this.f409152h, rl0Var.f409152h) && oy0.f.a(Integer.valueOf(this.f409153i), Integer.valueOf(rl0Var.f409153i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409148d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409149e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f409150f);
            String str3 = this.f409151g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f409152h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f409153i);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f409148d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f409149e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f409150f);
            String str7 = this.f409151g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f409152h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            return iE + gl5.a.e(6, this.f409153i);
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
        rl0 rl0Var = (rl0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                rl0Var.f409148d = aVar3.k(iIntValue);
                return 0;
            case 2:
                rl0Var.f409149e = aVar3.k(iIntValue);
                return 0;
            case 3:
                rl0Var.f409150f = aVar3.g(iIntValue);
                return 0;
            case 4:
                rl0Var.f409151g = aVar3.k(iIntValue);
                return 0;
            case 5:
                rl0Var.f409152h = aVar3.k(iIntValue);
                return 0;
            case 6:
                rl0Var.f409153i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
