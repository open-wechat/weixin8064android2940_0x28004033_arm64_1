package wq4;

/* loaded from: classes2.dex */
public class px4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f407741d;

    /* renamed from: e, reason: collision with root package name */
    public float f407742e;

    /* renamed from: f, reason: collision with root package name */
    public float f407743f;

    /* renamed from: g, reason: collision with root package name */
    public float f407744g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof px4)) {
            return false;
        }
        px4 px4Var = (px4) fVar;
        return oy0.f.a(Float.valueOf(this.f407741d), Float.valueOf(px4Var.f407741d)) && oy0.f.a(Float.valueOf(this.f407742e), Float.valueOf(px4Var.f407742e)) && oy0.f.a(Float.valueOf(this.f407743f), Float.valueOf(px4Var.f407743f)) && oy0.f.a(Float.valueOf(this.f407744g), Float.valueOf(px4Var.f407744g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f407741d);
            aVar.d(2, this.f407742e);
            aVar.d(3, this.f407743f);
            aVar.d(4, this.f407744g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.d(1, this.f407741d) + 0 + gl5.a.d(2, this.f407742e) + gl5.a.d(3, this.f407743f) + gl5.a.d(4, this.f407744g);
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
        px4 px4Var = (px4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            px4Var.f407741d = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            px4Var.f407742e = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            px4Var.f407743f = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        px4Var.f407744g = aVar3.f(iIntValue);
        return 0;
    }
}
