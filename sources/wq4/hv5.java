package wq4;

/* loaded from: classes4.dex */
public class hv5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f401098d;

    /* renamed from: e, reason: collision with root package name */
    public int f401099e;

    /* renamed from: f, reason: collision with root package name */
    public long f401100f;

    /* renamed from: g, reason: collision with root package name */
    public int f401101g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hv5)) {
            return false;
        }
        hv5 hv5Var = (hv5) fVar;
        return oy0.f.a(Long.valueOf(this.f401098d), Long.valueOf(hv5Var.f401098d)) && oy0.f.a(Integer.valueOf(this.f401099e), Integer.valueOf(hv5Var.f401099e)) && oy0.f.a(Long.valueOf(this.f401100f), Long.valueOf(hv5Var.f401100f)) && oy0.f.a(Integer.valueOf(this.f401101g), Integer.valueOf(hv5Var.f401101g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f401098d);
            aVar.e(2, this.f401099e);
            aVar.h(3, this.f401100f);
            aVar.e(4, this.f401101g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f401098d) + 0 + gl5.a.e(2, this.f401099e) + gl5.a.h(3, this.f401100f) + gl5.a.e(4, this.f401101g);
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
        hv5 hv5Var = (hv5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hv5Var.f401098d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            hv5Var.f401099e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            hv5Var.f401100f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        hv5Var.f401101g = aVar3.g(iIntValue);
        return 0;
    }
}
