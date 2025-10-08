package wq4;

/* loaded from: classes2.dex */
public class br2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f395871d;

    /* renamed from: e, reason: collision with root package name */
    public int f395872e;

    /* renamed from: f, reason: collision with root package name */
    public int f395873f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof br2)) {
            return false;
        }
        br2 br2Var = (br2) fVar;
        return oy0.f.a(Boolean.valueOf(this.f395871d), Boolean.valueOf(br2Var.f395871d)) && oy0.f.a(Integer.valueOf(this.f395872e), Integer.valueOf(br2Var.f395872e)) && oy0.f.a(Integer.valueOf(this.f395873f), Integer.valueOf(br2Var.f395873f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f395871d);
            aVar.e(2, this.f395872e);
            aVar.e(3, this.f395873f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f395871d) + 0 + gl5.a.e(2, this.f395872e) + gl5.a.e(3, this.f395873f);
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
        br2 br2Var = (br2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            br2Var.f395871d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            br2Var.f395872e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        br2Var.f395873f = aVar3.g(iIntValue);
        return 0;
    }
}
