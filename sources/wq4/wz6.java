package wq4;

/* loaded from: classes8.dex */
public class wz6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413870d;

    /* renamed from: e, reason: collision with root package name */
    public int f413871e;

    /* renamed from: f, reason: collision with root package name */
    public int f413872f;

    /* renamed from: g, reason: collision with root package name */
    public String f413873g;

    /* renamed from: h, reason: collision with root package name */
    public int f413874h;

    /* renamed from: i, reason: collision with root package name */
    public int f413875i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wz6)) {
            return false;
        }
        wz6 wz6Var = (wz6) fVar;
        return oy0.f.a(Integer.valueOf(this.f413870d), Integer.valueOf(wz6Var.f413870d)) && oy0.f.a(Integer.valueOf(this.f413871e), Integer.valueOf(wz6Var.f413871e)) && oy0.f.a(Integer.valueOf(this.f413872f), Integer.valueOf(wz6Var.f413872f)) && oy0.f.a(this.f413873g, wz6Var.f413873g) && oy0.f.a(Integer.valueOf(this.f413874h), Integer.valueOf(wz6Var.f413874h)) && oy0.f.a(Integer.valueOf(this.f413875i), Integer.valueOf(wz6Var.f413875i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413870d);
            aVar.e(2, this.f413871e);
            aVar.e(3, this.f413872f);
            String str = this.f413873g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f413874h);
            aVar.e(6, this.f413875i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413870d) + 0 + gl5.a.e(2, this.f413871e) + gl5.a.e(3, this.f413872f);
            String str2 = this.f413873g;
            if (str2 != null) {
                iE += gl5.a.j(4, str2);
            }
            return iE + gl5.a.e(5, this.f413874h) + gl5.a.e(6, this.f413875i);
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
        wz6 wz6Var = (wz6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wz6Var.f413870d = aVar3.g(iIntValue);
                return 0;
            case 2:
                wz6Var.f413871e = aVar3.g(iIntValue);
                return 0;
            case 3:
                wz6Var.f413872f = aVar3.g(iIntValue);
                return 0;
            case 4:
                wz6Var.f413873g = aVar3.k(iIntValue);
                return 0;
            case 5:
                wz6Var.f413874h = aVar3.g(iIntValue);
                return 0;
            case 6:
                wz6Var.f413875i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
