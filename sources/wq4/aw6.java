package wq4;

/* loaded from: classes4.dex */
public class aw6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f395143d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f395144e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aw6)) {
            return false;
        }
        aw6 aw6Var = (aw6) fVar;
        return oy0.f.a(Long.valueOf(this.f395143d), Long.valueOf(aw6Var.f395143d)) && oy0.f.a(this.f395144e, aw6Var.f395144e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f395143d);
            com.tencent.mm.protobuf.g gVar = this.f395144e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f395143d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f395144e;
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
        aw6 aw6Var = (aw6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            aw6Var.f395143d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        aw6Var.f395144e = aVar3.d(iIntValue);
        return 0;
    }
}
