package wq4;

/* loaded from: classes2.dex */
public class qx4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408569d;

    /* renamed from: e, reason: collision with root package name */
    public String f408570e;

    /* renamed from: f, reason: collision with root package name */
    public int f408571f;

    /* renamed from: g, reason: collision with root package name */
    public float f408572g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qx4)) {
            return false;
        }
        qx4 qx4Var = (qx4) fVar;
        return oy0.f.a(this.f408569d, qx4Var.f408569d) && oy0.f.a(this.f408570e, qx4Var.f408570e) && oy0.f.a(Integer.valueOf(this.f408571f), Integer.valueOf(qx4Var.f408571f)) && oy0.f.a(Float.valueOf(this.f408572g), Float.valueOf(qx4Var.f408572g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408569d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408570e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f408571f);
            aVar.d(4, this.f408572g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f408569d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f408570e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f408571f) + gl5.a.d(4, this.f408572g);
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
        qx4 qx4Var = (qx4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            qx4Var.f408569d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            qx4Var.f408570e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            qx4Var.f408571f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        qx4Var.f408572g = aVar3.f(iIntValue);
        return 0;
    }
}
