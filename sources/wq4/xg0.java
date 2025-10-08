package wq4;

/* loaded from: classes8.dex */
public class xg0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414297d;

    /* renamed from: e, reason: collision with root package name */
    public int f414298e;

    /* renamed from: f, reason: collision with root package name */
    public String f414299f;

    /* renamed from: g, reason: collision with root package name */
    public String f414300g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414301h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414302i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414303m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414304n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xg0)) {
            return false;
        }
        xg0 xg0Var = (xg0) fVar;
        return oy0.f.a(Integer.valueOf(this.f414297d), Integer.valueOf(xg0Var.f414297d)) && oy0.f.a(Integer.valueOf(this.f414298e), Integer.valueOf(xg0Var.f414298e)) && oy0.f.a(this.f414299f, xg0Var.f414299f) && oy0.f.a(this.f414300g, xg0Var.f414300g) && oy0.f.a(this.f414301h, xg0Var.f414301h) && oy0.f.a(this.f414302i, xg0Var.f414302i) && oy0.f.a(this.f414303m, xg0Var.f414303m) && oy0.f.a(this.f414304n, xg0Var.f414304n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414297d);
            aVar.e(2, this.f414298e);
            String str = this.f414299f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f414300g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f414301h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f414302i;
            if (gVar2 != null) {
                aVar.b(6, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f414303m;
            if (gVar3 != null) {
                aVar.b(7, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f414304n;
            if (gVar4 != null) {
                aVar.b(8, gVar4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414297d) + 0 + gl5.a.e(2, this.f414298e);
            String str3 = this.f414299f;
            if (str3 != null) {
                iE += gl5.a.j(3, str3);
            }
            String str4 = this.f414300g;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f414301h;
            if (gVar5 != null) {
                iE += gl5.a.b(5, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f414302i;
            if (gVar6 != null) {
                iE += gl5.a.b(6, gVar6);
            }
            com.tencent.mm.protobuf.g gVar7 = this.f414303m;
            if (gVar7 != null) {
                iE += gl5.a.b(7, gVar7);
            }
            com.tencent.mm.protobuf.g gVar8 = this.f414304n;
            return gVar8 != null ? iE + gl5.a.b(8, gVar8) : iE;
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
        xg0 xg0Var = (xg0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xg0Var.f414297d = aVar3.g(iIntValue);
                return 0;
            case 2:
                xg0Var.f414298e = aVar3.g(iIntValue);
                return 0;
            case 3:
                xg0Var.f414299f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xg0Var.f414300g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xg0Var.f414301h = aVar3.d(iIntValue);
                return 0;
            case 6:
                xg0Var.f414302i = aVar3.d(iIntValue);
                return 0;
            case 7:
                xg0Var.f414303m = aVar3.d(iIntValue);
                return 0;
            case 8:
                xg0Var.f414304n = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
