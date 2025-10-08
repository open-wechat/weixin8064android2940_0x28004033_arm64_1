package wq4;

/* loaded from: classes4.dex */
public class ok extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406605d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406606e;

    /* renamed from: f, reason: collision with root package name */
    public long f406607f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ok)) {
            return false;
        }
        ok okVar = (ok) fVar;
        return oy0.f.a(Integer.valueOf(this.f406605d), Integer.valueOf(okVar.f406605d)) && oy0.f.a(this.f406606e, okVar.f406606e) && oy0.f.a(Long.valueOf(this.f406607f), Long.valueOf(okVar.f406607f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406605d);
            com.tencent.mm.protobuf.g gVar = this.f406606e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.h(3, this.f406607f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406605d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f406606e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            return iE + gl5.a.h(3, this.f406607f);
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
        ok okVar = (ok) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            okVar.f406605d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            okVar.f406606e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        okVar.f406607f = aVar3.i(iIntValue);
        return 0;
    }
}
