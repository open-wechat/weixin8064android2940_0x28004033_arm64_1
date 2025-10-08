package wq4;

/* loaded from: classes4.dex */
public class dc5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f397273d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397274e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dc5)) {
            return false;
        }
        dc5 dc5Var = (dc5) fVar;
        return oy0.f.a(Long.valueOf(this.f397273d), Long.valueOf(dc5Var.f397273d)) && oy0.f.a(this.f397274e, dc5Var.f397274e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f397273d);
            com.tencent.mm.protobuf.g gVar = this.f397274e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f397273d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f397274e;
            return gVar2 != null ? iH + gl5.a.b(2, gVar2) : iH;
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
        dc5 dc5Var = (dc5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dc5Var.f397273d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        dc5Var.f397274e = aVar3.d(iIntValue);
        return 0;
    }
}
