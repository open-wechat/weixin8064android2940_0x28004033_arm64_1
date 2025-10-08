package wq4;

/* loaded from: classes8.dex */
public class io5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401771d;

    /* renamed from: e, reason: collision with root package name */
    public int f401772e;

    /* renamed from: f, reason: collision with root package name */
    public int f401773f;

    /* renamed from: g, reason: collision with root package name */
    public int f401774g;

    /* renamed from: h, reason: collision with root package name */
    public int f401775h;

    /* renamed from: i, reason: collision with root package name */
    public int f401776i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof io5)) {
            return false;
        }
        io5 io5Var = (io5) fVar;
        return oy0.f.a(Integer.valueOf(this.f401771d), Integer.valueOf(io5Var.f401771d)) && oy0.f.a(Integer.valueOf(this.f401772e), Integer.valueOf(io5Var.f401772e)) && oy0.f.a(Integer.valueOf(this.f401773f), Integer.valueOf(io5Var.f401773f)) && oy0.f.a(Integer.valueOf(this.f401774g), Integer.valueOf(io5Var.f401774g)) && oy0.f.a(Integer.valueOf(this.f401775h), Integer.valueOf(io5Var.f401775h)) && oy0.f.a(Integer.valueOf(this.f401776i), Integer.valueOf(io5Var.f401776i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401771d);
            aVar.e(2, this.f401772e);
            aVar.e(3, this.f401773f);
            aVar.e(4, this.f401774g);
            aVar.e(5, this.f401775h);
            aVar.e(6, this.f401776i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f401771d) + 0 + gl5.a.e(2, this.f401772e) + gl5.a.e(3, this.f401773f) + gl5.a.e(4, this.f401774g) + gl5.a.e(5, this.f401775h) + gl5.a.e(6, this.f401776i);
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
        io5 io5Var = (io5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                io5Var.f401771d = aVar3.g(iIntValue);
                return 0;
            case 2:
                io5Var.f401772e = aVar3.g(iIntValue);
                return 0;
            case 3:
                io5Var.f401773f = aVar3.g(iIntValue);
                return 0;
            case 4:
                io5Var.f401774g = aVar3.g(iIntValue);
                return 0;
            case 5:
                io5Var.f401775h = aVar3.g(iIntValue);
                return 0;
            case 6:
                io5Var.f401776i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
