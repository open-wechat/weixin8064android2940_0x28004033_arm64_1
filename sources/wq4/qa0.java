package wq4;

/* loaded from: classes4.dex */
public class qa0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408151d;

    /* renamed from: e, reason: collision with root package name */
    public int f408152e;

    /* renamed from: f, reason: collision with root package name */
    public int f408153f;

    /* renamed from: g, reason: collision with root package name */
    public int f408154g;

    /* renamed from: h, reason: collision with root package name */
    public int f408155h;

    /* renamed from: i, reason: collision with root package name */
    public int f408156i;

    /* renamed from: m, reason: collision with root package name */
    public int f408157m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qa0)) {
            return false;
        }
        qa0 qa0Var = (qa0) fVar;
        return oy0.f.a(Integer.valueOf(this.f408151d), Integer.valueOf(qa0Var.f408151d)) && oy0.f.a(Integer.valueOf(this.f408152e), Integer.valueOf(qa0Var.f408152e)) && oy0.f.a(Integer.valueOf(this.f408153f), Integer.valueOf(qa0Var.f408153f)) && oy0.f.a(Integer.valueOf(this.f408154g), Integer.valueOf(qa0Var.f408154g)) && oy0.f.a(Integer.valueOf(this.f408155h), Integer.valueOf(qa0Var.f408155h)) && oy0.f.a(Integer.valueOf(this.f408156i), Integer.valueOf(qa0Var.f408156i)) && oy0.f.a(Integer.valueOf(this.f408157m), Integer.valueOf(qa0Var.f408157m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408151d);
            aVar.e(2, this.f408152e);
            aVar.e(3, this.f408153f);
            aVar.e(4, this.f408154g);
            aVar.e(5, this.f408155h);
            aVar.e(6, this.f408156i);
            aVar.e(7, this.f408157m);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f408151d) + 0 + gl5.a.e(2, this.f408152e) + gl5.a.e(3, this.f408153f) + gl5.a.e(4, this.f408154g) + gl5.a.e(5, this.f408155h) + gl5.a.e(6, this.f408156i) + gl5.a.e(7, this.f408157m);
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
        qa0 qa0Var = (qa0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qa0Var.f408151d = aVar3.g(iIntValue);
                return 0;
            case 2:
                qa0Var.f408152e = aVar3.g(iIntValue);
                return 0;
            case 3:
                qa0Var.f408153f = aVar3.g(iIntValue);
                return 0;
            case 4:
                qa0Var.f408154g = aVar3.g(iIntValue);
                return 0;
            case 5:
                qa0Var.f408155h = aVar3.g(iIntValue);
                return 0;
            case 6:
                qa0Var.f408156i = aVar3.g(iIntValue);
                return 0;
            case 7:
                qa0Var.f408157m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
