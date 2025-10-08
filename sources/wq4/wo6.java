package wq4;

/* loaded from: classes10.dex */
public class wo6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f413588d;

    /* renamed from: e */
    public long f413589e;

    /* renamed from: f */
    public int f413590f;

    /* renamed from: g */
    public int f413591g;

    /* renamed from: h */
    public int f413592h;

    /* renamed from: i */
    public int f413593i;

    /* renamed from: m */
    public com.tencent.mm.protobuf.g f413594m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wo6)) {
            return false;
        }
        wo6 wo6Var = (wo6) fVar;
        return oy0.f.a(Long.valueOf(this.f413588d), Long.valueOf(wo6Var.f413588d)) && oy0.f.a(Long.valueOf(this.f413589e), Long.valueOf(wo6Var.f413589e)) && oy0.f.a(Integer.valueOf(this.f413590f), Integer.valueOf(wo6Var.f413590f)) && oy0.f.a(Integer.valueOf(this.f413591g), Integer.valueOf(wo6Var.f413591g)) && oy0.f.a(Integer.valueOf(this.f413592h), Integer.valueOf(wo6Var.f413592h)) && oy0.f.a(Integer.valueOf(this.f413593i), Integer.valueOf(wo6Var.f413593i)) && oy0.f.a(this.f413594m, wo6Var.f413594m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f413588d);
            aVar.h(2, this.f413589e);
            aVar.e(3, this.f413590f);
            aVar.e(4, this.f413591g);
            aVar.e(5, this.f413592h);
            aVar.e(6, this.f413593i);
            com.tencent.mm.protobuf.g gVar = this.f413594m;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f413588d) + 0 + gl5.a.h(2, this.f413589e) + gl5.a.e(3, this.f413590f) + gl5.a.e(4, this.f413591g) + gl5.a.e(5, this.f413592h) + gl5.a.e(6, this.f413593i);
            com.tencent.mm.protobuf.g gVar2 = this.f413594m;
            return gVar2 != null ? iH + gl5.a.b(7, gVar2) : iH;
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
        wo6 wo6Var = (wo6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wo6Var.f413588d = aVar3.i(iIntValue);
                return 0;
            case 2:
                wo6Var.f413589e = aVar3.i(iIntValue);
                return 0;
            case 3:
                wo6Var.f413590f = aVar3.g(iIntValue);
                return 0;
            case 4:
                wo6Var.f413591g = aVar3.g(iIntValue);
                return 0;
            case 5:
                wo6Var.f413592h = aVar3.g(iIntValue);
                return 0;
            case 6:
                wo6Var.f413593i = aVar3.g(iIntValue);
                return 0;
            case 7:
                wo6Var.f413594m = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
