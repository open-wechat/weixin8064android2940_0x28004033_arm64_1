package wq4;

/* loaded from: classes4.dex */
public class o96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f406389d;

    /* renamed from: e, reason: collision with root package name */
    public String f406390e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o96)) {
            return false;
        }
        o96 o96Var = (o96) fVar;
        return oy0.f.a(Boolean.valueOf(this.f406389d), Boolean.valueOf(o96Var.f406389d)) && oy0.f.a(this.f406390e, o96Var.f406390e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f406389d);
            String str = this.f406390e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f406389d) + 0;
            String str2 = this.f406390e;
            return str2 != null ? iA + gl5.a.j(2, str2) : iA;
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
        o96 o96Var = (o96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            o96Var.f406389d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        o96Var.f406390e = aVar3.k(iIntValue);
        return 0;
    }
}
