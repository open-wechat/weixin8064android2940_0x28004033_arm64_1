package wq4;

/* loaded from: classes13.dex */
public class ue0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f411559d;

    /* renamed from: e, reason: collision with root package name */
    public int f411560e;

    /* renamed from: f, reason: collision with root package name */
    public int f411561f;

    /* renamed from: g, reason: collision with root package name */
    public int f411562g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ue0)) {
            return false;
        }
        ue0 ue0Var = (ue0) fVar;
        return oy0.f.a(Integer.valueOf(this.f411559d), Integer.valueOf(ue0Var.f411559d)) && oy0.f.a(Integer.valueOf(this.f411560e), Integer.valueOf(ue0Var.f411560e)) && oy0.f.a(Integer.valueOf(this.f411561f), Integer.valueOf(ue0Var.f411561f)) && oy0.f.a(Integer.valueOf(this.f411562g), Integer.valueOf(ue0Var.f411562g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411559d);
            aVar.e(2, this.f411560e);
            aVar.e(3, this.f411561f);
            aVar.e(4, this.f411562g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f411559d) + 0 + gl5.a.e(2, this.f411560e) + gl5.a.e(3, this.f411561f) + gl5.a.e(4, this.f411562g);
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
        ue0 ue0Var = (ue0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ue0Var.f411559d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ue0Var.f411560e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ue0Var.f411561f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ue0Var.f411562g = aVar3.g(iIntValue);
        return 0;
    }
}
