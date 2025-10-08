package wq4;

/* loaded from: classes8.dex */
public class yp6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415399d;

    /* renamed from: e, reason: collision with root package name */
    public int f415400e;

    /* renamed from: f, reason: collision with root package name */
    public int f415401f;

    /* renamed from: g, reason: collision with root package name */
    public int f415402g;

    /* renamed from: h, reason: collision with root package name */
    public int f415403h;

    /* renamed from: i, reason: collision with root package name */
    public int f415404i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yp6)) {
            return false;
        }
        yp6 yp6Var = (yp6) fVar;
        return oy0.f.a(this.f415399d, yp6Var.f415399d) && oy0.f.a(Integer.valueOf(this.f415400e), Integer.valueOf(yp6Var.f415400e)) && oy0.f.a(Integer.valueOf(this.f415401f), Integer.valueOf(yp6Var.f415401f)) && oy0.f.a(Integer.valueOf(this.f415402g), Integer.valueOf(yp6Var.f415402g)) && oy0.f.a(Integer.valueOf(this.f415403h), Integer.valueOf(yp6Var.f415403h)) && oy0.f.a(Integer.valueOf(this.f415404i), Integer.valueOf(yp6Var.f415404i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415399d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f415400e);
            aVar.e(3, this.f415401f);
            aVar.e(4, this.f415402g);
            aVar.e(5, this.f415403h);
            aVar.e(6, this.f415404i);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f415399d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f415400e) + gl5.a.e(3, this.f415401f) + gl5.a.e(4, this.f415402g) + gl5.a.e(5, this.f415403h) + gl5.a.e(6, this.f415404i);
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
        yp6 yp6Var = (yp6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                yp6Var.f415399d = aVar3.k(iIntValue);
                return 0;
            case 2:
                yp6Var.f415400e = aVar3.g(iIntValue);
                return 0;
            case 3:
                yp6Var.f415401f = aVar3.g(iIntValue);
                return 0;
            case 4:
                yp6Var.f415402g = aVar3.g(iIntValue);
                return 0;
            case 5:
                yp6Var.f415403h = aVar3.g(iIntValue);
                return 0;
            case 6:
                yp6Var.f415404i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
