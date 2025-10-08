package wq4;

/* loaded from: classes4.dex */
public class s84 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public float f409681d;

    /* renamed from: e */
    public float f409682e;

    /* renamed from: f */
    public float f409683f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s84)) {
            return false;
        }
        s84 s84Var = (s84) fVar;
        return oy0.f.a(Float.valueOf(this.f409681d), Float.valueOf(s84Var.f409681d)) && oy0.f.a(Float.valueOf(this.f409682e), Float.valueOf(s84Var.f409682e)) && oy0.f.a(Float.valueOf(this.f409683f), Float.valueOf(s84Var.f409683f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f409681d);
            aVar.d(2, this.f409682e);
            aVar.d(3, this.f409683f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.d(1, this.f409681d) + 0 + gl5.a.d(2, this.f409682e) + gl5.a.d(3, this.f409683f);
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
        s84 s84Var = (s84) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s84Var.f409681d = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            s84Var.f409682e = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        s84Var.f409683f = aVar3.f(iIntValue);
        return 0;
    }
}
