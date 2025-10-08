package wq4;

/* loaded from: classes4.dex */
public class dz4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f397786d;

    /* renamed from: e, reason: collision with root package name */
    public int f397787e;

    /* renamed from: f, reason: collision with root package name */
    public String f397788f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dz4)) {
            return false;
        }
        dz4 dz4Var = (dz4) fVar;
        return oy0.f.a(Integer.valueOf(this.f397786d), Integer.valueOf(dz4Var.f397786d)) && oy0.f.a(Integer.valueOf(this.f397787e), Integer.valueOf(dz4Var.f397787e)) && oy0.f.a(this.f397788f, dz4Var.f397788f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397786d);
            aVar.e(2, this.f397787e);
            String str = this.f397788f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397786d) + 0 + gl5.a.e(2, this.f397787e);
            String str2 = this.f397788f;
            return str2 != null ? iE + gl5.a.j(3, str2) : iE;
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
        dz4 dz4Var = (dz4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dz4Var.f397786d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            dz4Var.f397787e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        dz4Var.f397788f = aVar3.k(iIntValue);
        return 0;
    }
}
