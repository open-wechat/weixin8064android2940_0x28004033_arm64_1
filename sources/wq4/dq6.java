package wq4;

/* loaded from: classes4.dex */
public class dq6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f397516d;

    /* renamed from: e, reason: collision with root package name */
    public int f397517e;

    /* renamed from: f, reason: collision with root package name */
    public int f397518f;

    /* renamed from: g, reason: collision with root package name */
    public int f397519g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dq6)) {
            return false;
        }
        dq6 dq6Var = (dq6) fVar;
        return oy0.f.a(Integer.valueOf(this.f397516d), Integer.valueOf(dq6Var.f397516d)) && oy0.f.a(Integer.valueOf(this.f397517e), Integer.valueOf(dq6Var.f397517e)) && oy0.f.a(Integer.valueOf(this.f397518f), Integer.valueOf(dq6Var.f397518f)) && oy0.f.a(Integer.valueOf(this.f397519g), Integer.valueOf(dq6Var.f397519g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397516d);
            aVar.e(2, this.f397517e);
            aVar.e(3, this.f397518f);
            aVar.e(4, this.f397519g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f397516d) + 0 + gl5.a.e(2, this.f397517e) + gl5.a.e(3, this.f397518f) + gl5.a.e(4, this.f397519g);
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
        dq6 dq6Var = (dq6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dq6Var.f397516d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            dq6Var.f397517e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            dq6Var.f397518f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        dq6Var.f397519g = aVar3.g(iIntValue);
        return 0;
    }
}
