package wq4;

/* loaded from: classes8.dex */
public class x35 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f413976d;

    /* renamed from: e, reason: collision with root package name */
    public float f413977e;

    /* renamed from: f, reason: collision with root package name */
    public float f413978f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x35)) {
            return false;
        }
        x35 x35Var = (x35) fVar;
        return oy0.f.a(Float.valueOf(this.f413976d), Float.valueOf(x35Var.f413976d)) && oy0.f.a(Float.valueOf(this.f413977e), Float.valueOf(x35Var.f413977e)) && oy0.f.a(Float.valueOf(this.f413978f), Float.valueOf(x35Var.f413978f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f413976d);
            aVar.d(2, this.f413977e);
            aVar.d(3, this.f413978f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.d(1, this.f413976d) + 0 + gl5.a.d(2, this.f413977e) + gl5.a.d(3, this.f413978f);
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
        x35 x35Var = (x35) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            x35Var.f413976d = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            x35Var.f413977e = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        x35Var.f413978f = aVar3.f(iIntValue);
        return 0;
    }
}
