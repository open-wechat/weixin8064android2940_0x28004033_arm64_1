package wq4;

/* loaded from: classes4.dex */
public class vq6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f412742d;

    /* renamed from: e, reason: collision with root package name */
    public long f412743e;

    /* renamed from: f, reason: collision with root package name */
    public int f412744f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vq6)) {
            return false;
        }
        vq6 vq6Var = (vq6) fVar;
        return oy0.f.a(Long.valueOf(this.f412742d), Long.valueOf(vq6Var.f412742d)) && oy0.f.a(Long.valueOf(this.f412743e), Long.valueOf(vq6Var.f412743e)) && oy0.f.a(Integer.valueOf(this.f412744f), Integer.valueOf(vq6Var.f412744f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f412742d);
            aVar.h(2, this.f412743e);
            aVar.e(3, this.f412744f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f412742d) + 0 + gl5.a.h(2, this.f412743e) + gl5.a.e(3, this.f412744f);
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
        vq6 vq6Var = (vq6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vq6Var.f412742d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vq6Var.f412743e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        vq6Var.f412744f = aVar3.g(iIntValue);
        return 0;
    }
}
