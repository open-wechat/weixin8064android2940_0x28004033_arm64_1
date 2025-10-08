package wq4;

/* loaded from: classes2.dex */
public class t47 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410498d;

    /* renamed from: e, reason: collision with root package name */
    public int f410499e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t47)) {
            return false;
        }
        t47 t47Var = (t47) fVar;
        return oy0.f.a(this.f410498d, t47Var.f410498d) && oy0.f.a(Integer.valueOf(this.f410499e), Integer.valueOf(t47Var.f410499e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410498d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f410499e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f410498d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f410499e);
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
        t47 t47Var = (t47) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            t47Var.f410498d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        t47Var.f410499e = aVar3.g(iIntValue);
        return 0;
    }
}
