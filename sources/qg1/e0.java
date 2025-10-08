package qg1;

/* loaded from: classes8.dex */
public class e0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f336746d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f336747e;

    /* renamed from: f, reason: collision with root package name */
    public int f336748f;

    /* renamed from: g, reason: collision with root package name */
    public int f336749g;

    /* renamed from: h, reason: collision with root package name */
    public long f336750h;

    /* renamed from: i, reason: collision with root package name */
    public long f336751i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) fVar;
        return oy0.f.a(Integer.valueOf(this.f336746d), Integer.valueOf(e0Var.f336746d)) && oy0.f.a(this.f336747e, e0Var.f336747e) && oy0.f.a(Integer.valueOf(this.f336748f), Integer.valueOf(e0Var.f336748f)) && oy0.f.a(Integer.valueOf(this.f336749g), Integer.valueOf(e0Var.f336749g)) && oy0.f.a(Long.valueOf(this.f336750h), Long.valueOf(e0Var.f336750h)) && oy0.f.a(Long.valueOf(this.f336751i), Long.valueOf(e0Var.f336751i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f336746d);
            com.tencent.mm.protobuf.g gVar = this.f336747e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f336748f);
            aVar.e(4, this.f336749g);
            aVar.h(5, this.f336750h);
            aVar.h(6, this.f336751i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f336746d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f336747e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            return iE + gl5.a.e(3, this.f336748f) + gl5.a.e(4, this.f336749g) + gl5.a.h(5, this.f336750h) + gl5.a.h(6, this.f336751i);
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
        e0 e0Var = (e0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                e0Var.f336746d = aVar3.g(iIntValue);
                return 0;
            case 2:
                e0Var.f336747e = aVar3.d(iIntValue);
                return 0;
            case 3:
                e0Var.f336748f = aVar3.g(iIntValue);
                return 0;
            case 4:
                e0Var.f336749g = aVar3.g(iIntValue);
                return 0;
            case 5:
                e0Var.f336750h = aVar3.i(iIntValue);
                return 0;
            case 6:
                e0Var.f336751i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
