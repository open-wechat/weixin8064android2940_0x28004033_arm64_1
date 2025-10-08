package qg1;

/* loaded from: classes2.dex */
public class j extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336785d;

    /* renamed from: e, reason: collision with root package name */
    public int f336786e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(this.f336785d, jVar.f336785d) && oy0.f.a(Integer.valueOf(this.f336786e), Integer.valueOf(jVar.f336786e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336785d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f336786e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f336785d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f336786e);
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
        j jVar = (j) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            jVar.f336785d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        jVar.f336786e = aVar3.g(iIntValue);
        return 0;
    }
}
