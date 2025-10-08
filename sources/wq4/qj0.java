package wq4;

/* loaded from: classes4.dex */
public class qj0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f408326d;

    /* renamed from: e, reason: collision with root package name */
    public String f408327e;

    /* renamed from: f, reason: collision with root package name */
    public int f408328f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qj0)) {
            return false;
        }
        qj0 qj0Var = (qj0) fVar;
        return oy0.f.a(Long.valueOf(this.f408326d), Long.valueOf(qj0Var.f408326d)) && oy0.f.a(this.f408327e, qj0Var.f408327e) && oy0.f.a(Integer.valueOf(this.f408328f), Integer.valueOf(qj0Var.f408328f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f408326d);
            String str = this.f408327e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f408328f);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f408326d) + 0;
            String str2 = this.f408327e;
            if (str2 != null) {
                iH += gl5.a.j(2, str2);
            }
            return iH + gl5.a.e(3, this.f408328f);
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
        qj0 qj0Var = (qj0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            qj0Var.f408326d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            qj0Var.f408327e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        qj0Var.f408328f = aVar3.g(iIntValue);
        return 0;
    }
}
