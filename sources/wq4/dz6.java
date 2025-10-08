package wq4;

/* loaded from: classes2.dex */
public class dz6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f397789d;

    /* renamed from: e, reason: collision with root package name */
    public int f397790e;

    /* renamed from: f, reason: collision with root package name */
    public int f397791f;

    /* renamed from: g, reason: collision with root package name */
    public int f397792g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dz6)) {
            return false;
        }
        dz6 dz6Var = (dz6) fVar;
        return oy0.f.a(Integer.valueOf(this.f397789d), Integer.valueOf(dz6Var.f397789d)) && oy0.f.a(Integer.valueOf(this.f397790e), Integer.valueOf(dz6Var.f397790e)) && oy0.f.a(Integer.valueOf(this.f397791f), Integer.valueOf(dz6Var.f397791f)) && oy0.f.a(Integer.valueOf(this.f397792g), Integer.valueOf(dz6Var.f397792g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397789d);
            aVar.e(2, this.f397790e);
            aVar.e(3, this.f397791f);
            aVar.e(4, this.f397792g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f397789d) + 0 + gl5.a.e(2, this.f397790e) + gl5.a.e(3, this.f397791f) + gl5.a.e(4, this.f397792g);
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
        dz6 dz6Var = (dz6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dz6Var.f397789d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            dz6Var.f397790e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            dz6Var.f397791f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        dz6Var.f397792g = aVar3.g(iIntValue);
        return 0;
    }
}
