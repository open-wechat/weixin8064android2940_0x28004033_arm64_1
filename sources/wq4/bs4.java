package wq4;

/* loaded from: classes4.dex */
public class bs4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f395899d;

    /* renamed from: e, reason: collision with root package name */
    public float f395900e;

    /* renamed from: f, reason: collision with root package name */
    public float f395901f;

    /* renamed from: g, reason: collision with root package name */
    public float f395902g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bs4)) {
            return false;
        }
        bs4 bs4Var = (bs4) fVar;
        return oy0.f.a(Float.valueOf(this.f395899d), Float.valueOf(bs4Var.f395899d)) && oy0.f.a(Float.valueOf(this.f395900e), Float.valueOf(bs4Var.f395900e)) && oy0.f.a(Float.valueOf(this.f395901f), Float.valueOf(bs4Var.f395901f)) && oy0.f.a(Float.valueOf(this.f395902g), Float.valueOf(bs4Var.f395902g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f395899d);
            aVar.d(2, this.f395900e);
            aVar.d(3, this.f395901f);
            aVar.d(4, this.f395902g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.d(1, this.f395899d) + 0 + gl5.a.d(2, this.f395900e) + gl5.a.d(3, this.f395901f) + gl5.a.d(4, this.f395902g);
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
        bs4 bs4Var = (bs4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bs4Var.f395899d = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            bs4Var.f395900e = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            bs4Var.f395901f = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        bs4Var.f395902g = aVar3.f(iIntValue);
        return 0;
    }
}
