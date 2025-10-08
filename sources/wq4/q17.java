package wq4;

/* loaded from: classes8.dex */
public class q17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f407927d;

    /* renamed from: e, reason: collision with root package name */
    public String f407928e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f407929f;

    /* renamed from: g, reason: collision with root package name */
    public int f407930g;

    /* renamed from: h, reason: collision with root package name */
    public int f407931h;

    /* renamed from: i, reason: collision with root package name */
    public int f407932i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f407933m;

    /* renamed from: n, reason: collision with root package name */
    public int f407934n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q17)) {
            return false;
        }
        q17 q17Var = (q17) fVar;
        return oy0.f.a(Boolean.valueOf(this.f407927d), Boolean.valueOf(q17Var.f407927d)) && oy0.f.a(this.f407928e, q17Var.f407928e) && oy0.f.a(this.f407929f, q17Var.f407929f) && oy0.f.a(Integer.valueOf(this.f407930g), Integer.valueOf(q17Var.f407930g)) && oy0.f.a(Integer.valueOf(this.f407931h), Integer.valueOf(q17Var.f407931h)) && oy0.f.a(Integer.valueOf(this.f407932i), Integer.valueOf(q17Var.f407932i)) && oy0.f.a(Boolean.valueOf(this.f407933m), Boolean.valueOf(q17Var.f407933m)) && oy0.f.a(Integer.valueOf(this.f407934n), Integer.valueOf(q17Var.f407934n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f407927d);
            String str = this.f407928e;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f407929f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f407930g);
            aVar.e(5, this.f407931h);
            aVar.e(6, this.f407932i);
            aVar.a(9, this.f407933m);
            aVar.e(10, this.f407934n);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f407927d) + 0;
            String str2 = this.f407928e;
            if (str2 != null) {
                iA += gl5.a.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f407929f;
            if (gVar2 != null) {
                iA += gl5.a.b(3, gVar2);
            }
            return iA + gl5.a.e(4, this.f407930g) + gl5.a.e(5, this.f407931h) + gl5.a.e(6, this.f407932i) + gl5.a.a(9, this.f407933m) + gl5.a.e(10, this.f407934n);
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
        q17 q17Var = (q17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                q17Var.f407927d = aVar3.c(iIntValue);
                return 0;
            case 2:
                q17Var.f407928e = aVar3.k(iIntValue);
                return 0;
            case 3:
                q17Var.f407929f = aVar3.d(iIntValue);
                return 0;
            case 4:
                q17Var.f407930g = aVar3.g(iIntValue);
                return 0;
            case 5:
                q17Var.f407931h = aVar3.g(iIntValue);
                return 0;
            case 6:
                q17Var.f407932i = aVar3.g(iIntValue);
                return 0;
            case 7:
            case 8:
            default:
                return -1;
            case 9:
                q17Var.f407933m = aVar3.c(iIntValue);
                return 0;
            case 10:
                q17Var.f407934n = aVar3.g(iIntValue);
                return 0;
        }
    }
}
