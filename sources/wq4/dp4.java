package wq4;

/* loaded from: classes4.dex */
public class dp4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397478d;

    /* renamed from: e, reason: collision with root package name */
    public int f397479e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dp4)) {
            return false;
        }
        dp4 dp4Var = (dp4) fVar;
        return oy0.f.a(this.f397478d, dp4Var.f397478d) && oy0.f.a(Integer.valueOf(this.f397479e), Integer.valueOf(dp4Var.f397479e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397478d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f397479e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f397478d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f397479e);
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
        dp4 dp4Var = (dp4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dp4Var.f397478d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        dp4Var.f397479e = aVar3.g(iIntValue);
        return 0;
    }
}
