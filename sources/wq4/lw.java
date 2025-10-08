package wq4;

/* loaded from: classes7.dex */
public class lw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404468d;

    /* renamed from: e, reason: collision with root package name */
    public double f404469e;

    /* renamed from: f, reason: collision with root package name */
    public double f404470f;

    /* renamed from: g, reason: collision with root package name */
    public double f404471g;

    /* renamed from: h, reason: collision with root package name */
    public double f404472h;

    /* renamed from: i, reason: collision with root package name */
    public double f404473i;

    /* renamed from: m, reason: collision with root package name */
    public int f404474m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lw)) {
            return false;
        }
        lw lwVar = (lw) fVar;
        return oy0.f.a(this.f404468d, lwVar.f404468d) && oy0.f.a(Double.valueOf(this.f404469e), Double.valueOf(lwVar.f404469e)) && oy0.f.a(Double.valueOf(this.f404470f), Double.valueOf(lwVar.f404470f)) && oy0.f.a(Double.valueOf(this.f404471g), Double.valueOf(lwVar.f404471g)) && oy0.f.a(Double.valueOf(this.f404472h), Double.valueOf(lwVar.f404472h)) && oy0.f.a(Double.valueOf(this.f404473i), Double.valueOf(lwVar.f404473i)) && oy0.f.a(Integer.valueOf(this.f404474m), Integer.valueOf(lwVar.f404474m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404468d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.c(2, this.f404469e);
            aVar.c(3, this.f404470f);
            aVar.c(4, this.f404471g);
            aVar.c(5, this.f404472h);
            aVar.c(6, this.f404473i);
            aVar.e(7, this.f404474m);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f404468d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.c(2, this.f404469e) + gl5.a.c(3, this.f404470f) + gl5.a.c(4, this.f404471g) + gl5.a.c(5, this.f404472h) + gl5.a.c(6, this.f404473i) + gl5.a.e(7, this.f404474m);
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
        lw lwVar = (lw) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lwVar.f404468d = aVar3.k(iIntValue);
                return 0;
            case 2:
                lwVar.f404469e = aVar3.e(iIntValue);
                return 0;
            case 3:
                lwVar.f404470f = aVar3.e(iIntValue);
                return 0;
            case 4:
                lwVar.f404471g = aVar3.e(iIntValue);
                return 0;
            case 5:
                lwVar.f404472h = aVar3.e(iIntValue);
                return 0;
            case 6:
                lwVar.f404473i = aVar3.e(iIntValue);
                return 0;
            case 7:
                lwVar.f404474m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
